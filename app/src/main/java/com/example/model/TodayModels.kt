package com.example.model

import com.example.data.GrammarFormula
import java.time.LocalDate

enum class TodaySubTab(val label: String) {
    OVERVIEW("Hôm nay"),
    FORMULAS("128 Công thức")
}

data class DailyGoalOption(
    val xp: Int,
    val label: String,
    val subtitle: String
)

val DEFAULT_DAILY_GOAL_OPTIONS: List<DailyGoalOption> = listOf(
    DailyGoalOption(30, "30 XP", "Nhẹ nhàng · 5–10 phút"),
    DailyGoalOption(50, "50 XP", "Đều đặn · 15 phút"),
    DailyGoalOption(80, "80 XP", "Tăng tốc · 25 phút"),
    DailyGoalOption(120, "120 XP", "Ôn thi YKI · 40 phút")
)

data class DailyProgressState(
    val dailyGoalXp: Int = 50,
    val todayXp: Int = 0,
    val totalXp: Int = 0,
    val currentStreakDays: Int = 0,
    val longestStreakDays: Int = 0,
    val lastActiveEpochDay: Long = -1L,
    val activeDateEpochDay: Long = -1L,
    val studiedFormulaIds: Set<String> = emptySet()
) {
    val goalProgressFraction: Float
        get() = if (dailyGoalXp <= 0) 0f else (todayXp.toFloat() / dailyGoalXp.toFloat()).coerceIn(0f, 1f)

    val isDailyGoalReached: Boolean
        get() = dailyGoalXp > 0 && todayXp >= dailyGoalXp
}

enum class TodayPlanAction {
    OPEN_DAILY_GRAMMAR,
    OPEN_SRS_FLASHCARDS,
    OPEN_WEAKNESS_PRACTICE,
    OPEN_LISTEN_SPEAK,
    OPEN_WRITE_TRANSLATE,
    OPEN_GRAMMAR_BANK,
    OPEN_READ_ANALYZER
}

data class TodayPlanItem(
    val id: String,
    val titleVi: String,
    val subtitleVi: String,
    val badgeText: String,
    val xpReward: Int,
    val action: TodayPlanAction,
    val isCompleted: Boolean = false
)

data class CefrLevelProgress(
    val levelCode: String,
    val titleVi: String,
    val studiedFormulas: Int,
    val totalFormulas: Int,
    val fraction: Float
)

/**
 * Pure deterministic calculator for XP, daily goal, study streak, CEFR level progress,
 * and Today's Plan. Kept free of Android framework dependencies for unit testing.
 */
object DailyProgressCalculator {

    fun currentEpochDay(): Long = LocalDate.now().toEpochDay()

    fun normalizeForDay(
        state: DailyProgressState,
        todayEpochDay: Long
    ): DailyProgressState {
        val resetTodayXp = state.activeDateEpochDay != todayEpochDay
        val streakBroken = state.lastActiveEpochDay >= 0L &&
            (todayEpochDay - state.lastActiveEpochDay) > 1L

        return state.copy(
            todayXp = if (resetTodayXp) 0 else state.todayXp.coerceAtLeast(0),
            activeDateEpochDay = todayEpochDay,
            currentStreakDays = if (streakBroken) 0 else state.currentStreakDays.coerceAtLeast(0)
        )
    }

    fun awardXp(
        state: DailyProgressState,
        xpDelta: Int,
        todayEpochDay: Long
    ): DailyProgressState {
        val normalized = normalizeForDay(state, todayEpochDay)
        if (xpDelta <= 0) return normalized

        val newTodayXp = normalized.todayXp + xpDelta
        val newTotalXp = normalized.totalXp + xpDelta

        val (newStreak, newLastActive) = when {
            normalized.lastActiveEpochDay == todayEpochDay -> {
                // Already earned XP today: keep streak stable (idempotent), at least 1.
                maxOf(1, normalized.currentStreakDays) to todayEpochDay
            }
            normalized.lastActiveEpochDay == todayEpochDay - 1L -> {
                // Consecutive day!
                (normalized.currentStreakDays + 1) to todayEpochDay
            }
            else -> {
                // First active day or returning after a gap.
                1 to todayEpochDay
            }
        }

        val newLongest = maxOf(normalized.longestStreakDays, newStreak)

        return normalized.copy(
            todayXp = newTodayXp,
            totalXp = newTotalXp,
            currentStreakDays = newStreak,
            longestStreakDays = newLongest,
            lastActiveEpochDay = newLastActive,
            activeDateEpochDay = todayEpochDay
        )
    }

    fun toggleFormulaStudied(
        state: DailyProgressState,
        formulaId: String,
        todayEpochDay: Long
    ): DailyProgressState {
        val normalized = normalizeForDay(state, todayEpochDay)
        return if (formulaId in normalized.studiedFormulaIds) {
            normalized.copy(studiedFormulaIds = normalized.studiedFormulaIds - formulaId)
        } else {
            awardXp(
                state = normalized.copy(studiedFormulaIds = normalized.studiedFormulaIds + formulaId),
                xpDelta = 5,
                todayEpochDay = todayEpochDay
            )
        }
    }

    fun buildCefrProgress(
        allFormulas: List<GrammarFormula>,
        studiedFormulaIds: Set<String>
    ): List<CefrLevelProgress> {
        val levels = listOf(
            "A1" to "Nền tảng giao tiếp",
            "A2" to "Đời sống hằng ngày",
            "B1" to "Trung cấp · Chuẩn YKI",
            "B2" to "Tự tin & chuyên sâu"
        )
        return levels.map { (code, title) ->
            val inLevel = allFormulas.filter { it.level.equals(code, ignoreCase = true) }
            val studied = inLevel.count { it.id in studiedFormulaIds }
            val total = inLevel.size
            val frac = if (total == 0) 0f else (studied.toFloat() / total.toFloat()).coerceIn(0f, 1f)
            CefrLevelProgress(
                levelCode = code,
                titleVi = title,
                studiedFormulas = studied,
                totalFormulas = total,
                fraction = frac
            )
        }
    }

    fun buildTodayPlan(
        srsSummary: DailySrsSummary,
        weaknesses: List<WeaknessItem>,
        studiedFormulaCount: Int,
        totalFormulaCount: Int,
        todayXp: Int,
        dailyGoalXp: Int,
        dailyGrammarSummary: AdaptiveDailyGrammarSummary? = null
    ): List<TodayPlanItem> {
        val items = mutableListOf<TodayPlanItem>()

        // 0. Adaptive AI Daily Grammar ("Bài ngữ pháp hôm nay")
        val grammar = dailyGrammarSummary ?: AdaptiveDailyGrammarSummary()
        items += if (!grammar.placementCompleted) {
            TodayPlanItem(
                id = "plan_daily_grammar",
                titleVi = "Bài ngữ pháp hôm nay",
                subtitleVi = "Làm test xếp trình độ 12 câu (A1→B2) để mở bộ 10 câu mỗi ngày",
                badgeText = "Ngữ pháp AI",
                xpReward = 30,
                action = TodayPlanAction.OPEN_DAILY_GRAMMAR,
                isCompleted = false
            )
        } else if (grammar.isCompleted) {
            TodayPlanItem(
                id = "plan_daily_grammar",
                titleVi = "Bài ngữ pháp hôm nay (${grammar.answeredCount}/${grammar.totalCount})",
                subtitleVi = "Đã hoàn thành bộ hôm nay · Trình độ ${grammar.currentLevelCode} · Bấm để làm thêm",
                badgeText = "Xong",
                xpReward = 25,
                action = TodayPlanAction.OPEN_DAILY_GRAMMAR,
                isCompleted = true
            )
        } else {
            val dueHint = if (grammar.dueReviewCount > 0) {
                " · ${grammar.dueReviewCount} công thức đến lịch ôn"
            } else {
                ""
            }
            TodayPlanItem(
                id = "plan_daily_grammar",
                titleVi = "Bài ngữ pháp hôm nay (${grammar.answeredCount}/${grammar.totalCount})",
                subtitleVi = "5 điền từ + 5 chọn đáp án chuẩn kirjakieli · Trình độ ${grammar.currentLevelCode}$dueHint",
                badgeText = "Hôm nay",
                xpReward = 25,
                action = TodayPlanAction.OPEN_DAILY_GRAMMAR,
                isCompleted = false
            )
        }

        // 1. SRS Flashcard review (highest priority when due > 0)
        val totalDue = srsSummary.queue.size
        if (totalDue > 0) {
            val breakdown = buildList {
                if (srsSummary.overdueCount > 0) add("${srsSummary.overdueCount} quá hạn")
                if (srsSummary.forgottenCount > 0) add("${srsSummary.forgottenCount} hay quên")
                if (srsSummary.newRemainingTodayCount > 0) add("${srsSummary.newRemainingTodayCount} từ mới")
            }.joinToString(" · ")
            items += TodayPlanItem(
                id = "plan_srs",
                titleVi = "Ôn $totalDue thẻ Flashcard hôm nay",
                subtitleVi = breakdown.ifBlank { "Ôn đúng lịch SRS để không quên từ" },
                badgeText = "Ưu tiên 1",
                xpReward = 20,
                action = TodayPlanAction.OPEN_SRS_FLASHCARDS,
                isCompleted = false
            )
        } else {
            val studiedToday = srsSummary.newStudiedTodayCount
            items += TodayPlanItem(
                id = "plan_srs_done",
                titleVi = if (studiedToday > 0) {
                    "Đã hoàn thành $studiedToday thẻ mới hôm nay"
                } else {
                    "Thêm từ mới vào kho Ôn & Anki"
                },
                subtitleVi = if (studiedToday > 0) {
                    "Lịch ôn SRS hôm nay đã sạch bóng!"
                } else {
                    "Đọc một đoạn tiếng Phần Lan hoặc thêm từ để bắt đầu lịch ôn tự động."
                },
                badgeText = if (studiedToday > 0) "Xong" else "Khởi động",
                xpReward = 15,
                action = if (studiedToday > 0) {
                    TodayPlanAction.OPEN_SRS_FLASHCARDS
                } else {
                    TodayPlanAction.OPEN_READ_ANALYZER
                },
                isCompleted = studiedToday > 0
            )
        }

        // 2. Weakness drill (from live weakness list!)
        if (weaknesses.isNotEmpty()) {
            val topWeak = weaknesses.maxByOrNull { it.wrongCount } ?: weaknesses.first()
            items += TodayPlanItem(
                id = "plan_weakness",
                titleVi = "Khắc phục ${weaknesses.size} điểm yếu ngữ pháp",
                subtitleVi = "Hay sai nhất: ${topWeak.category.labelVi} (${topWeak.wrongCount} lần)",
                badgeText = "Điểm yếu",
                xpReward = 20,
                action = TodayPlanAction.OPEN_WEAKNESS_PRACTICE,
                isCompleted = false
            )
        } else {
            items += TodayPlanItem(
                id = "plan_practice",
                titleVi = "Luyện 5 câu trắc nghiệm & đọc hiểu",
                subtitleVi = "Ôn nhanh Rektio, K-P-T, phân từ hoặc đọc hiểu có đếm giờ",
                badgeText = "Luyện tập",
                xpReward = 15,
                action = TodayPlanAction.OPEN_WEAKNESS_PRACTICE,
                isCompleted = false
            )
        }

        // 3. Grammar formula study
        items += TodayPlanItem(
            id = "plan_grammar",
            titleVi = "Nắm thêm 2 công thức ngữ pháp mới",
            subtitleVi = "Đã nắm $studiedFormulaCount / $totalFormulaCount công thức chuẩn tiếng Phần Lan",
            badgeText = "Ngữ pháp",
            xpReward = 10,
            action = TodayPlanAction.OPEN_GRAMMAR_BANK,
            isCompleted = studiedFormulaCount >= totalFormulaCount && totalFormulaCount > 0
        )

        // 4. Active skill (Listening/Speaking or Writing)
        items += TodayPlanItem(
            id = "plan_speak",
            titleVi = "Luyện nghe nói 1 tình huống đời sống",
            subtitleVi = "Nghe hội thoại mẫu, ghi âm phát âm và xem câu puhekieli tự nhiên",
            badgeText = "Nghe / Nói",
            xpReward = 15,
            action = TodayPlanAction.OPEN_LISTEN_SPEAK,
            isCompleted = false
        )

        if (todayXp < dailyGoalXp) {
            items += TodayPlanItem(
                id = "plan_write",
                titleVi = "Dịch 5 câu Việt → Phần Lan",
                subtitleVi = "AI chấm chi tiết lỗi biến cách, K-P-T, rektio và trật tự từ",
                badgeText = "Viết / Dịch",
                xpReward = 15,
                action = TodayPlanAction.OPEN_WRITE_TRANSLATE,
                isCompleted = false
            )
        }

        return items
    }
}
