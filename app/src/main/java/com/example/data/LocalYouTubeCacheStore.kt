package com.example.data

import android.content.Context
import android.util.Log
import com.example.model.YouTubeSubtitleSegment
import com.example.model.YouTubeTranscriptCache
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

private const val TAG_YT_CACHE = "LocalYouTubeCacheStore"

/**
 * Persists translated YouTube video subtitles locally on device so revisiting a video
 * loads immediately with zero repeated Gemini API calls.
 */
class LocalYouTubeCacheStore(
    private val context: Context,
    private val userId: String
) {
    private fun sanitizeId(raw: String): String =
        raw.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }

    private val storageFile: File
        get() = File(context.filesDir, "suomi_yt_cache_${sanitizeId(userId)}.json")

    fun loadAll(): Map<String, YouTubeTranscriptCache> {
        val file = storageFile
        if (!file.exists()) return emptyMap()
        return try {
            val root = JSONArray(file.readText())
            val map = linkedMapOf<String, YouTubeTranscriptCache>()
            for (i in 0 until root.length()) {
                val obj = root.optJSONObject(i) ?: continue
                val videoId = obj.optString("videoId", "")
                if (videoId.isBlank()) continue
                val segArr = obj.optJSONArray("segments")
                val segments = buildList {
                    if (segArr != null) {
                        for (s in 0 until segArr.length()) {
                            val sObj = segArr.optJSONObject(s) ?: continue
                            add(
                                YouTubeSubtitleSegment(
                                    id = sObj.optString("id", "${videoId}_$s"),
                                    startSec = sObj.optDouble("startSec", 0.0),
                                    endSec = sObj.optDouble("endSec", 0.0),
                                    finnish = sObj.optString("finnish", ""),
                                    vietnamese = sObj.optString("vietnamese", "")
                                )
                            )
                        }
                    }
                }
                val chunkArr = obj.optJSONArray("loadedChunkIndices")
                val chunks = buildSet {
                    if (chunkArr != null) {
                        for (c in 0 until chunkArr.length()) {
                            add(chunkArr.optInt(c, 0))
                        }
                    }
                }
                map[videoId] = YouTubeTranscriptCache(
                    videoId = videoId,
                    videoUrl = obj.optString("videoUrl", ""),
                    title = obj.optString("title", "Video YouTube"),
                    durationSec = obj.optInt("durationSec", 0),
                    segments = segments,
                    loadedChunkIndices = chunks,
                    updatedAtMs = obj.optLong("updatedAtMs", System.currentTimeMillis())
                )
            }
            map
        } catch (e: Exception) {
            Log.w(TAG_YT_CACHE, "Failed to load YouTube transcript cache", e)
            emptyMap()
        }
    }

    fun saveAll(cache: Map<String, YouTubeTranscriptCache>) {
        try {
            val arr = JSONArray()
            cache.values
                .sortedByDescending { it.updatedAtMs }
                .take(40)
                .forEach { entry ->
                    val segArr = JSONArray()
                    entry.segments.forEach { seg ->
                        segArr.put(
                            JSONObject().apply {
                                put("id", seg.id)
                                put("startSec", seg.startSec)
                                put("endSec", seg.endSec)
                                put("finnish", seg.finnish)
                                put("vietnamese", seg.vietnamese)
                            }
                        )
                    }
                    val chunkArr = JSONArray().apply {
                        entry.loadedChunkIndices.sorted().forEach { put(it) }
                    }
                    arr.put(
                        JSONObject().apply {
                            put("videoId", entry.videoId)
                            put("videoUrl", entry.videoUrl)
                            put("title", entry.title)
                            put("durationSec", entry.durationSec)
                            put("segments", segArr)
                            put("loadedChunkIndices", chunkArr)
                            put("updatedAtMs", entry.updatedAtMs)
                        }
                    )
                }
            storageFile.writeText(arr.toString())
        } catch (e: Exception) {
            Log.e(TAG_YT_CACHE, "Failed to save YouTube transcript cache", e)
        }
    }
}
