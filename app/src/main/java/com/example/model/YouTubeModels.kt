package com.example.model

import kotlin.math.roundToInt

const val YOUTUBE_CHUNK_SECONDS = 300 // 5 minutes per chunk

data class YouTubeSubtitleSegment(
    val id: String,
    val startSec: Double,
    val endSec: Double,
    val finnish: String,
    val vietnamese: String
)

data class YouTubeTranscriptCache(
    val videoId: String,
    val videoUrl: String,
    val title: String,
    val durationSec: Int = 0,
    val segments: List<YouTubeSubtitleSegment> = emptyList(),
    val loadedChunkIndices: Set<Int> = emptySet(),
    val updatedAtMs: Long = System.currentTimeMillis()
) {
    fun totalChunks(): Int {
        val dur = durationSec.coerceAtLeast(
            segments.maxOfOrNull { it.endSec.toInt() } ?: YOUTUBE_CHUNK_SECONDS
        )
        return ((dur + YOUTUBE_CHUNK_SECONDS - 1) / YOUTUBE_CHUNK_SECONDS).coerceAtLeast(1)
    }

    fun nextUnloadedChunkIndex(): Int? {
        val total = totalChunks()
        for (i in 0 until total) {
            if (i !in loadedChunkIndices) return i
        }
        return null
    }
}

data class WordQuickLookup(
    val wordInContext: String,
    val baseForm: String,
    val wordType: String,
    val grammarForm: String,
    val vietnameseMeaning: String,
    val noteVi: String,
    val sentenceFi: String,
    val sentenceVi: String
)

object YouTubeUrlParser {
    private val ID_REGEX = Regex("^[a-zA-Z0-9_-]{11}$")
    private val WATCH_PARAM_REGEX = Regex("[?&]v=([a-zA-Z0-9_-]{11})")
    private val PATH_PATTERNS = listOf(
        Regex("youtu\\.be/([a-zA-Z0-9_-]{11})"),
        Regex("youtube\\.com/shorts/([a-zA-Z0-9_-]{11})"),
        Regex("youtube\\.com/live/([a-zA-Z0-9_-]{11})"),
        Regex("youtube\\.com/embed/([a-zA-Z0-9_-]{11})")
    )

    fun extractVideoId(rawInput: String): String? {
        val trimmed = rawInput.trim()
        if (trimmed.isEmpty()) return null
        if (ID_REGEX.matches(trimmed)) return trimmed
        WATCH_PARAM_REGEX.find(trimmed)?.groupValues?.getOrNull(1)?.let { return it }
        for (pattern in PATH_PATTERNS) {
            pattern.find(trimmed)?.groupValues?.getOrNull(1)?.let { return it }
        }
        return null
    }

    fun canonicalWatchUrl(videoId: String): String =
        "https://www.youtube.com/watch?v=$videoId"
}

fun formatTimestampSec(seconds: Double): String {
    val total = seconds.roundToInt().coerceAtLeast(0)
    val hrs = total / 3600
    val mins = (total % 3600) / 60
    val secs = total % 60
    return if (hrs > 0) "%d:%02d:%02d".format(hrs, mins, secs) else "%02d:%02d".format(mins, secs)
}
