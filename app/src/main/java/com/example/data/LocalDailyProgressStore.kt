package com.example.data

import android.content.Context
import com.example.model.DailyProgressState
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Persists daily goal, XP, streak, and studied grammar formula IDs locally per user UID.
 */
class LocalDailyProgressStore(context: Context) {

    private val appContext = context.applicationContext

    private fun progressFile(userId: String): File {
        val safeUid = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }
        return File(appContext.filesDir, "daily_progress_$safeUid.json")
    }

    fun load(userId: String): DailyProgressState {
        val file = progressFile(userId)
        if (!file.exists()) return DailyProgressState()
        return try {
            val obj = JSONObject(file.readText())
            val studiedArr = obj.optJSONArray("studiedFormulaIds") ?: JSONArray()
            val studied = buildSet {
                for (i in 0 until studiedArr.length()) {
                    val id = studiedArr.optString(i, "")
                    if (id.isNotBlank()) add(id)
                }
            }
            DailyProgressState(
                dailyGoalXp = obj.optInt("dailyGoalXp", 50).coerceIn(10, 500),
                todayXp = obj.optInt("todayXp", 0).coerceAtLeast(0),
                totalXp = obj.optInt("totalXp", 0).coerceAtLeast(0),
                currentStreakDays = obj.optInt("currentStreakDays", 0).coerceAtLeast(0),
                longestStreakDays = obj.optInt("longestStreakDays", 0).coerceAtLeast(0),
                lastActiveEpochDay = obj.optLong("lastActiveEpochDay", -1L),
                activeDateEpochDay = obj.optLong("activeDateEpochDay", -1L),
                studiedFormulaIds = studied
            )
        } catch (_: Exception) {
            DailyProgressState()
        }
    }

    fun save(userId: String, state: DailyProgressState) {
        try {
            val file = progressFile(userId)
            val obj = JSONObject().apply {
                put("dailyGoalXp", state.dailyGoalXp)
                put("todayXp", state.todayXp)
                put("totalXp", state.totalXp)
                put("currentStreakDays", state.currentStreakDays)
                put("longestStreakDays", state.longestStreakDays)
                put("lastActiveEpochDay", state.lastActiveEpochDay)
                put("activeDateEpochDay", state.activeDateEpochDay)
                put("studiedFormulaIds", JSONArray(state.studiedFormulaIds.toList()))
            }
            file.writeText(obj.toString())
        } catch (_: Exception) {
            // Best-effort local persistence
        }
    }

    fun clearUser(userId: String) {
        try {
            progressFile(userId).delete()
        } catch (_: Exception) {
            // Ignore cleanup failure
        }
    }
}
