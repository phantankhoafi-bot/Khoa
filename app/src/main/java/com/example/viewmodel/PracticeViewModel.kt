package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LocalPracticeStore
import com.example.data.PracticeService
import com.example.model.PracticeAnswerEvaluator
import com.example.model.PracticeCategory
import com.example.model.PracticeDrillSession
import com.example.model.PracticeQuestionMode
import com.example.model.QuestionAnswerRecord
import com.example.model.ReadingPassageLesson
import com.example.model.ReadingTopic
import com.example.model.TimerOption
import com.example.model.WeaknessItem
import com.example.util.FriendlyErrorMapper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val TAG_PR_VM = "PracticeViewModel"

class PracticeViewModel(
    private val service: PracticeService,
    private val localStore: LocalPracticeStore,
    initialLevelCode: String = "B1"
) : ViewModel() {

    private val _selectedLevelCode = MutableStateFlow(
        initialLevelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
    )
    val selectedLevelCode: StateFlow<String> = _selectedLevelCode.asStateFlow()

    // --- Timed Grammar Drill State ---
    private val _selectedCategory = MutableStateFlow(PracticeCategory.MIXED)
    val selectedCategory: StateFlow<PracticeCategory> = _selectedCategory.asStateFlow()

    private val _selectedMode = MutableStateFlow(PracticeQuestionMode.MIXED)
    val selectedMode: StateFlow<PracticeQuestionMode> = _selectedMode.asStateFlow()

    private val _selectedTimer = MutableStateFlow(TimerOption.THREE_MIN)
    val selectedTimer: StateFlow<TimerOption> = _selectedTimer.asStateFlow()

    private val _activeDrill = MutableStateFlow<PracticeDrillSession?>(null)
    val activeDrill: StateFlow<PracticeDrillSession?> = _activeDrill.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _drillAnswers = MutableStateFlow<Map<String, QuestionAnswerRecord>>(emptyMap())
    val drillAnswers: StateFlow<Map<String, QuestionAnswerRecord>> = _drillAnswers.asStateFlow()

    private val _fillDrafts = MutableStateFlow<Map<String, String>>(emptyMap())
    val fillDrafts: StateFlow<Map<String, String>> = _fillDrafts.asStateFlow()

    private val _remainingSeconds = MutableStateFlow(0)
    val remainingSeconds: StateFlow<Int> = _remainingSeconds.asStateFlow()

    private val _isDrillFinished = MutableStateFlow(false)
    val isDrillFinished: StateFlow<Boolean> = _isDrillFinished.asStateFlow()

    private val _timedOut = MutableStateFlow(false)
    val timedOut: StateFlow<Boolean> = _timedOut.asStateFlow()

    private val _isGeneratingDrill = MutableStateFlow(false)
    val isGeneratingDrill: StateFlow<Boolean> = _isGeneratingDrill.asStateFlow()

    private val _drillError = MutableStateFlow<String?>(null)
    val drillError: StateFlow<String?> = _drillError.asStateFlow()

    // --- Reading Comprehension State ---
    private val _selectedReadingTopic = MutableStateFlow(ReadingTopic.EVERYDAY)
    val selectedReadingTopic: StateFlow<ReadingTopic> = _selectedReadingTopic.asStateFlow()

    private val _customReadingTopic = MutableStateFlow("")
    val customReadingTopic: StateFlow<String> = _customReadingTopic.asStateFlow()

    private val _readingLessons = MutableStateFlow<List<ReadingPassageLesson>>(emptyList())
    val readingLessons: StateFlow<List<ReadingPassageLesson>> = _readingLessons.asStateFlow()

    private val _activeReading = MutableStateFlow<ReadingPassageLesson?>(null)
    val activeReading: StateFlow<ReadingPassageLesson?> = _activeReading.asStateFlow()

    // questionId -> chosen option index
    private val _readingAnswers = MutableStateFlow<Map<String, Int>>(emptyMap())
    val readingAnswers: StateFlow<Map<String, Int>> = _readingAnswers.asStateFlow()

    private val _isGeneratingReading = MutableStateFlow(false)
    val isGeneratingReading: StateFlow<Boolean> = _isGeneratingReading.asStateFlow()

    private val _readingError = MutableStateFlow<String?>(null)
    val readingError: StateFlow<String?> = _readingError.asStateFlow()

    // --- Weakness List & Stats ---
    private val _weaknesses = MutableStateFlow<List<WeaknessItem>>(emptyList())
    val weaknesses: StateFlow<List<WeaknessItem>> = _weaknesses.asStateFlow()

    private val _totalCompletedDrills = MutableStateFlow(0)
    val totalCompletedDrills: StateFlow<Int> = _totalCompletedDrills.asStateFlow()

    private var timerJob: Job? = null

    init {
        val snap = localStore.loadSnapshot()
        _weaknesses.value = snap.weaknesses
        _readingLessons.value = snap.readingLessons
        _activeReading.value = snap.readingLessons.firstOrNull()
        _totalCompletedDrills.value = snap.totalCompletedDrills
    }

    fun selectLevel(levelCode: String) {
        if (levelCode in setOf("A1", "A2", "B1", "B2")) {
            _selectedLevelCode.value = levelCode
        }
    }

    fun selectCategory(category: PracticeCategory) {
        _selectedCategory.value = category
    }

    fun selectMode(mode: PracticeQuestionMode) {
        _selectedMode.value = mode
    }

    fun selectTimer(timer: TimerOption) {
        _selectedTimer.value = timer
    }

    fun generateTimedDrill(forceWeaknessFocus: Boolean = false) {
        if (_isGeneratingDrill.value) return
        val cat = if (forceWeaknessFocus) {
            PracticeCategory.WEAKNESS_FOCUS
        } else {
            _selectedCategory.value
        }
        if (cat == PracticeCategory.WEAKNESS_FOCUS && _weaknesses.value.isEmpty()) {
            _drillError.value = "Bạn chưa có lỗi nào trong danh sách điểm yếu. Hãy chọn 1 chuyên đề để luyện trước nhé."
            return
        }
        if (forceWeaknessFocus) {
            _selectedCategory.value = PracticeCategory.WEAKNESS_FOCUS
        }

        timerJob?.cancel()
        _isGeneratingDrill.value = true
        _drillError.value = null

        val mode = _selectedMode.value
        val level = _selectedLevelCode.value
        val timerSecs = _selectedTimer.value.seconds
        val currentWeaknesses = _weaknesses.value

        viewModelScope.launch {
            try {
                val session = service.generateTimedDrill(
                    category = cat,
                    mode = mode,
                    levelCode = level,
                    timerSeconds = timerSecs,
                    weaknesses = currentWeaknesses
                )
                _activeDrill.value = session
                _currentQuestionIndex.value = 0
                _drillAnswers.value = emptyMap()
                _fillDrafts.value = emptyMap()
                _isDrillFinished.value = false
                _timedOut.value = false
                _remainingSeconds.value = timerSecs
                if (timerSecs > 0) {
                    startCountdownTimer()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_PR_VM, "Failed to generate timed drill", e)
                _drillError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa tạo được bộ câu hỏi luyện tập lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isGeneratingDrill.value = false
            }
        }
    }

    private fun startCountdownTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_remainingSeconds.value > 0 && !_isDrillFinished.value) {
                delay(1000L)
                val next = (_remainingSeconds.value - 1).coerceAtLeast(0)
                _remainingSeconds.value = next
                if (next == 0) {
                    finishDrill(wasTimeout = true)
                    break
                }
            }
        }
    }

    fun selectQuestionIndex(index: Int) {
        val total = _activeDrill.value?.questions?.size ?: return
        _currentQuestionIndex.value = index.coerceIn(0, (total - 1).coerceAtLeast(0))
    }

    fun updateFillDraft(questionId: String, text: String) {
        _fillDrafts.value = _fillDrafts.value + (questionId to text)
    }

    fun appendCharToFillDraft(questionId: String, ch: String) {
        val cur = _fillDrafts.value[questionId].orEmpty()
        _fillDrafts.value = _fillDrafts.value + (questionId to (cur + ch))
    }

    fun submitDrillAnswer(questionId: String, userAnswer: String) {
        val drill = _activeDrill.value ?: return
        if (_isDrillFinished.value) return
        if (_drillAnswers.value.containsKey(questionId)) return
        val question = drill.questions.firstOrNull { it.id == questionId } ?: return
        val clean = userAnswer.trim()
        if (clean.isEmpty()) return

        val correct = PracticeAnswerEvaluator.isAnswerCorrect(
            userRaw = clean,
            correctAnswer = question.correctAnswer,
            acceptedAnswers = question.acceptedAnswers
        )
        val updatedAnswers = _drillAnswers.value + (questionId to QuestionAnswerRecord(clean, correct))
        _drillAnswers.value = updatedAnswers

        if (!correct) {
            viewModelScope.launch {
                val snap = withContext(Dispatchers.IO) {
                    localStore.recordWeakness(
                        category = question.category,
                        promptFi = question.promptFi,
                        userWrongAnswer = clean,
                        correctAnswer = question.correctAnswer,
                        explanationVi = question.explanationVi
                    )
                }
                _weaknesses.value = snap.weaknesses
            }
        }

        if (updatedAnswers.size >= drill.questions.size) {
            finishDrill(wasTimeout = false)
        }
    }

    fun recordExternalWeakness(
        formulaId: String,
        promptFi: String,
        userWrongAnswer: String,
        correctAnswer: String,
        explanationVi: String
    ) {
        val lower = "${formulaId.lowercase()} ${explanationVi.lowercase()}"
        val category = when {
            "kpt" in lower || "k-p-t" in lower || "astevaihtelu" in lower -> PracticeCategory.KPT
            "rektio" in lower -> PracticeCategory.REKTIO
            "partisiip" in lower || "phân từ" in lower -> PracticeCategory.PARTICIPLES
            "passiiv" in lower || "bị động" in lower -> PracticeCategory.PASSIVE
            else -> PracticeCategory.MIXED
        }
        viewModelScope.launch {
            val snap = withContext(Dispatchers.IO) {
                localStore.recordWeakness(
                    category = category,
                    promptFi = promptFi,
                    userWrongAnswer = userWrongAnswer,
                    correctAnswer = correctAnswer,
                    explanationVi = explanationVi
                )
            }
            _weaknesses.value = snap.weaknesses
        }
    }

    fun finishDrill(wasTimeout: Boolean = false) {
        val drill = _activeDrill.value ?: return
        if (_isDrillFinished.value) return
        timerJob?.cancel()
        _isDrillFinished.value = true
        _timedOut.value = wasTimeout

        val answers = _drillAnswers.value
        val correctCount = answers.values.count { it.isCorrect }
        val unanswered = drill.questions.filterNot { answers.containsKey(it.id) }

        viewModelScope.launch {
            val snap = withContext(Dispatchers.IO) {
                unanswered.forEach { q ->
                    localStore.recordWeakness(
                        category = q.category,
                        promptFi = q.promptFi,
                        userWrongAnswer = if (wasTimeout) "(Hết giờ)" else "(Bỏ trống)",
                        correctAnswer = q.correctAnswer,
                        explanationVi = q.explanationVi
                    )
                }
                localStore.recordDrillOutcome(correctCount, drill.questions.size)
            }
            _weaknesses.value = snap.weaknesses
            _totalCompletedDrills.value = snap.totalCompletedDrills
        }
    }

    // --- Reading Comprehension ---

    fun selectReadingTopic(topic: ReadingTopic) {
        _selectedReadingTopic.value = topic
    }

    fun updateCustomReadingTopic(value: String) {
        _customReadingTopic.value = value
    }

    fun selectReadingLesson(lesson: ReadingPassageLesson) {
        _activeReading.value = lesson
        _readingAnswers.value = emptyMap()
        _readingError.value = null
    }

    fun deleteReadingLesson(lessonId: String) {
        viewModelScope.launch {
            val snap = withContext(Dispatchers.IO) {
                localStore.deleteReadingLesson(lessonId)
            }
            _readingLessons.value = snap.readingLessons
            if (_activeReading.value?.id == lessonId) {
                _activeReading.value = snap.readingLessons.firstOrNull()
                _readingAnswers.value = emptyMap()
            }
        }
    }

    fun generateReadingPassage() {
        if (_isGeneratingReading.value) return
        _isGeneratingReading.value = true
        _readingError.value = null

        val topic = _selectedReadingTopic.value
        val custom = _customReadingTopic.value
        val level = _selectedLevelCode.value

        viewModelScope.launch {
            try {
                val lesson = service.generateReadingPassage(
                    topic = topic,
                    customTopic = custom,
                    levelCode = level
                )
                val snap = withContext(Dispatchers.IO) {
                    localStore.saveReadingLesson(lesson)
                }
                _readingLessons.value = snap.readingLessons
                _activeReading.value = lesson
                _readingAnswers.value = emptyMap()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_PR_VM, "Failed to generate reading passage", e)
                _readingError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa tạo được bài đọc hiểu lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isGeneratingReading.value = false
            }
        }
    }

    fun answerReadingQuestion(questionId: String, optionIndex: Int) {
        val lesson = _activeReading.value ?: return
        if (_readingAnswers.value.containsKey(questionId)) return
        val q = lesson.questions.firstOrNull { it.id == questionId } ?: return
        _readingAnswers.value = _readingAnswers.value + (questionId to optionIndex)

        if (optionIndex != q.correctIndex) {
            val chosenText = q.options.getOrElse(optionIndex) { "" }
            val correctText = q.options.getOrElse(q.correctIndex) { "" }
            viewModelScope.launch {
                val snap = withContext(Dispatchers.IO) {
                    localStore.recordWeakness(
                        category = PracticeCategory.READING,
                        promptFi = "${lesson.titleFi}: ${q.questionFi}",
                        userWrongAnswer = chosenText,
                        correctAnswer = correctText,
                        explanationVi = buildString {
                            if (q.evidenceQuoteFi.isNotBlank()) append("Dẫn chứng: \"${q.evidenceQuoteFi}\". ")
                            append(q.explanationVi)
                        }
                    )
                }
                _weaknesses.value = snap.weaknesses
            }
        }
    }

    fun resetReadingAnswers() {
        _readingAnswers.value = emptyMap()
    }

    // --- Weakness Management ---

    fun markWeaknessMastered(weaknessId: String) {
        viewModelScope.launch {
            val snap = withContext(Dispatchers.IO) {
                localStore.markWeaknessMastered(weaknessId)
            }
            _weaknesses.value = snap.weaknesses
        }
    }

    override fun onCleared() {
        timerJob?.cancel()
        super.onCleared()
    }
}
