package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ListenSpeakService
import com.example.data.LocalListenSpeakStore
import com.example.model.ListenTopic
import com.example.model.ListeningDialogueLesson
import com.example.model.SpeakingEvaluation
import com.example.util.FriendlyErrorMapper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private const val TAG_LS_VM = "ListenSpeakViewModel"

class ListenSpeakViewModel(
    private val listenSpeakService: ListenSpeakService,
    private val localStore: LocalListenSpeakStore,
    initialLevelCode: String = "B1"
) : ViewModel() {

    private val _selectedLevelCode = MutableStateFlow(
        initialLevelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
    )
    val selectedLevelCode: StateFlow<String> = _selectedLevelCode.asStateFlow()

    private val _selectedTopic = MutableStateFlow(ListenTopic.CAFE)
    val selectedTopic: StateFlow<ListenTopic> = _selectedTopic.asStateFlow()

    private val _customTopic = MutableStateFlow("")
    val customTopic: StateFlow<String> = _customTopic.asStateFlow()

    private val _lessons = MutableStateFlow<List<ListeningDialogueLesson>>(emptyList())
    val lessons: StateFlow<List<ListeningDialogueLesson>> = _lessons.asStateFlow()

    private val _activeLesson = MutableStateFlow<ListeningDialogueLesson?>(null)
    val activeLesson: StateFlow<ListeningDialogueLesson?> = _activeLesson.asStateFlow()

    private val _isGeneratingLesson = MutableStateFlow(false)
    val isGeneratingLesson: StateFlow<Boolean> = _isGeneratingLesson.asStateFlow()

    private val _lessonError = MutableStateFlow<String?>(null)
    val lessonError: StateFlow<String?> = _lessonError.asStateFlow()

    // questionId -> selected option index
    private val _selectedAnswers = MutableStateFlow<Map<String, Int>>(emptyMap())
    val selectedAnswers: StateFlow<Map<String, Int>> = _selectedAnswers.asStateFlow()

    // Speaking coach state
    private val _speakingTargetFi = MutableStateFlow("")
    val speakingTargetFi: StateFlow<String> = _speakingTargetFi.asStateFlow()

    private val _speakingTargetVi = MutableStateFlow("")
    val speakingTargetVi: StateFlow<String> = _speakingTargetVi.asStateFlow()

    private val _lastRecordedFile = MutableStateFlow<File?>(null)
    val lastRecordedFile: StateFlow<File?> = _lastRecordedFile.asStateFlow()

    private val _lastRecognizedText = MutableStateFlow("")
    val lastRecognizedText: StateFlow<String> = _lastRecognizedText.asStateFlow()

    private val _isEvaluatingSpeech = MutableStateFlow(false)
    val isEvaluatingSpeech: StateFlow<Boolean> = _isEvaluatingSpeech.asStateFlow()

    private val _speakingEvaluation = MutableStateFlow<SpeakingEvaluation?>(null)
    val speakingEvaluation: StateFlow<SpeakingEvaluation?> = _speakingEvaluation.asStateFlow()

    private val _speakingError = MutableStateFlow<String?>(null)
    val speakingError: StateFlow<String?> = _speakingError.asStateFlow()

    private var lastEvalWasAudio: Boolean = true

    init {
        val saved = localStore.loadLessons()
        _lessons.value = saved
        saved.firstOrNull()?.let { selectLesson(it) }
    }

    fun selectLevel(levelCode: String) {
        if (levelCode in setOf("A1", "A2", "B1", "B2")) {
            _selectedLevelCode.value = levelCode
        }
    }

    fun selectTopic(topic: ListenTopic) {
        _selectedTopic.value = topic
    }

    fun updateCustomTopic(value: String) {
        _customTopic.value = value
    }

    fun selectLesson(lesson: ListeningDialogueLesson) {
        _activeLesson.value = lesson
        _selectedAnswers.value = emptyMap()
        _speakingTargetFi.value = lesson.speakingPromptFi
        _speakingTargetVi.value = lesson.speakingPromptVi
        _speakingEvaluation.value = null
        _speakingError.value = null
    }

    fun deleteLesson(lessonId: String) {
        val updated = localStore.deleteLesson(lessonId)
        _lessons.value = updated
        if (_activeLesson.value?.id == lessonId) {
            val next = updated.firstOrNull()
            if (next != null) {
                selectLesson(next)
            } else {
                _activeLesson.value = null
                _selectedAnswers.value = emptyMap()
            }
        }
    }

    fun generateDialogueLesson() {
        if (_isGeneratingLesson.value) return
        _isGeneratingLesson.value = true
        _lessonError.value = null

        val topic = _selectedTopic.value
        val custom = _customTopic.value
        val level = _selectedLevelCode.value

        viewModelScope.launch {
            try {
                val lesson = listenSpeakService.generateDialogueLesson(
                    topic = topic,
                    customTopic = custom,
                    levelCode = level
                )
                val updated = withContext(Dispatchers.IO) {
                    localStore.saveLesson(lesson)
                }
                _lessons.value = updated
                selectLesson(lesson)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_LS_VM, "Failed to generate listening dialogue lesson", e)
                _lessonError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa tạo được hội thoại lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isGeneratingLesson.value = false
            }
        }
    }

    fun selectAnswer(questionId: String, optionIndex: Int) {
        _selectedAnswers.value = _selectedAnswers.value + (questionId to optionIndex)
    }

    fun resetQuizAnswers() {
        _selectedAnswers.value = emptyMap()
    }

    fun setSpeakingTarget(finnish: String, vietnamese: String) {
        _speakingTargetFi.value = finnish.trim()
        _speakingTargetVi.value = vietnamese.trim()
        _speakingEvaluation.value = null
        _speakingError.value = null
    }

    fun updateLiveRecognizedText(text: String) {
        _lastRecognizedText.value = text
    }

    fun setSpeakingError(message: String) {
        _speakingError.value = message
    }

    fun evaluateAudioFile(audioFile: File) {
        if (_isEvaluatingSpeech.value) return
        _lastRecordedFile.value = audioFile
        lastEvalWasAudio = true
        _isEvaluatingSpeech.value = true
        _speakingError.value = null

        val targetFi = _speakingTargetFi.value.ifBlank { _activeLesson.value?.speakingPromptFi.orEmpty() }
        val contextVi = _activeLesson.value?.contextVi.orEmpty()
        val level = _selectedLevelCode.value

        viewModelScope.launch {
            try {
                val bytes = withContext(Dispatchers.IO) { audioFile.readBytes() }
                if (bytes.size < 400) {
                    _speakingError.value = "Bản ghi âm quá ngắn. Hãy bấm giữ hoặc nói rõ ít nhất 1–2 giây nhé."
                    return@launch
                }
                val eval = listenSpeakService.evaluateRecordedAudio(
                    audioBytes = bytes,
                    targetReferenceFi = targetFi,
                    contextVi = contextVi,
                    levelCode = level
                )
                _lastRecognizedText.value = eval.recognizedFinnish
                _speakingEvaluation.value = eval
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_LS_VM, "Failed to evaluate recorded Finnish audio", e)
                _speakingError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa chấm được đoạn ghi âm lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isEvaluatingSpeech.value = false
            }
        }
    }

    fun evaluateRecognizedSpeech(recognizedText: String) {
        val clean = recognizedText.trim()
        if (clean.isEmpty()) {
            _speakingError.value = "Chưa nhận được câu tiếng Phần Lan. Hãy thử nói lại."
            return
        }
        if (_isEvaluatingSpeech.value) return
        _lastRecognizedText.value = clean
        lastEvalWasAudio = false
        _isEvaluatingSpeech.value = true
        _speakingError.value = null

        val targetFi = _speakingTargetFi.value.ifBlank { _activeLesson.value?.speakingPromptFi.orEmpty() }
        val contextVi = _activeLesson.value?.contextVi.orEmpty()
        val level = _selectedLevelCode.value

        viewModelScope.launch {
            try {
                val eval = listenSpeakService.evaluateRecognizedText(
                    recognizedFi = clean,
                    targetReferenceFi = targetFi,
                    contextVi = contextVi,
                    levelCode = level
                )
                _speakingEvaluation.value = eval
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_LS_VM, "Failed to evaluate recognized Finnish speech", e)
                _speakingError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa phân tích được câu vừa nói. Bấm Thử lại nhé."
                )
            } finally {
                _isEvaluatingSpeech.value = false
            }
        }
    }

    fun retryLastEvaluation() {
        if (lastEvalWasAudio) {
            val file = _lastRecordedFile.value
            if (file != null && file.exists()) {
                evaluateAudioFile(file)
            } else {
                _speakingError.value = "Chưa có bản ghi âm gần nhất. Hãy bấm Ghi âm để nói lại."
            }
        } else {
            val text = _lastRecognizedText.value
            if (text.isNotBlank()) {
                evaluateRecognizedSpeech(text)
            } else {
                _speakingError.value = "Chưa có câu nhận giọng gần nhất. Hãy bấm Nhận giọng để nói lại."
            }
        }
    }
}
