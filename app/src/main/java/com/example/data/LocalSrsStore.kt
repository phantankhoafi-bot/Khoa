package com.example.data

import android.content.Context
import android.util.Log
import com.example.model.SrsRating
import com.example.model.SrsWordRecord
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.Calendar

private const val TAG_SRS_STORE = "LocalSrsStore"

data class LocalSrsSnapshot(
    val records: Map<String, SrsWordRecord> = emptyMap(),
    val todayDateKey: String = currentLocalDateKey(),
    val newStudiedTodayIds: Set<String> = emptySet(),
    val reviewedTodayCount: Int = 0
)

fun currentLocalDateKey(): String {
    val cal = Calendar.getInstance()
    return "%04d-%02d-%02d".format(
        cal.get(Calendar.YEAR),
        cal.get(Calendar.MONTH) + 1,
        cal.get(Calendar.DAY_OF_MONTH)
    )
}

fun currentLocalDayStartMs(): Long {
    val cal = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    return cal.timeInMillis
}

/**
 * Persists deterministic SRS flashcard history and daily new-word quota locally on device.
 */
class LocalSrsStore(
    private val context: Context,
    private val userId: String
) {
    private val storageFile: File
        get() = File(context.filesDir, "suomi_srs_${sanitizeId(userId)}.json")

    private fun sanitizeId(raw: String): String =
        raw.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }

    fun load(): LocalSrsSnapshot {
        val today = currentLocalDateKey()
        val file = storageFile
        if (!file.exists()) return LocalSrsSnapshot(todayDateKey = today)
        return try {
            val root = JSONObject(file.readText())
            val recordsObj = root.optJSONObject("records")
            val recordsMap = mutableMapOf<String, SrsWordRecord>()
            if (recordsObj != null) {
                val keys = recordsObj.keys()
                while (keys.hasNext()) {
                    val wordId = keys.next()
                    val obj = recordsObj.optJSONObject(wordId) ?: continue
                    recordsMap[wordId] = SrsWordRecord(
                        wordId = wordId,
                        nextDueAtMs = obj.optLong("nextDueAtMs", 0L),
                        intervalDays = obj.optInt("intervalDays", 0),
                        masteredStreak = obj.optInt("masteredStreak", 0),
                        lapseCount = obj.optInt("lapseCount", 0),
                        totalReviews = obj.optInt("totalReviews", 0),
                        lastRating = SrsRating.fromId(obj.optString("lastRating", "")),
                        lastReviewedAtMs = obj.optLong("lastReviewedAtMs", 0L)
                    )
                }
            }
            val savedDay = root.optString("todayDateKey", "")
            val newIds = if (savedDay == today) {
                val arr = root.optJSONArray("newStudiedTodayIds")
                buildSet {
                    if (arr != null) {
                        for (i in 0 until arr.length()) {
                            val id = arr.optString(i, "")
                            if (id.isNotBlank()) add(id)
                        }
                    }
                }
            } else emptySet()
            val reviewedToday = if (savedDay == today) root.optInt("reviewedTodayCount", 0) else 0

            LocalSrsSnapshot(
                records = recordsMap,
                todayDateKey = today,
                newStudiedTodayIds = newIds,
                reviewedTodayCount = reviewedToday
            )
        } catch (e: Exception) {
            Log.w(TAG_SRS_STORE, "Failed to load local SRS history", e)
            LocalSrsSnapshot(todayDateKey = today)
        }
    }

    fun save(snapshot: LocalSrsSnapshot) {
        try {
            val recordsObj = JSONObject()
            snapshot.records.forEach { (wordId, rec) ->
                recordsObj.put(
                    wordId,
                    JSONObject().apply {
                        put("nextDueAtMs", rec.nextDueAtMs)
                        put("intervalDays", rec.intervalDays)
                        put("masteredStreak", rec.masteredStreak)
                        put("lapseCount", rec.lapseCount)
                        put("totalReviews", rec.totalReviews)
                        put("lastRating", rec.lastRating?.id ?: "")
                        put("lastReviewedAtMs", rec.lastReviewedAtMs)
                    }
                )
            }
            val newArr = JSONArray().apply {
                snapshot.newStudiedTodayIds.forEach { put(it) }
            }
            val root = JSONObject().apply {
                put("todayDateKey", snapshot.todayDateKey)
                put("reviewedTodayCount", snapshot.reviewedTodayCount)
                put("newStudiedTodayIds", newArr)
                put("records", recordsObj)
            }
            storageFile.writeText(root.toString())
        } catch (e: Exception) {
            Log.e(TAG_SRS_STORE, "Failed to persist local SRS history", e)
        }
    }
}
