package com.example.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ArticleFetcher
import com.example.data.DeepArticleAnalyzerService
import com.example.data.FirestoreRepository
import com.example.data.GeminiTutorService
import com.example.data.splitFinnishSentences
import com.example.model.ArticleAnalysisProgress
import com.example.model.CefrLevel
import com.example.model.ChatMessage
import com.example.model.DEFAULT_TEST_SENTENCE
import com.example.model.DataUiState
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.SavedWord
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.model.UserProfile
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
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
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "SuomiProVM"
private const val STOP_TIMEOUT_MS = 5000L

class SuomiVietViewModel(
    private val firestoreRepository: FirestoreRepository,
    private val geminiService: GeminiTutorService,
    private val deepArticleAnalyzer: DeepArticleAnalyzerService,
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

    // --- Selected Gemini Model (stronger default for deep analysis) ---
    private val _selectedModel = MutableStateFlow(GeminiModelOption.HYDROGEN_DEEP)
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

    private fun welcomeMessageFor(level: CefrLevel): ChatMessage = ChatMessage(
        id = "coach_welcome_${level.code}",
        fromUser = false,
        text = "Moikka! Olen SUOMI PRO AI Coach (${level.code} · Hoiva-avustaja & YKI). Kysy mitä tahansa suomen kielestä tai harjoitellaan yhdessä!\n🇻🇳 Chào bạn! Mình là AI Coach của SUOMI PRO. Bạn có thể hỏi bất kỳ câu hỏi ngữ pháp nào từ bài báo đang mổ xẻ hoặc luyện hội thoại tiếng Phần Lan nhé."
    )

    fun setSelectedModel(option: GeminiModelOption) {
        _selectedModel.value = option
        _snackbarMessage.tryEmit("Đã chọn mô hình: ${option.displayNameVi}")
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
                    "Đã quét xong ${fetched.title.ifBlank { "bài báo" }} ($count câu). Bấm Mổ xẻ để phân tích!"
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
            val total = sentences.size
            _analysisProgress.value = ArticleAnalysisProgress(
                totalSentences = total,
                completedSentences = 0,
                currentSentenceNumber = 1,
                currentStageVi = "Đang khởi động mổ xẻ $total câu...",
                isRunning = true
            )

            for (idx in sentences.indices) {
                analyzeSingleSlotInternal(idx, total)
                val doneCount = _sentenceSlots.value.count {
                    it.status == SentenceAnalysisStatus.DONE || it.status == SentenceAnalysisStatus.ERROR
                }
                _analysisProgress.value = _analysisProgress.value.copy(
                    completedSentences = doneCount,
                    currentSentenceNumber = (idx + 2).coerceAtMost(total)
                )
            }

            val failedCount = _sentenceSlots.value.count { it.status == SentenceAnalysisStatus.ERROR }
            _analysisProgress.value = _analysisProgress.value.copy(
                completedSentences = total,
                currentStageVi = if (failedCount == 0) {
                    "Hoàn tất mổ xẻ & kiểm duyệt 2 lớp cho cả $total câu!"
                } else {
                    "Hoàn tất với $failedCount câu bị lỗi — bạn có thể bấm Thử lại các câu lỗi."
                },
                isRunning = false
            )
        }
    }

    fun cancelArticleAnalysis() {
        batchAnalysisJob?.cancel()
        _analysisProgress.value = _analysisProgress.value.copy(
            isRunning = false,
            currentStageVi = "Đã tạm dừng quá trình mổ xẻ."
        )
    }

    fun retrySentence(index: Int) {
        val current = _sentenceSlots.value
        if (index !in current.indices) return
        viewModelScope.launch {
            _analysisProgress.value = _analysisProgress.value.copy(
                isRunning = true,
                currentSentenceNumber = index + 1,
                currentStageVi = "Đang mổ xẻ lại câu ${index + 1}..."
            )
            analyzeSingleSlotInternal(index, current.size)
            val doneCount = _sentenceSlots.value.count {
                it.status == SentenceAnalysisStatus.DONE || it.status == SentenceAnalysisStatus.ERROR
            }
            _analysisProgress.value = _analysisProgress.value.copy(
                completedSentences = doneCount,
                isRunning = false,
                currentStageVi = "Đã cập nhật câu ${index + 1}."
            )
        }
    }

    fun retryAllFailedSentences() {
        val failedIndices = _sentenceSlots.value
            .filter { it.status == SentenceAnalysisStatus.ERROR || it.status == SentenceAnalysisStatus.PENDING }
            .map { it.index }
        if (failedIndices.isEmpty()) return

        batchAnalysisJob?.cancel()
        batchAnalysisJob = viewModelScope.launch {
            val total = _sentenceSlots.value.size
            _analysisProgress.value = _analysisProgress.value.copy(
                isRunning = true,
                currentStageVi = "Đang thử lại ${failedIndices.size} câu chưa xong..."
            )
            for (idx in failedIndices) {
                analyzeSingleSlotInternal(idx, total)
                val doneCount = _sentenceSlots.value.count {
                    it.status == SentenceAnalysisStatus.DONE || it.status == SentenceAnalysisStatus.ERROR
                }
                _analysisProgress.value = _analysisProgress.value.copy(completedSentences = doneCount)
            }
            _analysisProgress.value = _analysisProgress.value.copy(
                isRunning = false,
                currentStageVi = "Đã hoàn tất thử lại các câu lỗi."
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
                    _analysisProgress.value = _analysisProgress.value.copy(
                        currentSentenceNumber = index + 1,
                        currentStageVi = "Câu ${index + 1}/$total · $stageMsg"
                    )
                }
            )
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.DONE,
                    analysis = result,
                    errorMessage = null
                )
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Sentence $index analysis timed out", e)
            updateSlot(index) {
                it.copy(
                    status = SentenceAnalysisStatus.ERROR,
                    errorMessage = "Quá thời gian chờ phân tích câu ${index + 1}. Bấm Thử lại hoặc chuyển sang mô hình nhanh hơn."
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
        _sentenceSlots.value = _sentenceSlots.value.map { slot ->
            if (slot.index == index) transform(slot) else slot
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
                _snackbarMessage.tryEmit("Đã lưu \"$finnish\" vào kho Ôn & Anki!")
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
            result.onFailure { err ->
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
