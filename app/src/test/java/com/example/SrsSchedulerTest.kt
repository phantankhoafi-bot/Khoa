package com.example

import com.example.model.DailyCardBucket
import com.example.model.SavedWord
import com.example.model.SrsRating
import com.example.model.SrsScheduler
import com.example.model.SrsWordRecord
import org.junit.Assert.assertEquals
import org.junit.Test

class SrsSchedulerTest {

    private val dayMs = 86_400_000L

    @Test
    fun ratingIntervalsMatchExactSpecification() {
        val now = 1_700_000_000_000L

        val forgot = SrsScheduler.applyRating("w1", null, SrsRating.FORGOT, now)
        assertEquals(1, forgot.intervalDays)
        assertEquals(now + dayMs, forgot.nextDueAtMs)
        assertEquals(1, forgot.lapseCount)
        assertEquals(0, forgot.masteredStreak)

        val hard = SrsScheduler.applyRating("w1", forgot, SrsRating.HARD, now)
        assertEquals(1, hard.intervalDays)
        assertEquals(now + dayMs, hard.nextDueAtMs)
        assertEquals(0, hard.masteredStreak)

        val good = SrsScheduler.applyRating("w1", hard, SrsRating.GOOD, now)
        assertEquals(3, good.intervalDays)
        assertEquals(now + 3L * dayMs, good.nextDueAtMs)
        assertEquals(0, good.masteredStreak)

        // Progressive MASTERED expansion: 7 -> 14 -> 30 -> 60 -> 60
        val m1 = SrsScheduler.applyRating("w1", good, SrsRating.MASTERED, now)
        assertEquals(7, m1.intervalDays)
        val m2 = SrsScheduler.applyRating("w1", m1, SrsRating.MASTERED, now)
        assertEquals(14, m2.intervalDays)
        val m3 = SrsScheduler.applyRating("w1", m2, SrsRating.MASTERED, now)
        assertEquals(30, m3.intervalDays)
        val m4 = SrsScheduler.applyRating("w1", m3, SrsRating.MASTERED, now)
        assertEquals(60, m4.intervalDays)
        val m5 = SrsScheduler.applyRating("w1", m4, SrsRating.MASTERED, now)
        assertEquals(60, m5.intervalDays)
    }

    @Test
    fun dailyQueuePrioritizesOverdueThenForgottenThenMaxTenNewWords() {
        val todayStart = 1_700_000_000_000L
        val words = mutableListOf(
            SavedWord(id = "overdue_1", finnish = "talo", vietnamese = "nhà"),
            SavedWord(id = "weak_1", finnish = "ymmärrys", vietnamese = "sự hiểu biết")
        )
        // Add 15 brand-new words
        for (i in 1..15) {
            words += SavedWord(id = "new_$i", finnish = "sana_$i", vietnamese = "từ $i")
        }

        val records = mapOf(
            "overdue_1" to SrsWordRecord(
                wordId = "overdue_1",
                nextDueAtMs = todayStart - dayMs,
                intervalDays = 1,
                totalReviews = 2,
                lastReviewedAtMs = todayStart - 2 * dayMs
            ),
            "weak_1" to SrsWordRecord(
                wordId = "weak_1",
                nextDueAtMs = todayStart + 3 * dayMs,
                intervalDays = 3,
                lapseCount = 3,
                totalReviews = 4,
                lastRating = SrsRating.FORGOT,
                lastReviewedAtMs = todayStart - dayMs
            )
        )

        val summary = SrsScheduler.buildDailyQueue(
            words = words,
            records = records,
            newStudiedTodayIds = emptySet(),
            todayStartMs = todayStart,
            nowMs = todayStart + 10_000L
        )

        assertEquals(1, summary.overdueCount)
        assertEquals(1, summary.forgottenCount)
        assertEquals(10, summary.newRemainingTodayCount)
        assertEquals(12, summary.queue.size)
        assertEquals("overdue_1", summary.queue[0].word.id)
        assertEquals(DailyCardBucket.OVERDUE, summary.queue[0].bucket)
        assertEquals("weak_1", summary.queue[1].word.id)
        assertEquals(DailyCardBucket.FREQUENTLY_FORGOTTEN, summary.queue[1].bucket)
        assertEquals(DailyCardBucket.NEW_TODAY, summary.queue[2].bucket)
    }
}
