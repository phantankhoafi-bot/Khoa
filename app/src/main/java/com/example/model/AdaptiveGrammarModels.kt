package com.example.model

import com.example.data.GrammarFormula

enum class AdaptiveSessionMode(val labelVi: String) {
    PLACEMENT("Kiểm tra đầu vào (12 câu)"),
    DAILY("Bài ngữ pháp hôm nay (10 câu)"),
    EXTRA("Luyện thêm (10 câu)")
}

enum class AdaptiveQuestionBucket(val code: String, val badgeVi: String) {
    PLACEMENT("PLACEMENT", "Xếp trình độ"),
    DUE_REVIEW("DUE_REVIEW", "Ôn câu sai"),
    WEAKNESS("WEAKNESS", "Điểm yếu"),
    CURRENT_LEVEL("CURRENT_LEVEL", "Đúng trình độ"),
    NEW_FORMULA("NEW_FORMULA", "Công thức mới");

    companion object {
        fun fromCode(raw: String): AdaptiveQuestionBucket =
            entries.firstOrNull { it.code.equals(raw.trim(), ignoreCase = true) } ?: CURRENT_LEVEL
    }
}

/**
 * Mastery record (0..100) + 1/3/7-day spaced repetition state for a single formula
 * out of the 128-formula GrammarFormulaBank.
 */
data class FormulaMasteryRecord(
    val formulaId: String,
    val score: Int = 35,
    val attempts: Int = 0,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    /**
     * Spaced repetition stage for wrong answers:
     * 0 = not in mistake review queue
     * 1 = review after 1 day
     * 2 = review after 3 days
     * 3 = review after 7 days
     */
    val reviewStage: Int = 0,
    val nextReviewEpochDay: Long = -1L,
    val lastPracticedAtMs: Long = 0L
) {
    fun isDueForReview(todayEpochDay: Long): Boolean =
        reviewStage > 0 && nextReviewEpochDay in 0L..todayEpochDay
}

data class AdaptiveGrammarQuestion(
    val id: String,
    val formulaId: String,
    val formulaTitleVi: String,
    val levelCode: String,
    val kind: QuestionKind,
    val promptFi: String,
    val promptViHint: String,
    val baseCue: String = "",
    val options: List<String> = emptyList(),
    val correctAnswer: String,
    val acceptedAnswers: List<String> = emptyList(),
    val explanationVi: String,
    val bucket: AdaptiveQuestionBucket = AdaptiveQuestionBucket.CURRENT_LEVEL,
    val verifiedByAi: Boolean = true
)

data class AdaptiveAnswerRecord(
    val questionId: String,
    val userAnswer: String,
    val isCorrect: Boolean,
    val answeredAtMs: Long = System.currentTimeMillis()
)

data class AdaptiveGrammarSession(
    val id: String,
    val mode: AdaptiveSessionMode,
    val dateEpochDay: Long,
    val targetLevelCode: String,
    val questions: List<AdaptiveGrammarQuestion>,
    val answers: Map<String, AdaptiveAnswerRecord> = emptyMap(),
    val reportedQuestionIds: Set<String> = emptySet(),
    val completed: Boolean = false,
    val awardedCompletionXp: Boolean = false,
    val difficultyShiftNoteVi: String? = null,
    val createdAtMs: Long = System.currentTimeMillis()
) {
    val activeQuestions: List<AdaptiveGrammarQuestion>
        get() = questions.filterNot { it.id in reportedQuestionIds }

    val answeredActiveCount: Int
        get() = activeQuestions.count { it.id in answers }

    val correctActiveCount: Int
        get() = activeQuestions.count { answers[it.id]?.isCorrect == true }

    val accuracyFraction: Float
        get() {
            val total = activeQuestions.size
            return if (total == 0) 0f else (correctActiveCount.toFloat() / total.toFloat()).coerceIn(0f, 1f)
        }

    val isAllActiveAnswered: Boolean
        get() = activeQuestions.isNotEmpty() && answeredActiveCount >= activeQuestions.size
}

data class AdaptiveGrammarProfile(
    val placementCompleted: Boolean = false,
    val currentLevelCode: String = "A2",
    val consecutiveHighScores: Int = 0,
    val totalSetsCompleted: Int = 0,
    val formulaMastery: Map<String, FormulaMasteryRecord> = emptyMap(),
    val dailySession: AdaptiveGrammarSession? = null,
    val extraSession: AdaptiveGrammarSession? = null,
    val placementSession: AdaptiveGrammarSession? = null,
    val reportedSignatures: Set<String> = emptySet(),
    val appliedWeaknessIds: Set<String> = emptySet(),
    val appliedWritingMistakeCounts: Map<String, Int> = emptyMap()
)

/**
 * Lightweight summary for TodayScreen ("Kế hoạch hôm nay").
 */
data class AdaptiveDailyGrammarSummary(
    val placementCompleted: Boolean = false,
    val currentLevelCode: String = "A2",
    val answeredCount: Int = 0,
    val totalCount: Int = 10,
    val isCompleted: Boolean = false,
    val dueReviewCount: Int = 0
)

/**
 * Blueprint for a single question slot passed from AdaptiveGrammarEngine to AdaptiveGrammarService.
 */
data class PlannedGrammarSlot(
    val slotIndex: Int,
    val formula: GrammarFormula,
    val kind: QuestionKind,
    val bucket: AdaptiveQuestionBucket,
    val levelCode: String
)

data class AdaptiveLevelAdjustment(
    val updatedProfile: AdaptiveGrammarProfile,
    val noteVi: String?
)
