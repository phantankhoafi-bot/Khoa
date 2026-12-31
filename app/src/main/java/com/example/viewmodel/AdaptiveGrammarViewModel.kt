package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AdaptiveGrammarService
import com.example.data.GrammarFormulaBank
import com.example.data.LocalAdaptiveGrammarStore
import com.example.model.AdaptiveAnswerRecord
import com.example.model.AdaptiveDailyGrammarSummary
import com.example.model.AdaptiveGrammarEngine
import com.example.model.AdaptiveGrammarProfile
import com.example.model.AdaptiveGrammarQuestion
import com.example.model.AdaptiveGrammarSession
import com.example.model.AdaptiveSessionMode
import com.example.model.PracticeCategory
import com.example.model.WeaknessItem
import com.example.util.FriendlyErrorMapper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val TAG_AG_VM = "AdaptiveGrammarVM"

data class AdaptiveGrammarUiState(
    val profile: AdaptiveGrammarProfile = AdaptiveGrammarProfile(),
    val activeSession: AdaptiveGrammarSession? = null,
    val currentQuestionIndex: Int = 0,
    val fillDrafts: Map<String, String> = emptyMap(),
    val isGenerating: Boolean = false,
    val loadingStageVi: String = "",
    val errorVi: String? = null,
    val dailySummary: AdaptiveDailyGrammarSummary = AdaptiveDailyGrammarSummary()
)

class AdaptiveGrammarViewModel(
    private val service: AdaptiveGrammarService,
    private val localStore: LocalAdaptiveGrammarStore,
    initialLevelCode: String = "A2"
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdaptiveGrammarUiState())
    val uiState: StateFlow<AdaptiveGrammarUiState> = _uiState.asStateFlow()

    private var generationJob: Job? = null

    init {
        val loaded = localStore.loadProfile()
        val initialized = AdaptiveGrammarEngine.ensureAllFormulasInitialized(
            profile = if (loaded.formulaMastery.isEmpty() && !loaded.placementCompleted) {
                loaded.copy(currentLevelCode = AdaptiveGrammarEngine.normalizeLevelCode(initialLevelCode))
            } else {
                loaded
            },
            allFormulas = GrammarFormulaBank.formulas
        )
        val today = AdaptiveGrammarEngine.currentEpochDay()
        val initialActiveSession = resolveInitialActiveSession(initialized, today)
        val initialIdx = firstUnansweredActiveIndex(initialActiveSession)
        _uiState.value = AdaptiveGrammarUiState(
            profile = initialized,
            activeSession = initialActiveSession,
            currentQuestionIndex = initialIdx,
            dailySummary = AdaptiveGrammarEngine.buildDailySummary(initialized, today)
        )
        if (initialized != loaded) {
            localStore.saveProfile(initialized)
        }
    }

    /**
     * Syncs external app progress (studied formulas, stored WeaknessItems, Write/Translate mistakes)
     * into the 128-formula mastery scores idempotently.
     */
    fun syncExternalSignals(
        studiedFormulaIds: Set<String>,
        weaknesses: List<WeaknessItem>,
        writingMistakeCounts: Map<String, Int>
    ) {
        val today = AdaptiveGrammarEngine.currentEpochDay()
        val current = _uiState.value.profile
        val synced = AdaptiveGrammarEngine.syncExternalSignals(
            profile = current,
            studiedFormulaIds = studiedFormulaIds,
            weaknesses = weaknesses,
            writingMistakeCounts = writingMistakeCounts,
            todayEpochDay = today
        )
        if (synced != current) {
            persistAndEmit(
                profile = synced,
                activeSession = _uiState.value.activeSession,
                todayEpochDay = today
            )
        }
    }

    /**
     * Called on first app open of the day: if placement is already complete and today's
     * 10-question daily set does not exist yet, generates & saves it automatically once.
     * Reopening the app on the same day restores the saved daily set without calling AI.
     */
    fun ensureDailySetIfReady() {
        val state = _uiState.value
        val today = AdaptiveGrammarEngine.currentEpochDay()
        if (!state.profile.placementCompleted) return
        if (state.isGenerating) return
        val existingDaily = state.profile.dailySession
        if (existingDaily != null && existingDaily.dateEpochDay == today && existingDaily.questions.isNotEmpty()) {
            if (state.activeSession == null) {
                _uiState.update {
                    it.copy(
                        activeSession = existingDaily,
                        currentQuestionIndex = firstUnansweredActiveIndex(existingDaily),
                        dailySummary = AdaptiveGrammarEngine.buildDailySummary(state.profile, today)
                    )
                }
            }
            return
        }
        generateSession(AdaptiveSessionMode.DAILY)
    }

    fun startPlacementTest() {
        if (_uiState.value.isGenerating) return
        generateSession(AdaptiveSessionMode.PLACEMENT)
    }

    fun skipPlacementAndUseLevel(levelCode: String) {
        val today = AdaptiveGrammarEngine.currentEpochDay()
        val normalizedLevel = AdaptiveGrammarEngine.normalizeLevelCode(levelCode)
        val updated = AdaptiveGrammarEngine.ensureAllFormulasInitialized(
            _uiState.value.profile.copy(
                placementCompleted = true,
                currentLevelCode = normalizedLevel,
                placementSession = null
            )
        )
        persistAndEmit(updated, activeSession = null, todayEpochDay = today)
        generateSession(AdaptiveSessionMode.DAILY)
    }

    fun openOrGenerateDailySet() {
        val state = _uiState.value
        val today = AdaptiveGrammarEngine.currentEpochDay()
        val existing = state.profile.dailySession
        if (existing != null && existing.dateEpochDay == today && existing.questions.isNotEmpty()) {
            _uiState.update {
                it.copy(
                    activeSession = existing,
                    currentQuestionIndex = firstUnansweredActiveIndex(existing),
                    errorVi = null
                )
            }
            return
        }
        if (!state.isGenerating) {
            generateSession(AdaptiveSessionMode.DAILY)
        }
    }

    fun generateExtraSet() {
        if (_uiState.value.isGenerating) return
        generateSession(AdaptiveSessionMode.EXTRA)
    }

    fun cancelGeneration() {
        generationJob?.cancel()
        generationJob = null
        _uiState.update {
            it.copy(
                isGenerating = false,
                loadingStageVi = ""
            )
        }
    }

    fun retryLastGeneration() {
        val state = _uiState.value
        if (state.isGenerating) return
        val mode = when {
            !state.profile.placementCompleted -> AdaptiveSessionMode.PLACEMENT
            state.profile.dailySession?.dateEpochDay != AdaptiveGrammarEngine.currentEpochDay() -> AdaptiveSessionMode.DAILY
            else -> AdaptiveSessionMode.EXTRA
        }
        generateSession(mode)
    }

    fun selectQuestionIndex(index: Int) {
        val active = _uiState.value.activeSession?.activeQuestions ?: return
        if (index in active.indices) {
            _uiState.update { it.copy(currentQuestionIndex = index) }
        }
    }

    fun updateFillDraft(questionId: String, text: String) {
        _uiState.update {
            it.copy(fillDrafts = it.fillDrafts + (questionId to text))
        }
    }

    fun appendCharToFillDraft(questionId: String, ch: String) {
        val current = _uiState.value.fillDrafts[questionId].orEmpty()
        updateFillDraft(questionId, current + ch)
    }

    /**
     * Submits an answer for the active question, immediately updating 0..100 formula mastery,
     * 1/3/7-day SRS mistake scheduling, XP/streak, and auto-difficulty rules upon set completion.
     */
    fun submitAnswer(
        questionId: String,
        rawAnswer: String,
        onAwardXp: (Int) -> Unit,
        onRecordWrongToWeakness: ((AdaptiveGrammarQuestion, String) -> Unit)? = null
    ) {
        val state = _uiState.value
        val session = state.activeSession ?: return
        if (questionId in session.answers || questionId in session.reportedQuestionIds) return
        val question = session.questions.firstOrNull { it.id == questionId } ?: return
        val trimmed = rawAnswer.trim()
        if (trimmed.isEmpty()) return

        val today = AdaptiveGrammarEngine.currentEpochDay()
        val isCorrect = AdaptiveGrammarEngine.isAnswerCorrect(question, trimmed)
        val record = AdaptiveAnswerRecord(
            questionId = questionId,
            userAnswer = trimmed,
            isCorrect = isCorrect
        )

        var updatedProfile = AdaptiveGrammarEngine.recordAnswer(
            profile = state.profile,
            question = question,
            isCorrect = isCorrect,
            todayEpochDay = today
        )
        var updatedSession = session.copy(
            answers = session.answers + (questionId to record)
        )

        // Award immediate per-question XP (+5 XP) to update XP & daily streak right away
        onAwardXp(5)

        if (!isCorrect) {
            onRecordWrongToWeakness?.invoke(question, trimmed)
        }

        // Check if this completed the set
        val finalized = finalizeSessionIfAllAnswered(updatedProfile, updatedSession, onAwardXp)
        updatedProfile = finalized.first
        updatedSession = finalized.second

        updatedProfile = attachSessionToProfile(updatedProfile, updatedSession)
        persistAndEmit(
            profile = updatedProfile,
            activeSession = updatedSession,
            todayEpochDay = today
        )
    }

    /**
     * Flags an AI-generated question as faulty ("Câu này bị lỗi"), removes it from scoring,
     * rolls back any mastery penalty, and advances cleanly.
     */
    fun reportFaultyQuestion(
        questionId: String,
        onAwardXp: (Int) -> Unit
    ) {
        val state = _uiState.value
        val session = state.activeSession ?: return
        val today = AdaptiveGrammarEngine.currentEpochDay()

        val (afterReportProfile, afterReportSession) = AdaptiveGrammarEngine.reportFaultyQuestion(
            profile = state.profile,
            session = session,
            questionId = questionId
        )

        val (finalProfile, finalSession) = finalizeSessionIfAllAnswered(
            profile = afterReportProfile,
            session = afterReportSession,
            onAwardXp = onAwardXp
        )

        val attached = attachSessionToProfile(finalProfile, finalSession)
        val newActiveCount = finalSession.activeQuestions.size
        val nextIndex = if (newActiveCount == 0) {
            0
        } else {
            state.currentQuestionIndex.coerceIn(0, newActiveCount - 1)
        }

        localStore.saveProfile(attached)
        _uiState.update {
            it.copy(
                profile = attached,
                activeSession = finalSession,
                currentQuestionIndex = nextIndex,
                dailySummary = AdaptiveGrammarEngine.buildDailySummary(attached, today)
            )
        }
    }

    /**
     * Records outcomes from the existing 8-question Timed Drill into the 128-formula mastery map
     * so both merged practice modes share one unified mastery model.
     */
    fun syncFromTimedDrillWrongAnswer(
        category: PracticeCategory,
        promptFi: String,
        explanationVi: String,
        correctAnswer: String,
        userWrongAnswer: String
    ) {
        val syntheticWeakness = WeaknessItem(
            id = "td_${promptFi.hashCode()}_${correctAnswer.hashCode()}",
            category = category,
            promptFi = promptFi,
            correctAnswer = correctAnswer,
            userWrongAnswer = userWrongAnswer,
            explanationVi = explanationVi,
            wrongCount = 1
        )
        syncExternalSignals(
            studiedFormulaIds = emptySet(),
            weaknesses = listOf(syntheticWeakness),
            writingMistakeCounts = emptyMap()
        )
    }

    private fun generateSession(mode: AdaptiveSessionMode) {
        generationJob?.cancel()
        generationJob = viewModelScope.launch {
            val today = AdaptiveGrammarEngine.currentEpochDay()
            val profile = AdaptiveGrammarEngine.ensureAllFormulasInitialized(_uiState.value.profile)
            val targetLevel = AdaptiveGrammarEngine.normalizeLevelCode(profile.currentLevelCode)

            val slots = when (mode) {
                AdaptiveSessionMode.PLACEMENT -> AdaptiveGrammarEngine.planPlacementSlots()
                AdaptiveSessionMode.DAILY -> AdaptiveGrammarEngine.planDailySetSlots(
                    profile = profile,
                    todayEpochDay = today
                )
                AdaptiveSessionMode.EXTRA -> {
                    val dailyIds = profile.dailySession
                        ?.takeIf { it.dateEpochDay == today }
                        ?.questions
                        ?.map { it.formulaId }
                        ?.toSet()
                        .orEmpty()
                    AdaptiveGrammarEngine.planDailySetSlots(
                        profile = profile,
                        todayEpochDay = today,
                        excludeFormulaIds = dailyIds
                    )
                }
            }

            _uiState.update {
                it.copy(
                    isGenerating = true,
                    loadingStageVi = "✨ Bước 1/2: Đang soạn ${slots.size} câu ngữ pháp chuẩn kirjakieli...",
                    errorVi = null
                )
            }

            try {
                val session = withContext(Dispatchers.IO) {
                    service.generateVerifiedSession(
                        mode = mode,
                        targetLevelCode = targetLevel,
                        slots = slots,
                        avoidSignatures = profile.reportedSignatures,
                        todayEpochDay = today,
                        onProgressStage = { stage ->
                            _uiState.update { it.copy(loadingStageVi = stage) }
                        }
                    )
                }
                val updatedProfile = attachSessionToProfile(profile, session)
                localStore.saveProfile(updatedProfile)
                _uiState.update {
                    it.copy(
                        profile = updatedProfile,
                        activeSession = session,
                        currentQuestionIndex = 0,
                        fillDrafts = emptyMap(),
                        isGenerating = false,
                        loadingStageVi = "",
                        errorVi = null,
                        dailySummary = AdaptiveGrammarEngine.buildDailySummary(updatedProfile, today)
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                Log.e(TAG_AG_VM, "Failed to generate adaptive grammar session ($mode)", e)
                val friendly = FriendlyErrorMapper.toVietnameseMessage(e)
                _uiState.update {
                    it.copy(
                        isGenerating = false,
                        loadingStageVi = "",
                        errorVi = "$friendly Bạn có thể bấm Thử lại hoặc Đổi AI."
                    )
                }
            }
        }
    }

    private fun finalizeSessionIfAllAnswered(
        profile: AdaptiveGrammarProfile,
        session: AdaptiveGrammarSession,
        onAwardXp: (Int) -> Unit
    ): Pair<AdaptiveGrammarProfile, AdaptiveGrammarSession> {
        if (session.completed || !session.isAllActiveAnswered) {
            return profile to session
        }

        val adjustment = if (session.mode == AdaptiveSessionMode.PLACEMENT) {
            AdaptiveGrammarEngine.completePlacementTest(profile, session)
        } else {
            AdaptiveGrammarEngine.applySetCompletionDifficultyRule(profile, session.accuracyFraction)
        }

        if (!session.awardedCompletionXp) {
            val bonusXp = if (session.mode == AdaptiveSessionMode.PLACEMENT) 30 else 25
            onAwardXp(bonusXp)
        }

        val completedSession = session.copy(
            completed = true,
            awardedCompletionXp = true,
            difficultyShiftNoteVi = adjustment.noteVi
        )
        return adjustment.updatedProfile to completedSession
    }

    private fun attachSessionToProfile(
        profile: AdaptiveGrammarProfile,
        session: AdaptiveGrammarSession
    ): AdaptiveGrammarProfile = when (session.mode) {
        AdaptiveSessionMode.PLACEMENT -> profile.copy(placementSession = session)
        AdaptiveSessionMode.DAILY -> profile.copy(dailySession = session)
        AdaptiveSessionMode.EXTRA -> profile.copy(extraSession = session)
    }

    private fun persistAndEmit(
        profile: AdaptiveGrammarProfile,
        activeSession: AdaptiveGrammarSession?,
        todayEpochDay: Long
    ) {
        localStore.saveProfile(profile)
        _uiState.update {
            it.copy(
                profile = profile,
                activeSession = activeSession,
                dailySummary = AdaptiveGrammarEngine.buildDailySummary(profile, todayEpochDay)
            )
        }
    }

    private fun resolveInitialActiveSession(
        profile: AdaptiveGrammarProfile,
        todayEpochDay: Long
    ): AdaptiveGrammarSession? {
        if (!profile.placementCompleted) {
            return profile.placementSession?.takeIf { it.questions.isNotEmpty() }
        }
        val todayDaily = profile.dailySession?.takeIf {
            it.dateEpochDay == todayEpochDay && it.questions.isNotEmpty()
        }
        if (todayDaily != null) return todayDaily
        return profile.extraSession?.takeIf {
            it.dateEpochDay == todayEpochDay && it.questions.isNotEmpty()
        }
    }

    private fun firstUnansweredActiveIndex(session: AdaptiveGrammarSession?): Int {
        if (session == null) return 0
        val active = session.activeQuestions
        val idx = active.indexOfFirst { it.id !in session.answers }
        return if (idx >= 0) idx else 0
    }
}
