package com.example.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ArticleFetcher
import com.example.data.ComicStoryService
import com.example.data.DeepArticleAnalyzerService
import com.example.data.FirestoreRepository
import com.example.data.GeminiTutorService
import com.example.data.splitFinnishSentences
import com.example.model.ArticleAnalysisProgress
import com.example.model.CefrLevel
import com.example.model.ChatMessage
import com.example.model.ComicChapter
import com.example.model.ComicStyle
import com.example.model.DEFAULT_TEST_SENTENCE
import com.example.model.DataUiState
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.SavedWord
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.model.SmartDailyPlan
import com.example.model.UserProfile
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import java.util.UUID

private const val TAG = "SuomiProVM"
private const val STOP_TIMEOUT_MS = 5000L
private const val MAX_CONCURRENT_SENTENCES = 3

class SuomiVietViewModel(
    private val firestoreRepository: FirestoreRepository,
    private val geminiService: GeminiTutorService,
    private val deepArticleAnalyzer: DeepArticleAnalyzerService,
    private val comicStoryService: ComicStoryService,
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
                emit(DataUiState.Error(rootError.message ?: "Không thể tải hồ sơ học tập."))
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
                emit(DataUiState.Error(rootError.message ?: "Không thể tải kho từ vựng."))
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

    // --- Selected Gemini Model ---
    private val _selectedModel = MutableStateFlow(GeminiModelOption.HYDROGEN_BALANCED)
    val selectedModel: StateFlow<GeminiModelOption> = _selectedModel.asStateFlow()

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

    // --- Smart AI Daily Flashcard Scheduler ---
    private val _smartDailyPlan = MutableStateFlow<SmartDailyPlan?>(null)
    val smartDailyPlan: StateFlow<SmartDailyPlan?> = _smartDailyPlan.asStateFlow()

    private val _isBuildingSmartPlan = MutableStateFlow(false)
    val isBuildingSmartPlan: StateFlow<Boolean> = _isBuildingSmartPlan.asStateFlow()

    // --- Continuous AI Manga Studio (from new Anki words) ---
    private val _selectedComicStyle = MutableStateFlow(ComicStyle.DORAEMON)
    val selectedComicStyle: StateFlow<ComicStyle> = _selectedComicStyle.asStateFlow()

    private val _comicChapters = MutableStateFlow<List<ComicChapter>>(emptyList())
    val comicChapters: StateFlow<List<ComicChapter>> = _comicChapters.asStateFlow()

    private val _isGeneratingComicScript = MutableStateFlow(false)
    val isGeneratingComicScript: StateFlow<Boolean> = _isGeneratingComicScript.asStateFlow()

    private val _comicError = MutableStateFlow<String?>(null)
    val comicError: StateFlow<String?> = _comicError.asStateFlow()

    // --- AI Coach Chat State ---
    private val chatHistory = mutableListOf<Content>()
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(listOf(welcomeMessageFor(CefrLevel.B1)))
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _chatSending = MutableStateFlow(false)
    val chatSending: StateFlow<Boolean> = _chatSending.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    // --- Snackbar Events ---
    private val _snackbarMessage = MutableSharedFlow<String>(extraBufferCapacity = 8)
    val snackbarMessage: SharedFlow<String> = _snackbarMessage.asSharedFlow()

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
                _urlFetchError.value = err.message
                    ?: "Không tải được bài từ link này. Vui lòng copy và dán nội dung bài báo vào ô bên dưới."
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
            runIndicesConcurrently(sentences.indices.toList(), sentences.size)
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
        viewModelScope.launch {
            _analysisProgress.update {
                it.copy(
                    isRunning = true,
                    currentSentenceNumber = index + 1,
                    currentStageVi = "Đang mổ xẻ lại câu ${index + 1}..."
                )
            }
            analyzeSingleSlotInternal(index, current.size)
            val doneCount = _sentenceSlots.value.count {
                it.status == SentenceAnalysisStatus.DONE || it.status == SentenceAnalysisStatus.ERROR
            }
            _analysisProgress.update {
                it.copy(
                    completedSentences = doneCount,
                    isRunning = false,
                    currentStageVi = "Đã cập nhật câu ${index + 1}."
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
            runIndicesConcurrently(failedIndices, total)
        }
    }

    private suspend fun runIndicesConcurrently(indices: List<Int>, total: Int) {
        _analysisProgress.value = ArticleAnalysisProgress(
            totalSentences = total,
            completedSentences = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE },
            currentSentenceNumber = indices.firstOrNull()?.plus(1) ?: 1,
            currentStageVi = "⚡ Đang chạy đồng loạt ${indices.size} câu (${MAX_CONCURRENT_SENTENCES} luồng)...",
            isRunning = true
        )

        val semaphore = Semaphore(MAX_CONCURRENT_SENTENCES)
        coroutineScope {
            indices.map { idx ->
                async {
                    semaphore.withPermit {
                        analyzeSingleSlotInternal(idx, total)
                        val doneCount = _sentenceSlots.value.count {
                            it.status == SentenceAnalysisStatus.DONE || it.status == SentenceAnalysisStatus.ERROR
                        }
                        _analysisProgress.update {
                            it.copy(
                                completedSentences = doneCount,
                                currentStageVi = "⚡ Đã xong $doneCount/$total câu..."
                            )
                        }
                    }
                }
            }.awaitAll()
        }

        val failedCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.ERROR }
        val successCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.DONE }
        _analysisProgress.update {
            it.copy(
                completedSentences = total,
                currentStageVi = if (failedCount == 0) {
                    "💎 Hoàn tất đồng loạt cả $successCount câu! (+${successCount * 15} XP)"
                } else {
                    "Xong $successCount/$total câu · $failedCount câu lỗi (bấm Thử lại)."
                },
                isRunning = false
            )
        }
    }

    private suspend fun analyzeSingleSlotInternal(index: Int, total: Int) {
        val slot = _sentenceSlots.value.getOrNull(index) ?: return
        updateSlot(index) {
            it.copy(status = SentenceAnalysisStatus.ANALYZING_PASS_1, errorMessage = null)
        }

        try {
            val result = deepArticleAnalyzer.analyzeSentenceTwoPass(
                sentence = slot.originalSentence,
                level = activeLevel.value,
                selectedModel = _selectedModel.value,
                onStageChanged = { stageMsg ->
                    val isPass2 = stageMsg.contains("Bước 2/2")
                    updateSlot(index) {
                        it.copy(
                            status = if (isPass2) SentenceAnalysisStatus.VERIFYING_PASS_2
                            else SentenceAnalysisStatus.ANALYZING_PASS_1
                        )
                    }
                }
            )
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.DONE,
                    analysis = result,
                    errorMessage = null
                )
            }
            awardXp(15)
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Sentence $index analysis timed out", e)
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.ERROR,
                    errorMessage = "Quá thời gian chờ câu ${index + 1}. Bấm Thử lại nhé."
                )
            }
        } catch (e: CancellationException) {
            updateSlot(index) {
                if (it.analysis == null) it.copy(status = SentenceAnalysisStatus.PENDING) else it
            }
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Sentence $index analysis failed", e)
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.ERROR,
                    errorMessage = e.localizedMessage ?: "Lỗi phân tích câu ${index + 1}."
                )
            }
        }
    }

    private fun updateSlot(index: Int, transform: (SentenceAnalysisSlot) -> SentenceAnalysisSlot) {
        _sentenceSlots.update { list ->
            list.map { slot -> if (slot.index == index) transform(slot) else slot }
        }
    }

    // --- Smart AI Daily Flashcard Ordering ---
    fun refreshSmartDailyPlan() {
        val words = (wordsState.value as? DataUiState.Success)?.data.orEmpty()
        if (words.isEmpty()) {
            _snackbarMessage.tryEmit("Chưa có từ nào trong Rương từ để AI xếp lịch.")
            return
        }
        if (_isBuildingSmartPlan.value) return

        viewModelScope.launch {
            _isBuildingSmartPlan.value = true
            try {
                val plan = comicStoryService.buildSmartDailyFlashcardPlan(
                    words = words,
                    level = activeLevel.value
                )
                _smartDailyPlan.value = plan
                _snackbarMessage.tryEmit("🧠 AI đã sắp xếp ${plan.items.size} thẻ ôn tập hôm nay theo độ khó!")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Smart daily flashcard plan failed", e)
                _snackbarMessage.tryEmit(e.localizedMessage ?: "Không thể xếp lịch AI lúc này.")
            } finally {
                _isBuildingSmartPlan.value = false
            }
        }
    }

    // --- Continuous AI Manga Page Generator ---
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
            _comicError.value = "Hãy lưu ít nhất 1 từ mới vào Rương từ hoặc nhập vài từ tiếng Phần Lan phía trên để AI vẽ truyện tranh!"
            return
        }

        val nextEpisode = _comicChapters.value.size + 1
        val previousRecap = _comicChapters.value.lastOrNull()?.recapForNextEpisode
        val style = _selectedComicStyle.value

        viewModelScope.launch {
            _isGeneratingComicScript.value = true
            _comicError.value = null
            try {
                // Step 1: Generate continuous 4-panel script weaving all selected words
                val chapter = comicStoryService.generateComicScript(
                    words = targetWords,
                    style = style,
                    level = activeLevel.value,
                    episodeNumber = nextEpisode,
                    previousRecap = previousRecap
                )
                _comicChapters.update { it + chapter }
                _isGeneratingComicScript.value = false
                awardXp(30)
                _snackbarMessage.tryEmit("🎨 Đã viết xong kịch bản Trang $nextEpisode! AI đang vẽ trang truyện...")

                // Step 2: Generate real 4-panel manga artwork via Nano Banana 2.1
                generateArtworkForChapter(chapter)
            } catch (e: TimeoutCancellationException) {
                _isGeneratingComicScript.value = false
                _comicError.value = "Quá thời gian viết kịch bản truyện. Bạn bấm tạo lại nhé!"
            } catch (e: CancellationException) {
                _isGeneratingComicScript.value = false
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Comic script generation failed", e)
                _isGeneratingComicScript.value = false
                _comicError.value = e.localizedMessage ?: "Không thể tạo trang truyện lúc này."
            }
        }
    }

    fun retryComicArtwork(chapterId: String) {
        val chapter = _comicChapters.value.firstOrNull { it.id == chapterId } ?: return
        viewModelScope.launch {
            _comicChapters.update { list ->
                list.map { if (it.id == chapterId) it.copy(isGeneratingImage = true, imageError = null) else it }
            }
            generateArtworkForChapter(chapter)
        }
    }

    private suspend fun generateArtworkForChapter(chapter: ComicChapter) {
        try {
            val bitmap = comicStoryService.generateComicPageArtwork(chapter)
            _comicChapters.update { list ->
                list.map {
                    if (it.id == chapter.id) {
                        it.copy(artworkBitmap = bitmap, isGeneratingImage = false, imageError = null)
                    } else it
                }
            }
            awardXp(20)
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Comic artwork timed out", e)
            _comicChapters.update { list ->
                list.map {
                    if (it.id == chapter.id) {
                        it.copy(
                            isGeneratingImage = false,
                            imageError = "Vẽ tranh quá 60 giây. Bấm Vẽ lại tranh để thử tiếp (lời thoại đã sẵn sàng bên dưới!)."
                        )
                    } else it
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Comic artwork generation failed", e)
            _comicChapters.update { list ->
                list.map {
                    if (it.id == chapter.id) {
                        it.copy(
                            isGeneratingImage = false,
                            imageError = e.localizedMessage ?: "Không thể vẽ ảnh trang truyện lúc này."
                        )
                    } else it
                }
            }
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
                _snackbarMessage.tryEmit(err.localizedMessage ?: "Không thể lưu trình độ.")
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

    fun saveWord(
        finnish: String,
        vietnamese: String,
        wordType: String = "",
        keyForms: String = "",
        spokenForm: String = "",
        exampleSentence: String = "",
        notes: String = ""
    ) {
        viewModelScope.launch {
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
                _snackbarMessage.tryEmit("💎 Đã cất \"$finnish\" vào Rương từ (+10 XP)!")
            }.onFailure { err ->
                _snackbarMessage.tryEmit(err.localizedMessage ?: "Không thể lưu từ vựng.")
            }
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
                _snackbarMessage.tryEmit(err.localizedMessage ?: "Không thể cập nhật từ.")
            }
        }
    }

    fun recordFlashcardReview(word: SavedWord, newMasteryLevel: Long) {
        viewModelScope.launch {
            val result = firestoreRepository.recordFlashcardReview(
                userId = currentUserId,
                wordId = word.id,
                newMasteryLevel = newMasteryLevel,
                newReviewCount = word.reviewCount + 1L
            )
            result.onSuccess {
                awardXp(10)
            }.onFailure { err ->
                _snackbarMessage.tryEmit(err.localizedMessage ?: "Không thể lưu tiến độ ôn tập.")
            }
        }
    }

    fun deleteWord(word: SavedWord) {
        viewModelScope.launch {
            val result = firestoreRepository.deleteWord(currentUserId, word.id)
            result.onSuccess {
                _snackbarMessage.tryEmit("Đã xoá \"${word.finnish}\".")
            }.onFailure { err ->
                _snackbarMessage.tryEmit(err.localizedMessage ?: "Không thể xoá từ.")
            }
        }
    }

    fun sendChatMessage(text: String, image: Bitmap?) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() && image == null) return
        if (_chatSending.value) return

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
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Chat timed out", e)
                _chatMessages.value = _chatMessages.value.filterNot { it.id == replyId }
                _chatError.value = "Phản hồi quá thời gian chờ. Vui lòng thử lại."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Chat failed", e)
                _chatMessages.value = _chatMessages.value.filterNot { it.id == replyId }
                _chatError.value = e.localizedMessage ?: "Không thể gửi tin nhắn lúc này."
            } finally {
                _chatSending.value = false
            }
        }
    }

    fun resetChat() {
        chatHistory.clear()
        _chatError.value = null
        _chatMessages.value = listOf(welcomeMessageFor(activeLevel.value))
    }
}
