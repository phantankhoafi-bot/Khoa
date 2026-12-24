package com.example.model

/**
 * 4-level Flashcard self-rating mapped to deterministic SRS intervals:
 * - FORGOT (Quên): repeat in current session + due tomorrow (+1 day)
 * - HARD (Hơi nhớ): due tomorrow (+1 day)
 * - GOOD (Nhớ sơ): due in 3 days (+3 days)
 * - MASTERED (Thuộc): 7 -> 14 -> 30 -> 60 days progressively
 */
enum class SrsRating(
    val id: String,
    val labelVi: String,
    val shortHintVi: String,
    val targetMasteryLevel: Long
) {
    FORGOT("forgot", "Quên", "Lặp lại + 1 ngày", 0L),
    HARD("hard", "Hơi nhớ", "Ngày mai", 2L),
    GOOD("good", "Nhớ sơ", "3 ngày", 3L),
    MASTERED("mastered", "Thuộc", "7–60 ngày", 5L);

    companion object {
        fun fromId(id: String?): SrsRating? = entries.firstOrNull { it.id == id }
    }
}

enum class DailyCardBucket(val labelVi: String) {
    OVERDUE("⏰ Quá hạn ôn"),
    FREQUENTLY_FORGOTTEN("⚠️ Hay quên"),
    NEW_TODAY("🆕 Từ mới hôm nay"),
    SESSION_RETRY("🔁 Ôn lại trong buổi"),
    EXTRA_PRACTICE("✨ Luyện thêm")
}

data class SrsWordRecord(
    val wordId: String,
    val nextDueAtMs: Long = 0L,
    val intervalDays: Int = 0,
    val masteredStreak: Int = 0,
    val lapseCount: Int = 0,
    val totalReviews: Int = 0,
    val lastRating: SrsRating? = null,
    val lastReviewedAtMs: Long = 0L
)

data class ScheduledFlashcard(
    val word: SavedWord,
    val bucket: DailyCardBucket,
    val record: SrsWordRecord?
)

data class DailySrsSummary(
    val overdueCount: Int = 0,
    val forgottenCount: Int = 0,
    val newRemainingTodayCount: Int = 0,
    val newStudiedTodayCount: Int = 0,
    val dailyNewLimit: Int = 10,
    val queue: List<ScheduledFlashcard> = emptyList()
)

data class FlashcardAiExample(
    val finnish: String,
    val vietnamese: String
)

data class FlashcardAiInsight(
    val wordId: String,
    val examples: List<FlashcardAiExample>,
    val weaknessTipVi: String
)

data class WeaknessOverview(
    val summaryVi: String,
    val focusPoints: List<String>
)

/**
 * Pure deterministic SRS scheduler — all interval math and daily priority ordering
 * are computed strictly in code (never delegated to an LLM).
 */
object SrsScheduler {
    const val DAILY_NEW_WORD_LIMIT = 10
    private const val DAY_MS = 86_400_000L

    fun nextMasteredIntervalDays(nextStreak: Int): Int = when {
        nextStreak <= 1 -> 7
        nextStreak == 2 -> 14
        nextStreak == 3 -> 30
        else -> 60
    }

    fun previewNextIntervalLabel(record: SrsWordRecord?, rating: SrsRating): String = when (rating) {
        SrsRating.FORGOT -> "Lặp + 1n"
        SrsRating.HARD -> "1 ngày"
        SrsRating.GOOD -> "3 ngày"
        SrsRating.MASTERED -> {
            val nextStreak = (record?.masteredStreak ?: 0) + 1
            "${nextMasteredIntervalDays(nextStreak)} ngày"
        }
    }

    fun applyRating(
        wordId: String,
        existing: SrsWordRecord?,
        rating: SrsRating,
        nowMs: Long = System.currentTimeMillis()
    ): SrsWordRecord {
        val base = existing ?: SrsWordRecord(wordId = wordId)
        val newReviews = base.totalReviews + 1
        return when (rating) {
            SrsRating.FORGOT -> base.copy(
                nextDueAtMs = nowMs + DAY_MS,
                intervalDays = 1,
                masteredStreak = 0,
                lapseCount = base.lapseCount + 1,
                totalReviews = newReviews,
                lastRating = rating,
                lastReviewedAtMs = nowMs
            )

            SrsRating.HARD -> base.copy(
                nextDueAtMs = nowMs + DAY_MS,
                intervalDays = 1,
                masteredStreak = 0,
                totalReviews = newReviews,
                lastRating = rating,
                lastReviewedAtMs = nowMs
            )

            SrsRating.GOOD -> base.copy(
                nextDueAtMs = nowMs + (3L * DAY_MS),
                intervalDays = 3,
                masteredStreak = 0,
                totalReviews = newReviews,
                lastRating = rating,
                lastReviewedAtMs = nowMs
            )

            SrsRating.MASTERED -> {
                val nextStreak = base.masteredStreak + 1
                val days = nextMasteredIntervalDays(nextStreak)
                base.copy(
                    nextDueAtMs = nowMs + (days.toLong() * DAY_MS),
                    intervalDays = days,
                    masteredStreak = nextStreak,
                    totalReviews = newReviews,
                    lastRating = rating,
                    lastReviewedAtMs = nowMs
                )
            }
        }
    }

    /**
     * Builds today's strict priority study queue:
     * 1. Overdue words (already reviewed, nextDueAtMs <= endOfToday)
     * 2. Frequently forgotten words (lapseCount >= 2 or lastRating == FORGOT, not yet reviewed today)
     * 3. Up to 10 new words per day (totalReviews == 0, minus how many new words were already studied today)
     */
    fun buildDailyQueue(
        words: List<SavedWord>,
        records: Map<String, SrsWordRecord>,
        newStudiedTodayIds: Set<String>,
        todayStartMs: Long,
        nowMs: Long = System.currentTimeMillis()
    ): DailySrsSummary {
        if (words.isEmpty()) return DailySrsSummary()

        val endOfTodayMs = todayStartMs + DAY_MS - 1L
        val pickedIds = mutableSetOf<String>()

        // 1. Overdue cards (due today or earlier)
        val overdue = words.mapNotNull { w ->
            val rec = records[w.id]
            if (rec != null && rec.totalReviews > 0 && rec.nextDueAtMs <= endOfTodayMs) {
                ScheduledFlashcard(w, DailyCardBucket.OVERDUE, rec)
            } else null
        }.sortedWith(
            compareBy<ScheduledFlashcard> { it.record?.nextDueAtMs ?: 0L }
                .thenByDescending { it.record?.lapseCount ?: 0 }
        )
        overdue.forEach { pickedIds += it.word.id }

        // 2. Frequently forgotten words (high lapseCount or last rated FORGOT, not already reviewed today)
        val forgotten = words.mapNotNull { w ->
            if (w.id in pickedIds) return@mapNotNull null
            val rec = records[w.id] ?: return@mapNotNull null
            val reviewedToday = rec.lastReviewedAtMs >= todayStartMs
            val isWeak = rec.lapseCount >= 2 || rec.lastRating == SrsRating.FORGOT
            if (isWeak && !reviewedToday) {
                ScheduledFlashcard(w, DailyCardBucket.FREQUENTLY_FORGOTTEN, rec)
            } else null
        }.sortedWith(
            compareByDescending<ScheduledFlashcard> { it.record?.lapseCount ?: 0 }
                .thenBy { it.record?.lastReviewedAtMs ?: 0L }
        )
        forgotten.forEach { pickedIds += it.word.id }

        // 3. New words (max 10 per day)
        val remainingNewQuota = (DAILY_NEW_WORD_LIMIT - newStudiedTodayIds.size).coerceAtLeast(0)
        val newCards = if (remainingNewQuota > 0) {
            words.filter { w ->
                val rec = records[w.id]
                w.id !in pickedIds && (rec == null || rec.totalReviews == 0)
            }.sortedByDescending { it.createdAt?.toDate()?.time ?: 0L }
                .take(remainingNewQuota)
                .map { ScheduledFlashcard(it, DailyCardBucket.NEW_TODAY, records[it.id]) }
        } else {
            emptyList()
        }

        return DailySrsSummary(
            overdueCount = overdue.size,
            forgottenCount = forgotten.size,
            newRemainingTodayCount = newCards.size,
            newStudiedTodayCount = newStudiedTodayIds.size.coerceAtMost(DAILY_NEW_WORD_LIMIT),
            dailyNewLimit = DAILY_NEW_WORD_LIMIT,
            queue = overdue + forgotten + newCards
        )
    }
}
