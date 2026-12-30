package com.example.viewmodel

import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ArticleFetcher
import com.example.data.ComicStoryService
import com.example.data.DeepArticleAnalyzerService
import com.example.data.EnrichedWordDraft
import com.example.data.FirestoreRepository
import com.example.data.GeminiTutorService
import com.example.data.LocalComicStore
import com.example.data.LocalSrsSnapshot
import com.example.data.LocalSrsStore
import com.example.data.RawVocabImportEntry
import com.example.data.VocabImportParser
import com.example.data.VocabImportUiState
import com.example.data.currentLocalDateKey
import com.example.data.currentLocalDayStartMs
import com.example.data.splitFinnishSentences
import com.example.model.ArticleAnalysisProgress
import com.example.model.BatchAnalysisMode
import com.example.model.CefrLevel
import com.example.model.ChatMessage
import com.example.model.ComicChapter
import com.example.model.ComicStyle
import com.example.model.DEFAULT_TEST_SENTENCE
import com.example.model.DailySrsSummary
import com.example.model.DataUiState
import com.example.model.DeepWordAnalysis
import com.example.model.FlashcardAiInsight
import com.example.model.GeminiModelOption
import com.example.model.SavedWord
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.model.SrsRating
import com.example.model.SrsScheduler
import com.example.model.UserProfile
import com.example.model.WeaknessOverview
import com.example.util.FriendlyErrorMapper
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import java.util.UUID
import java.util.concurrent.atomic.AtomicInteger

private const val TAG = "SuomiProVM"
private const val STOP_TIMEOUT_MS = 5000L

class SuomiVietViewModel(
    private val firestoreRepository: FirestoreRepository,
    private val geminiService: GeminiTutorService,
    private val deepArticleAnalyzer: DeepArticleAnalyzerService,
    private val comicStoryService: ComicStoryService,
    private val localSrsStore: LocalSrsStore,
    private val localComicStore: LocalComicStore,
    private val currentUserId: String,
    private val userDisplayName: String
) : ViewModel() {

    val profileState: StateFlow<DataUiState<UserProfile?>> =
        firestoreRepository.observeUserProfile(currentUserId)
            .map<UserProfile?, DataUiState<UserProfile?>> { DataUiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing user profile", rootError)
                emit(DataUiState.Error(FriendlyErrorMapper.toVietnameseMessage(rootError, "Không thể tải hồ sơ học tập.")))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = DataUiState.Loading
            )

    val activeLevel: StateFlow<CefrLevel> = profileState
        .map { state ->
            when (state) {
                is DataUiState.Success -> CefrLevel.fromCode(state.data?.cefrLevel ?: "B1")
                else -> CefrLevel.B1
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = CefrLevel.B1
        )

    val wordsState: StateFlow<DataUiState<List<SavedWord>>> =
        firestoreRepository.observeSavedWords(currentUserId)
            .map<List<SavedWord>, DataUiState<List<SavedWord>>> { DataUiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing saved words", rootError)
                emit(DataUiState.Error(FriendlyErrorMapper.toVietnameseMessage(rootError, "Không thể tải kho từ vựng.")))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = DataUiState.Loading
            )

    private val _savingProfile = MutableStateFlow(false)
    val savingProfile: StateFlow<Boolean> = _savingProfile.asStateFlow()

    // --- Voxel XP Gamification Counter ---
    private val _sessionXp = MutableStateFlow(0)
    val sessionXp: StateFlow<Int> = _sessionXp.asStateFlow()

    // --- Selected Gemini Model (Default: Flash-Lite for speed & cost savings) ---
    private val _selectedModel = MutableStateFlow(GeminiModelOption.FLASH_LITE)
    val selectedModel: StateFlow<GeminiModelOption> = _selectedModel.asStateFlow()

    // --- Batch Concurrency Mode (Default: 2 paced streams + auto sequential rescue pass) ---
    private val _batchAnalysisMode = MutableStateFlow(BatchAnalysisMode.STABLE_2)
    val batchAnalysisMode: StateFlow<BatchAnalysisMode> = _batchAnalysisMode.asStateFlow()

    // --- Article Analysis State (Tab Đọc -> Đọc báo & Mổ xẻ) ---
    private val _articleUrl = MutableStateFlow("")
    val articleUrl: StateFlow<String> = _articleUrl.asStateFlow()

    private val _fetchingUrl = MutableStateFlow(false)
    val fetchingUrl: StateFlow<Boolean> = _fetchingUrl.asStateFlow()

    private val _urlFetchError = MutableStateFlow<String?>(null)
    val urlFetchError: StateFlow<String?> = _urlFetchError.asStateFlow()

    private val _articleTitle = MutableStateFlow("")
    val articleTitle: StateFlow<String> = _articleTitle.asStateFlow()

    private val _articleText = MutableStateFlow(DEFAULT_TEST_SENTENCE)
    val articleText: StateFlow<String> = _articleText.asStateFlow()

    private val _sentenceSlots = MutableStateFlow<List<SentenceAnalysisSlot>>(emptyList())
    val sentenceSlots: StateFlow<List<SentenceAnalysisSlot>> = _sentenceSlots.asStateFlow()

    private val _analysisProgress = MutableStateFlow(ArticleAnalysisProgress())
    val analysisProgress: StateFlow<ArticleAnalysisProgress> = _analysisProgress.asStateFlow()

    private var batchAnalysisJob: Job? = null

    // --- Deterministic Local SRS State (4-button Flashcard engine) ---
    private val _srsSnapshot = MutableStateFlow(LocalSrsSnapshot())
    val srsSnapshot: StateFlow<LocalSrsSnapshot> = _srsSnapshot.asStateFlow()

    val dailySrsSummary: StateFlow<DailySrsSummary> = combine(wordsState, _srsSnapshot) { wState, srs ->
        val words = (wState as? DataUiState.Success)?.data.orEmpty()
        val todayKey = currentLocalDateKey()
        val effectiveNewIds = if (srs.todayDateKey == todayKey) srs.newStudiedTodayIds else emptySet()
        SrsScheduler.buildDailyQueue(
            words = words,
            records = srs.records,
            newStudiedTodayIds = effectiveNewIds,
            todayStartMs = currentLocalDayStartMs()
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = DailySrsSummary()
    )

    // --- Flashcard AI Helper (Examples + Weakness Tips ONLY) ---
    private val _flashcardInsights = MutableStateFlow<Map<String, FlashcardAiInsight>>(emptyMap())
    val flashcardInsights: StateFlow<Map<String, FlashcardAiInsight>> = _flashcardInsights.asStateFlow()

    private val _loadingInsightWordId = MutableStateFlow<String?>(null)
    val loadingInsightWordId: StateFlow<String?> = _loadingInsightWordId.asStateFlow()

    private val _insightError = MutableStateFlow<String?>(null)
    val insightError: StateFlow<String?> = _insightError.asStateFlow()

    private val _weaknessOverview = MutableStateFlow<WeaknessOverview?>(null)
    val weaknessOverview: StateFlow<WeaknessOverview?> = _weaknessOverview.asStateFlow()

    private val _isLoadingWeakness = MutableStateFlow(false)
    val isLoadingWeakness: StateFlow<Boolean> = _isLoadingWeakness.asStateFlow()

    private val _weaknessError = MutableStateFlow<String?>(null)
    val weaknessError: StateFlow<String?> = _weaknessError.asStateFlow()

    // --- Continuous Comic Studio (Prompt-only + User Image Upload + Local Persistence) ---
    private val _selectedComicStyle = MutableStateFlow(ComicStyle.MEO_U_RETRO)
    val selectedComicStyle: StateFlow<ComicStyle> = _selectedComicStyle.asStateFlow()

    private val _comicChapters = MutableStateFlow<List<ComicChapter>>(emptyList())
    val comicChapters: StateFlow<List<ComicChapter>> = _comicChapters.asStateFlow()

    private val _isGeneratingComicScript = MutableStateFlow(false)
    val isGeneratingComicScript: StateFlow<Boolean> = _isGeneratingComicScript.asStateFlow()

    private val _comicError = MutableStateFlow<String?>(null)
    val comicError: StateFlow<String?> = _comicError.asStateFlow()

    // --- Quick Vocab & .txt AI Auto-Import State ---
    private val _vocabImportState = MutableStateFlow(VocabImportUiState())
    val vocabImportState: StateFlow<VocabImportUiState> = _vocabImportState.asStateFlow()
    private var vocabImportJob: Job? = null

    // --- AI Coach Chat State ---
    private val chatHistory = mutableListOf<Content>()
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(listOf(welcomeMessageFor(CefrLevel.B1)))
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _chatSending = MutableStateFlow(false)
    val chatSending: StateFlow<Boolean> = _chatSending.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()
    private var lastChatRequest: Pair<String, Bitmap?>? = null

    // --- Snackbar Events ---
    private val _snackbarMessage = MutableSharedFlow<String>(extraBufferCapacity = 8)
    val snackbarMessage: SharedFlow<String> = _snackbarMessage.asSharedFlow()

    init {
        viewModelScope.launch {
            val loadedSrs = withContext(Dispatchers.IO) { localSrsStore.load() }
            val loadedComics = withContext(Dispatchers.IO) { localComicStore.loadChapters() }
            _srsSnapshot.value = loadedSrs
            _comicChapters.value = loadedComics
        }
    }

    private fun awardXp(points: Int) {
        _sessionXp.update { it + points }
    }

    private fun welcomeMessageFor(level: CefrLevel): ChatMessage = ChatMessage(
        id = "coach_welcome_${level.code}",
        fromUser = false,
        text = "Moikka! Olen SUOMI PRO AI Coach (${level.code}). Kysy mitä tahansa suomen kielestä tai harjoitellaan yhdessä!\n🇻🇳 Chào bạn! Mình là AI Coach của SUOMI PRO. Bạn có thể hỏi bất kỳ câu hỏi ngữ pháp, từ vựng hay luyện hội thoại tiếng Phần Lan mỗi ngày nhé!"
    )

    fun setSelectedModel(option: GeminiModelOption) {
        _selectedModel.value = option
        _snackbarMessage.tryEmit("Đã chọn mô hình: ${option.displayNameVi}")
    }

    fun setBatchAnalysisMode(mode: BatchAnalysisMode) {
        _batchAnalysisMode.value = mode
        _snackbarMessage.tryEmit("Chế độ mổ xẻ: ${mode.shortLabelVi}")
    }

    fun setComicStyle(style: ComicStyle) {
        _selectedComicStyle.value = style
    }

    fun updateArticleUrl(url: String) {
        _articleUrl.value = url
        if (_urlFetchError.value != null) _urlFetchError.value = null
    }

    fun updateArticleText(text: String) {
        _articleText.value = text
    }

    fun loadSampleArticle(title: String, text: String) {
        _articleTitle.value = title
        _articleText.value = text
        _urlFetchError.value = null
        _snackbarMessage.tryEmit("Đã nạp: $title")
    }

    fun clearArticleInput() {
        batchAnalysisJob?.cancel()
        _articleUrl.value = ""
        _articleTitle.value = ""
        _articleText.value = ""
        _urlFetchError.value = null
        _sentenceSlots.value = emptyList()
        _analysisProgress.value = ArticleAnalysisProgress()
    }

    fun fetchArticleFromUrl() {
        val url = _articleUrl.value.trim()
        if (url.isBlank()) {
            _urlFetchError.value = "Vui lòng dán đường link bài báo (Yle, Selkouutiset, Iltalehti...)."
            return
        }
        viewModelScope.launch {
            _fetchingUrl.value = true
            _urlFetchError.value = null
            val result = ArticleFetcher.fetchFromUrl(url)
            _fetchingUrl.value = false
            result.onSuccess { fetched ->
                _articleTitle.value = fetched.title
                _articleText.value = fetched.bodyText
                val count = splitFinnishSentences(fetched.bodyText).size
                _snackbarMessage.tryEmit(
                    "Đã quét xong ${fetched.title.ifBlank { "bài báo" }} ($count câu). Bấm Mổ xẻ để chạy đồng loạt!"
                )
            }.onFailure { err ->
                _urlFetchError.value = FriendlyErrorMapper.toVietnameseMessage(
                    err,
                    "Không tải được bài từ link này. Hãy dán nội dung vào ô bên dưới hoặc bấm Thử lại."
                )
            }
        }
    }

    fun analyzeArticleSentenceBySentence() {
        val raw = _articleText.value.trim()
        if (raw.isBlank()) {
            _snackbarMessage.tryEmit("Vui lòng dán văn bản tiếng Phần Lan hoặc quét link bài báo trước.")
            return
        }
        val sentences = splitFinnishSentences(raw)
        if (sentences.isEmpty()) {
            _snackbarMessage.tryEmit("Không tìm thấy câu tiếng Phần Lan hợp lệ.")
            return
        }

        batchAnalysisJob?.cancel()
        _sentenceSlots.value = sentences.mapIndexed { idx, s ->
            SentenceAnalysisSlot(index = idx, originalSentence = s, status = SentenceAnalysisStatus.PENDING)
        }

        batchAnalysisJob = viewModelScope.launch {
            runIndicesConcurrently(
                indices = sentences.indices.toList(),
                total = sentences.size,
                mode = _batchAnalysisMode.value,
                allowAutoRescue = true
            )
        }
    }

    fun cancelArticleAnalysis() {
        batchAnalysisJob?.cancel()
        _analysisProgress.update {
            it.copy(isRunning = false, currentStageVi = "Đã tạm dừng mổ xẻ.")
        }
    }

    fun retrySentence(index: Int) {
        val current = _sentenceSlots.value
        if (index !in current.indices) return
        val forceFresh = current[index].analysis != null
        viewModelScope.launch {
            _analysisProgress.update {
                it.copy(
                    isRunning = true,
                    currentSentenceNumber = index + 1,
                    currentStageVi = "Đang mổ xẻ lại câu ${index + 1}..."
                )
            }
            analyzeSingleSlotInternal(index, skipCache = forceFresh)
            val successCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE }
            val failedCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.ERROR }
            _analysisProgress.update {
                it.copy(
                    completedSentences = successCount,
                    isRunning = false,
                    currentStageVi = if (failedCount == 0) {
                        "💎 Đã cập nhật câu ${index + 1} · Hoàn tất $successCount/${it.totalSentences} câu!"
                    } else {
                        "Đã cập nhật câu ${index + 1} · Còn $failedCount câu lỗi."
                    }
                )
            }
        }
    }

    fun retryAllFailedSentences() {
        val failedIndices = _sentenceSlots.value
            .filter { it.status == SentenceAnalysisStatus.ERROR || it.status == SentenceAnalysisStatus.PENDING }
            .map { it.index }
        if (failedIndices.isEmpty()) return

        batchAnalysisJob?.cancel()
        val total = _sentenceSlots.value.size
        batchAnalysisJob = viewModelScope.launch {
            // Manual retry of failed sentences runs 1-by-1 sequentially for highest reliability
            runIndicesConcurrently(
                indices = failedIndices,
                total = total,
                mode = BatchAnalysisMode.SEQUENTIAL_1,
                allowAutoRescue = false
            )
        }
    }

    private suspend fun runIndicesConcurrently(
        indices: List<Int>,
        total: Int,
        mode: BatchAnalysisMode,
        allowAutoRescue: Boolean
    ) {
        val level = activeLevel.value
        val model = _selectedModel.value
        val engineLabel = deepArticleAnalyzer.activeEngineLabel(model)

        // Phase 1: Instant shared-cache pre-pass (0 AI calls, populates cached cards immediately)
        _analysisProgress.value = ArticleAnalysisProgress(
            totalSentences = total,
            completedSentences = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE },
            currentSentenceNumber = indices.firstOrNull()?.plus(1) ?: 1,
            currentStageVi = "⚡ Đang kiểm tra bộ nhớ dùng chung cho ${indices.size} câu...",
            isRunning = true
        )

        val uncachedIndices = mutableListOf<Int>()
        val cacheSemaphore = Semaphore(6)
        val cacheResults = coroutineScope {
            indices.map { idx ->
                async {
                    cacheSemaphore.withPermit {
                        val sentence = _sentenceSlots.value.getOrNull(idx)?.originalSentence.orEmpty()
                        val cached = if (sentence.isNotBlank()) {
                            deepArticleAnalyzer.checkCachedAnalysis(sentence, level, model)
                        } else {
                            null
                        }
                        idx to cached
                    }
                }
            }.awaitAll()
        }

        var cacheHitCount = 0
        cacheResults.forEach { (idx, cached) ->
            if (cached != null) {
                cacheHitCount++
                updateSlot(idx) {
                    it.copy(
                        status = SentenceAnalysisStatus.DONE,
                        analysis = cached,
                        errorMessage = null,
                        stageMessage = ""
                    )
                }
                awardXp(15)
            } else {
                uncachedIndices.add(idx)
            }
        }

        val afterCacheDone = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE }
        if (uncachedIndices.isEmpty()) {
            _analysisProgress.update {
                it.copy(
                    completedSentences = afterCacheDone,
                    currentStageVi = "⚡ Tải tức thì $afterCacheDone/$total câu từ bộ nhớ chung (0 lượt AI)!",
                    isRunning = false
                )
            }
            return
        }

        // Phase 2: Paced concurrent AI wave with adaptive cooldown on errors
        _analysisProgress.update {
            it.copy(
                completedSentences = afterCacheDone,
                currentSentenceNumber = uncachedIndices.first() + 1,
                currentStageVi = if (cacheHitCount > 0) {
                    "⚡ Có sẵn $cacheHitCount câu · Đang mổ xẻ ${uncachedIndices.size} câu qua $engineLabel (${mode.concurrency} luồng)..."
                } else {
                    "⚡ Đang mổ xẻ ${uncachedIndices.size} câu qua $engineLabel (${mode.concurrency} luồng)..."
                }
            )
        }

        val semaphore = Semaphore(mode.concurrency)
        val errorStreak = AtomicInteger(0)
        coroutineScope {
            uncachedIndices.mapIndexed { order, idx ->
                async {
                    // Gentle launch stagger so simultaneous HTTP calls don't burst-hit provider rate limits
                    if (order > 0 && mode.concurrency > 1 && order < mode.concurrency) {
                        delay(order * mode.launchStaggerMs)
                    }
                    semaphore.withPermit {
                        // Adaptive pacing: slow down automatically if upstream starts dropping/throttling
                        val recentErrors = errorStreak.get()
                        if (recentErrors > 0) {
                            delay((recentErrors.coerceAtMost(3) * 600L))
                        } else if (order >= mode.concurrency && mode.launchStaggerMs > 0L) {
                            delay(mode.launchStaggerMs)
                        }

                        val ok = analyzeSingleSlotInternal(idx, skipCache = false)
                        if (ok) {
                            errorStreak.updateAndGet { (it - 1).coerceAtLeast(0) }
                        } else {
                            errorStreak.incrementAndGet()
                        }

                        val successNow = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE }
                        val failedNow = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.ERROR }
                        _analysisProgress.update {
                            it.copy(
                                completedSentences = successNow,
                                currentSentenceNumber = idx + 1,
                                currentStageVi = if (failedNow == 0) {
                                    "⚡ Đã xong $successNow/$total câu ($engineLabel)..."
                                } else {
                                    "⚡ Xong $successNow/$total câu · $failedNow câu sẽ tự cứu cuối vòng..."
                                }
                            )
                        }
                    }
                }
            }.awaitAll()
        }

        // Phase 3: Automatic 1-by-1 sequential rescue pass for any sentence that failed in the concurrent wave
        if (allowAutoRescue) {
            val failedToRescue = _sentenceSlots.value
                .filter { it.status == SentenceAnalysisStatus.ERROR }
                .map { it.index }

            if (failedToRescue.isNotEmpty()) {
                _analysisProgress.update {
                    it.copy(
                        currentStageVi = "🛡️ Tự cứu ${failedToRescue.size} câu bị rớt (chạy tuần tự 1 luồng cho ổn định)..."
                    )
                }
                delay(1200L)
                for ((pos, idx) in failedToRescue.withIndex()) {
                    _analysisProgress.update {
                        it.copy(
                            currentSentenceNumber = idx + 1,
                            currentStageVi = "🛡️ Đang tự cứu câu ${idx + 1} (${pos + 1}/${failedToRescue.size} · 1 luồng ổn định)..."
                        )
                    }
                    analyzeSingleSlotInternal(idx, skipCache = false, rescueMode = true)
                    val successNow = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE }
                    _analysisProgress.update {
                        it.copy(completedSentences = successNow)
                    }
                    if (pos < failedToRescue.lastIndex) {
                        delay(750L)
                    }
                }
            }
        }

        val failedCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.ERROR }
        val successCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE }
        _analysisProgress.update {
            it.copy(
                completedSentences = successCount,
                currentStageVi = if (failedCount == 0) {
                    "💎 Hoàn tất trọn vẹn cả $successCount/$total câu! (+${successCount * 15} XP)"
                } else {
                    "Xong $successCount/$total câu · Còn $failedCount câu lỗi (bấm Thử lại tuần tự)."
                },
                isRunning = false
            )
        }
    }

    private suspend fun analyzeSingleSlotInternal(
        index: Int,
        skipCache: Boolean = false,
        rescueMode: Boolean = false
    ): Boolean {
        val slot = _sentenceSlots.value.getOrNull(index) ?: return false
        val initialStage = if (rescueMode) {
            "🛡️ Đang tự cứu câu ${index + 1} (chế độ 1 luồng ổn định)..."
        } else {
            "⏳ Đang phân tích cấu trúc & từng từ..."
        }
        updateSlot(index) {
            it.copy(
                status = SentenceAnalysisStatus.ANALYZING_PASS_1,
                errorMessage = null,
                stageMessage = initialStage
            )
        }

        return try {
            val result = deepArticleAnalyzer.analyzeSentenceTwoPass(
                sentence = slot.originalSentence,
                level = activeLevel.value,
                selectedModel = _selectedModel.value,
                skipCache = skipCache,
                onStageChanged = { stageMsg ->
                    val isPass2 = stageMsg.contains("Bước 2/2")
                    updateSlot(index) {
                        it.copy(
                            status = if (isPass2) SentenceAnalysisStatus.VERIFYING_PASS_2
                            else SentenceAnalysisStatus.ANALYZING_PASS_1,
                            stageMessage = stageMsg
                        )
                    }
                }
            )
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.DONE,
                    analysis = result,
                    errorMessage = null,
                    stageMessage = ""
                )
            }
            awardXp(15)
            true
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Sentence $index analysis timed out", e)
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.ERROR,
                    errorMessage = "Phản hồi câu ${index + 1} quá lâu. Bấm Thử lại nhé.",
                    stageMessage = ""
                )
            }
            false
        } catch (e: CancellationException) {
            updateSlot(index) {
                if (it.analysis == null) it.copy(status = SentenceAnalysisStatus.PENDING, stageMessage = "") else it
            }
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Sentence $index analysis failed", e)
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.ERROR,
                    errorMessage = FriendlyErrorMapper.toVietnameseMessage(
                        e,
                        "Không phân tích được câu ${index + 1}. Hãy bấm Thử lại."
                    ),
                    stageMessage = ""
                )
            }
            false
        }
    }

    private fun updateSlot(index: Int, transform: (SentenceAnalysisSlot) -> SentenceAnalysisSlot) {
        _sentenceSlots.update { list ->
            list.map { slot -> if (slot.index == index) transform(slot) else slot }
        }
    }

    // --- Deterministic 4-Button SRS Flashcard Rating (Stored Locally + Synced to Cloud) ---
    fun rateFlashcard(word: SavedWord, rating: SrsRating) {
        val currentSnap = _srsSnapshot.value
        val todayKey = currentLocalDateKey()
        val existingRecord = currentSnap.records[word.id]
        val wasNewWord = existingRecord == null || existingRecord.totalReviews == 0

        val updatedRecord = SrsScheduler.applyRating(
            wordId = word.id,
            existing = existingRecord,
            rating = rating
        )

        val baseNewIds = if (currentSnap.todayDateKey == todayKey) currentSnap.newStudiedTodayIds else emptySet()
        val baseReviewed = if (currentSnap.todayDateKey == todayKey) currentSnap.reviewedTodayCount else 0
        val updatedNewIds = if (wasNewWord) baseNewIds + word.id else baseNewIds

        val nextSnapshot = LocalSrsSnapshot(
            records = currentSnap.records + (word.id to updatedRecord),
            todayDateKey = todayKey,
            newStudiedTodayIds = updatedNewIds,
            reviewedTodayCount = baseReviewed + 1
        )
        _srsSnapshot.value = nextSnapshot
        awardXp(10)

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                localSrsStore.save(nextSnapshot)
            }
            val result = firestoreRepository.recordFlashcardReview(
                userId = currentUserId,
                wordId = word.id,
                newMasteryLevel = rating.targetMasteryLevel,
                newReviewCount = word.reviewCount + 1L
            )
            result.onFailure { err ->
                Log.w(TAG, "Cloud sync for flashcard review failed (local SRS saved)", err)
            }
        }
    }

    // --- AI Helper for Flashcards: Examples & Weakness Tip ONLY ---
    fun requestFlashcardAiHelp(word: SavedWord) {
        if (_loadingInsightWordId.value == word.id) return
        val allWords = (wordsState.value as? DataUiState.Success)?.data.orEmpty()
        val records = _srsSnapshot.value.records
        val weakWords = allWords.filter { (records[it.id]?.lapseCount ?: 0) > 0 }
            .sortedByDescending { records[it.id]?.lapseCount ?: 0 }

        viewModelScope.launch {
            _loadingInsightWordId.value = word.id
            _insightError.value = null
            try {
                val insight = comicStoryService.generateFlashcardExamplesAndTip(
                    word = word,
                    frequentlyForgottenWords = weakWords,
                    level = activeLevel.value
                )
                _flashcardInsights.update { it + (word.id to insight) }
                awardXp(5)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Flashcard AI example/tip failed", e)
                _insightError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    "Không tạo được ví dụ AI lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _loadingInsightWordId.value = null
            }
        }
    }

    fun requestWeaknessOverview() {
        if (_isLoadingWeakness.value) return
        val allWords = (wordsState.value as? DataUiState.Success)?.data.orEmpty()
        val records = _srsSnapshot.value.records
        val weakWords = allWords.filter {
            val rec = records[it.id]
            (rec?.lapseCount ?: 0) > 0 || rec?.lastRating == SrsRating.FORGOT || rec?.lastRating == SrsRating.HARD
        }.ifEmpty { allWords.take(8) }

        if (weakWords.isEmpty()) {
            _weaknessError.value = "Chưa có dữ liệu từ hay quên. Hãy ôn vài thẻ trước nhé."
            return
        }

        viewModelScope.launch {
            _isLoadingWeakness.value = true
            _weaknessError.value = null
            try {
                val overview = comicStoryService.analyzeWeaknessOverview(
                    weakWords = weakWords,
                    level = activeLevel.value
                )
                _weaknessOverview.value = overview
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Weakness overview AI failed", e)
                _weaknessError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    "Chưa phân tích được điểm yếu lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isLoadingWeakness.value = false
            }
        }
    }

    // --- Continuous Comic Script + English Prompt Generator (NO image generation API call!) ---
    fun generateNextComicChapter(selectedWordIds: Set<String>, customWordsRaw: String = "") {
        if (_isGeneratingComicScript.value) return
        val savedWords = (wordsState.value as? DataUiState.Success)?.data.orEmpty()

        val pickedFromSaved = if (selectedWordIds.isNotEmpty()) {
            savedWords.filter { it.id in selectedWordIds }
        } else {
            savedWords.sortedByDescending { it.createdAt?.toDate()?.time ?: 0L }.take(10)
        }

        val customWords = customWordsRaw
            .split(",", ";", "\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .take(10)
            .mapIndexed { idx, w ->
                SavedWord(
                    id = "custom_$idx",
                    finnish = w,
                    vietnamese = ""
                )
            }

        val targetWords = (customWords + pickedFromSaved).distinctBy { it.finnish.lowercase() }.take(10)
        if (targetWords.isEmpty()) {
            _comicError.value = "Hãy chọn từ trong Rương từ hoặc nhập vài từ tiếng Phần Lan rồi thử lại."
            return
        }

        val nextEpisode = _comicChapters.value.size + 1
        val previousRecap = _comicChapters.value.lastOrNull()?.recapForNextEpisode
        val style = _selectedComicStyle.value

        viewModelScope.launch {
            _isGeneratingComicScript.value = true
            _comicError.value = null
            try {
                val chapter = comicStoryService.generateComicScript(
                    words = targetWords,
                    style = style,
                    level = activeLevel.value,
                    episodeNumber = nextEpisode,
                    previousRecap = previousRecap
                )
                val updatedList = _comicChapters.value + chapter
                _comicChapters.value = updatedList
                withContext(Dispatchers.IO) {
                    localComicStore.saveChapters(updatedList)
                }
                awardXp(30)
                _snackbarMessage.tryEmit("🎨 Đã tạo Trang $nextEpisode + Prompt vẽ ảnh 2×2! Bấm Copy prompt để vẽ nhé.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Comic script generation failed", e)
                _comicError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    "Không tạo được trang truyện lúc này. Hãy bấm Thử lại."
                )
            } finally {
                _isGeneratingComicScript.value = false
            }
        }
    }

    fun attachComicPageImage(chapterId: String, uri: Uri) {
        viewModelScope.launch {
            val savedPath = withContext(Dispatchers.IO) {
                localComicStore.copyPickedImageForChapter(chapterId, uri)
            }
            if (savedPath == null) {
                _snackbarMessage.tryEmit("Không đọc được ảnh vừa chọn. Vui lòng thử lại.")
                return@launch
            }
            val updated = _comicChapters.value.map { ch ->
                if (ch.id == chapterId) ch.copy(attachedImagePath = savedPath) else ch
            }
            _comicChapters.value = updated
            withContext(Dispatchers.IO) {
                localComicStore.saveChapters(updated)
            }
            awardXp(15)
            _snackbarMessage.tryEmit("🖼️ Đã gắn ảnh vào trang truyện thành công!")
        }
    }

    fun selectOrUpdateLevel(level: CefrLevel) {
        viewModelScope.launch {
            _savingProfile.value = true
            val existingProfile = (profileState.value as? DataUiState.Success)?.data
            val result = if (existingProfile == null) {
                firestoreRepository.createUserProfile(currentUserId, level, userDisplayName)
            } else {
                firestoreRepository.updateUserLevel(currentUserId, level)
            }
            _savingProfile.value = false
            result.onSuccess {
                if (chatHistory.isEmpty()) {
                    _chatMessages.value = listOf(welcomeMessageFor(level))
                }
                _snackbarMessage.tryEmit("Đã chuyển trình độ sang ${level.code} (${level.titleVi}).")
            }.onFailure { err ->
                _snackbarMessage.tryEmit(FriendlyErrorMapper.toVietnameseMessage(err, "Không thể lưu trình độ."))
            }
        }
    }

    fun saveDeepWordToReview(
        word: DeepWordAnalysis,
        sentenceContext: String,
        naturalTranslation: String
    ) {
        val finnishKey = word.baseForm
            .takeIf { it.isNotBlank() && !it.equals("Chưa chắc", ignoreCase = true) }
            ?: word.wordInSentence
        val endingPart = if (word.endings.isNotEmpty()) {
            "${word.stem} + ${word.endings.joinToString(" + ")}"
        } else {
            word.stem
        }
        val keyFormsSummary = buildString {
            append("${word.wordInSentence} ($endingPart)")
            if (word.grammarForm.isNotBlank()) append(" · ${word.grammarForm}")
        }
        val notesSummary = buildString {
            if (word.consonantGradation.isNotBlank() && !word.consonantGradation.equals("Không", ignoreCase = true)) {
                append("K-P-T: ${word.consonantGradation}. ")
            }
            if (word.causedByWord.isNotBlank()) {
                append("Chi phối bởi: ${word.causedByWord}. ")
            }
            if (word.whyUsedHere.isNotBlank()) {
                append(word.whyUsedHere)
            }
        }

        saveWord(
            finnish = finnishKey,
            vietnamese = word.vietnameseGloss.ifBlank { naturalTranslation.take(120) },
            wordType = word.wordType,
            keyForms = keyFormsSummary,
            spokenForm = "",
            exampleSentence = "$sentenceContext ($naturalTranslation)",
            notes = notesSummary
        )
    }

    private val inFlightSaveKeys = java.util.Collections.synchronizedSet(mutableSetOf<String>())

    fun saveWord(
        finnish: String,
        vietnamese: String,
        wordType: String = "",
        keyForms: String = "",
        spokenForm: String = "",
        exampleSentence: String = "",
        notes: String = ""
    ) {
        val normKey = finnish.trim().lowercase()
        if (normKey.isEmpty()) return
        val existingWords = (wordsState.value as? DataUiState.Success<List<SavedWord>>)?.data.orEmpty()
        if (existingWords.any { it.finnish.trim().equals(normKey, ignoreCase = true) }) {
            _snackbarMessage.tryEmit("\"$finnish\" đã có sẵn trong kho từ vựng.")
            return
        }
        if (!inFlightSaveKeys.add(normKey)) return

        viewModelScope.launch {
            try {
                val result = firestoreRepository.addWord(
                    userId = currentUserId,
                    finnish = finnish,
                    vietnamese = vietnamese,
                    wordType = wordType,
                    keyForms = keyForms,
                    spokenForm = spokenForm,
                    exampleSentence = exampleSentence,
                    notes = notes
                )
                result.onSuccess {
                    awardXp(10)
                    _snackbarMessage.tryEmit("Đã lưu \"$finnish\" vào kho từ vựng (+10 XP)!")
                }.onFailure { err ->
                    _snackbarMessage.tryEmit(FriendlyErrorMapper.toVietnameseMessage(err, "Không thể lưu từ vựng."))
                }
            } finally {
                inFlightSaveKeys.remove(normKey)
            }
        }
    }

    fun cancelVocabImport() {
        vocabImportJob?.cancel()
        _vocabImportState.value = VocabImportUiState()
        _snackbarMessage.tryEmit("Đã dừng nhập từ.")
    }

    /**
     * Parses a user-typed word list or `.txt` file content, deduplicates against existing Rương từ,
     * lets AI translate & generate key forms + natural examples + grammar tips in clean batches of 10,
     * and saves every enriched word directly to Firestore.
     */
    fun importWordsWithAi(rawText: String, onDoneSuccess: () -> Unit = {}) {
        if (_vocabImportState.value.isImporting) return
        val parsed = VocabImportParser.parse(rawText)
        if (parsed.isEmpty()) {
            _vocabImportState.value = VocabImportUiState(
                isImporting = false,
                errorMessage = "Không tìm thấy từ tiếng Phần Lan hợp lệ. Hãy nhập mỗi dòng 1 từ hoặc cách nhau bởi dấu phẩy."
            )
            return
        }

        val existingKeys = ((wordsState.value as? DataUiState.Success<List<SavedWord>>)?.data.orEmpty())
            .map { it.finnish.trim().lowercase() }
            .toMutableSet()

        val freshEntries = mutableListOf<RawVocabImportEntry>()
        var skippedDuplicates = 0
        for (entry in parsed) {
            if (entry.finnish.lowercase() in existingKeys) {
                skippedDuplicates++
            } else {
                freshEntries.add(entry)
            }
        }

        if (freshEntries.isEmpty()) {
            _vocabImportState.value = VocabImportUiState()
            _snackbarMessage.tryEmit("Tất cả $skippedDuplicates từ đều đã có sẵn trong Rương từ!")
            onDoneSuccess()
            return
        }

        vocabImportJob?.cancel()
        vocabImportJob = viewModelScope.launch {
            val total = freshEntries.size
            val chunks = freshEntries.chunked(10)
            var savedCount = 0
            var failedChunks = 0
            var lastErrMsg: String? = null
            var processed = 0

            _vocabImportState.value = VocabImportUiState(
                isImporting = true,
                progressText = "✨ AI đang dịch & tạo ví dụ cho $total từ...",
                errorMessage = null
            )

            try {
                for (chunk in chunks) {
                    val startNum = processed + 1
                    val endNum = (processed + chunk.size).coerceAtMost(total)
                    _vocabImportState.value = VocabImportUiState(
                        isImporting = true,
                        progressText = "✨ AI đang dịch & tạo ví dụ (từ $startNum–$endNum / $total)...",
                        errorMessage = null
                    )

                    try {
                        val drafts = comicStoryService.enrichVocabularyBatch(
                            entries = chunk,
                            level = activeLevel.value
                        )
                        for (draft in drafts) {
                            val norm = draft.finnish.trim().lowercase()
                            if (norm.isEmpty() || !existingKeys.add(norm)) continue
                            val addRes = firestoreRepository.addWord(
                                userId = currentUserId,
                                finnish = draft.finnish,
                                vietnamese = draft.vietnamese,
                                wordType = draft.wordType,
                                keyForms = draft.keyForms,
                                spokenForm = draft.spokenForm,
                                exampleSentence = draft.exampleSentence,
                                notes = draft.notes
                            )
                            if (addRes.isSuccess) {
                                savedCount++
                            }
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        failedChunks++
                        lastErrMsg = FriendlyErrorMapper.toVietnameseMessage(
                            e,
                            "AI tạm trục trặc khi dịch nhóm từ $startNum–$endNum."
                        )
                        Log.w(TAG, "Vocab import chunk $startNum-$endNum failed", e)
                    }
                    processed += chunk.size
                    if (processed < total) {
                        delay(350L)
                    }
                }

                if (savedCount > 0) {
                    awardXp((savedCount * 5).coerceAtMost(100))
                    val dupNote = if (skippedDuplicates > 0) " · bỏ qua $skippedDuplicates từ trùng" else ""
                    val failNote = if (failedChunks > 0) " · $failedChunks nhóm lỗi" else ""
                    _snackbarMessage.tryEmit("✅ Đã thêm & AI dịch xong $savedCount từ$dupNote$failNote!")
                    _vocabImportState.value = VocabImportUiState(
                        isImporting = false,
                        progressText = "",
                        errorMessage = if (failedChunks > 0) lastErrMsg else null
                    )
                    if (failedChunks == 0) {
                        onDoneSuccess()
                    }
                } else {
                    _vocabImportState.value = VocabImportUiState(
                        isImporting = false,
                        progressText = "",
                        errorMessage = lastErrMsg ?: "Không thể dịch & lưu danh sách từ lúc này. Hãy bấm Thử lại."
                    )
                }
            } catch (e: CancellationException) {
                _vocabImportState.value = VocabImportUiState()
                throw e
            }
        }
    }

    /**
     * One-tap AI auto-fill for a single Finnish word inside the manual WordEditorDialog.
     */
    suspend fun autoFillSingleWordWithAi(finnish: String): Result<EnrichedWordDraft> {
        val clean = finnish.trim()
        if (clean.isEmpty()) {
            return Result.failure(IllegalArgumentException("Vui lòng nhập từ tiếng Phần Lan trước."))
        }
        return try {
            val drafts = comicStoryService.enrichVocabularyBatch(
                entries = listOf(RawVocabImportEntry(finnish = clean)),
                level = activeLevel.value
            )
            val first = drafts.firstOrNull()
                ?: return Result.failure(IllegalStateException("AI chưa trả về dữ liệu cho từ này. Hãy thử lại."))
            Result.success(first)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(
                IllegalStateException(
                    FriendlyErrorMapper.toVietnameseMessage(e, "Không dịch được từ này lúc này. Hãy thử lại.")
                )
            )
        }
    }

    fun updateWord(
        wordId: String,
        finnish: String,
        vietnamese: String,
        wordType: String,
        keyForms: String,
        spokenForm: String,
        exampleSentence: String,
        notes: String
    ) {
        viewModelScope.launch {
            val result = firestoreRepository.updateWordDetails(
                userId = currentUserId,
                wordId = wordId,
                finnish = finnish,
                vietnamese = vietnamese,
                wordType = wordType,
                keyForms = keyForms,
                spokenForm = spokenForm,
                exampleSentence = exampleSentence,
                notes = notes
            )
            result.onSuccess {
                _snackbarMessage.tryEmit("Đã cập nhật \"$finnish\".")
            }.onFailure { err ->
                _snackbarMessage.tryEmit(FriendlyErrorMapper.toVietnameseMessage(err, "Không thể cập nhật từ."))
            }
        }
    }

    fun deleteWord(word: SavedWord) {
        viewModelScope.launch {
            val result = firestoreRepository.deleteWord(currentUserId, word.id)
            result.onSuccess {
                _snackbarMessage.tryEmit("Đã xoá \"${word.finnish}\".")
            }.onFailure { err ->
                _snackbarMessage.tryEmit(FriendlyErrorMapper.toVietnameseMessage(err, "Không thể xoá từ."))
            }
        }
    }

    fun retryLastChatMessage() {
        val last = lastChatRequest ?: return
        sendChatMessage(last.first, last.second)
    }

    fun sendChatMessage(text: String, image: Bitmap?) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() && image == null) return
        if (_chatSending.value) return
        lastChatRequest = trimmed to image

        val userBubble = ChatMessage(
            id = UUID.randomUUID().toString(),
            fromUser = true,
            text = trimmed.ifEmpty { "Đã gửi ảnh văn bản tiếng Phần Lan" },
            attachedPhotoLabel = if (image != null) "Ảnh đính kèm" else null
        )
        val replyId = UUID.randomUUID().toString()
        val placeholderBot = ChatMessage(
            id = replyId,
            fromUser = false,
            text = "",
            streaming = true
        )

        _chatError.value = null
        _chatSending.value = true
        _chatMessages.value = _chatMessages.value + userBubble + placeholderBot

        viewModelScope.launch {
            try {
                val replyText = geminiService.streamChatReply(
                    history = chatHistory.toList(),
                    userMessage = trimmed,
                    image = image,
                    level = activeLevel.value,
                    onPartialText = { partial ->
                        _chatMessages.value = _chatMessages.value.map { msg ->
                            if (msg.id == replyId) msg.copy(text = partial, streaming = true) else msg
                        }
                    }
                )
                chatHistory.add(content("user") { text(trimmed.ifEmpty { "[Ảnh tiếng Phần Lan]" }) })
                chatHistory.add(content("model") { text(replyText) })
                _chatMessages.value = _chatMessages.value.map { msg ->
                    if (msg.id == replyId) msg.copy(text = replyText, streaming = false) else msg
                }
                awardXp(10)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Chat failed", e)
                _chatMessages.value = _chatMessages.value.filterNot { it.id == replyId }
                _chatError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    "AI Coach tạm không phản hồi. Bấm Thử lại nhé."
                )
            } finally {
                _chatSending.value = false
            }
        }
    }

    fun resetChat() {
        chatHistory.clear()
        lastChatRequest = null
        _chatError.value = null
        _chatMessages.value = listOf(welcomeMessageFor(activeLevel.value))
    }
}
