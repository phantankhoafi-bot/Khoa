package com.example

import com.example.model.YouTubeTranscriptCache
import com.example.model.YouTubeUrlParser
import com.example.model.formatTimestampSec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class YouTubeModelsTest {

    @Test
    fun parsesAllPublicYouTubeUrlFormats() {
        assertEquals("dQw4w9WgXcQ", YouTubeUrlParser.extractVideoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ&t=30s"))
        assertEquals("dQw4w9WgXcQ", YouTubeUrlParser.extractVideoId("https://youtu.be/dQw4w9WgXcQ?si=abc"))
        assertEquals("dQw4w9WgXcQ", YouTubeUrlParser.extractVideoId("https://youtube.com/shorts/dQw4w9WgXcQ"))
        assertEquals("dQw4w9WgXcQ", YouTubeUrlParser.extractVideoId("https://www.youtube.com/live/dQw4w9WgXcQ"))
        assertEquals("dQw4w9WgXcQ", YouTubeUrlParser.extractVideoId("dQw4w9WgXcQ"))
        assertNull(YouTubeUrlParser.extractVideoId("https://yle.fi/uutiset"))
    }

    @Test
    fun computesFiveMinuteChunksAccurately() {
        val shortVideo = YouTubeTranscriptCache(videoId = "a", videoUrl = "u", title = "t", durationSec = 240)
        assertEquals(1, shortVideo.totalChunks())
        assertEquals(0, shortVideo.nextUnloadedChunkIndex())

        val longVideo = YouTubeTranscriptCache(
            videoId = "b",
            videoUrl = "u",
            title = "t",
            durationSec = 760,
            loadedChunkIndices = setOf(0)
        )
        assertEquals(3, longVideo.totalChunks())
        assertEquals(1, longVideo.nextUnloadedChunkIndex())
    }

    @Test
    fun formatsTimestampsCleanly() {
        assertEquals("00:00", formatTimestampSec(0.0))
        assertEquals("05:00", formatTimestampSec(300.0))
        assertEquals("1:02:05", formatTimestampSec(3725.0))
    }
}
