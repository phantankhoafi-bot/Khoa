package com.example.util

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

class AiDailyQuotaExceededException(
    val dailyLimit: Int
) : IllegalStateException(
    "Bạn đã dùng hết hạn mức $dailyLimit lượt AI hôm nay. Lượt sẽ tự động làm mới vào ngày mai."
)

data class AiQuotaStatus(
    val usedToday: Int = 0,
    val dailyLimit: Int = DEFAULT_DAILY_AI_LIMIT
) {
    val remainingToday: Int
        get() = (dailyLimit - usedToday).coerceAtLeast(0)

    val isExhausted: Boolean
        get() = remainingToday <= 0
}

const val DEFAULT_DAILY_AI_LIMIT: Int = 120

/**
 * Pure deterministic per-user daily AI quota tracker (unit-testable without Android Context).
 */
class AiQuotaTracker(
    val dailyLimit: Int = DEFAULT_DAILY_AI_LIMIT
) {
    private val usageByUserDay = HashMap<String, Int>()

    private fun key(userId: String, epochDay: Long): String = "${userId.ifBlank { "anon" }}_$epochDay"

    @Synchronized
    fun getStatus(userId: String, epochDay: Long): AiQuotaStatus {
        val used = usageByUserDay[key(userId, epochDay)] ?: 0
        return AiQuotaStatus(usedToday = used, dailyLimit = dailyLimit)
    }

    @Synchronized
    fun consumeOrThrow(userId: String, epochDay: Long, cost: Int = 1): AiQuotaStatus {
        val k = key(userId, epochDay)
        val current = usageByUserDay[k] ?: 0
        val safeCost = cost.coerceAtLeast(1)
        if (current + safeCost > dailyLimit) {
            throw AiDailyQuotaExceededException(dailyLimit)
        }
        val next = current + safeCost
        usageByUserDay[k] = next
        return AiQuotaStatus(usedToday = next, dailyLimit = dailyLimit)
    }

    @Synchronized
    fun seed(userId: String, epochDay: Long, usedCount: Int) {
        usageByUserDay[key(userId, epochDay)] = usedCount.coerceAtLeast(0)
    }

    @Synchronized
    fun clearUser(userId: String) {
        val prefix = "${userId.ifBlank { "anon" }}_"
        val keys = usageByUserDay.keys.filter { it.startsWith(prefix) }
        keys.forEach { usageByUserDay.remove(it) }
    }
}

/**
 * App-wide per-user daily AI quota guard backed by SharedPreferences.
 * Prevents runaway API usage per signed-in user while surfacing remaining quota in Settings.
 */
object AiUsageQuotaManager {
    private const val PREFS_NAME = "suomi_pro_ai_quota_v1"

    private val tracker = AiQuotaTracker(DEFAULT_DAILY_AI_LIMIT)
    @Volatile
    private var prefs: SharedPreferences? = null
    @Volatile
    private var activeUserId: String = "anonymous"

    private val _quotaStatus = MutableStateFlow(AiQuotaStatus())
    val quotaStatus: StateFlow<AiQuotaStatus> = _quotaStatus.asStateFlow()

    fun bindUser(context: Context, userId: String?) {
        val p = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs = p
        val uid = userId?.takeIf { it.isNotBlank() } ?: "anonymous"
        activeUserId = uid
        val today = LocalDate.now().toEpochDay()
        val stored = p.getInt(prefKey(uid, today), 0)
        tracker.seed(uid, today, stored)
        _quotaStatus.value = tracker.getStatus(uid, today)
    }

    fun consumeOrThrow(cost: Int = 1): AiQuotaStatus {
        val uid = activeUserId
        val today = LocalDate.now().toEpochDay()
        val updated = tracker.consumeOrThrow(uid, today, cost)
        prefs?.edit()?.putInt(prefKey(uid, today), updated.usedToday)?.apply()
        _quotaStatus.value = updated
        return updated
    }

    fun currentStatus(): AiQuotaStatus {
        val today = LocalDate.now().toEpochDay()
        val status = tracker.getStatus(activeUserId, today)
        _quotaStatus.value = status
        return status
    }

    fun clearUser(context: Context, userId: String) {
        val p = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val prefix = "quota_${sanitize(userId)}_"
        val editor = p.edit()
        p.all.keys.filter { it.startsWith(prefix) }.forEach { editor.remove(it) }
        editor.apply()
        tracker.clearUser(userId)
        if (activeUserId == userId) {
            _quotaStatus.value = AiQuotaStatus()
        }
    }

    private fun prefKey(userId: String, epochDay: Long): String =
        "quota_${sanitize(userId)}_$epochDay"

    private fun sanitize(userId: String): String =
        userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "anonymous" }
}
