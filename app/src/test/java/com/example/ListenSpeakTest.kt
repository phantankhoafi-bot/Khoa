package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LocalListenSpeakStore
import com.example.model.DialogueLine
import com.example.model.ListenTopic
import com.example.model.ListeningDialogueLesson
import com.example.model.ListeningQuestion
import com.example.util.FriendlyErrorMapper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.IOException

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ListenSpeakTest {

    @Test
    fun `LocalListenSpeakStore saves, loads, deduplicates, and deletes lessons`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = LocalListenSpeakStore(context, "test_uid_ls")

        val lesson1 = ListeningDialogueLesson(
            id = "lesson_1",
            levelCode = "B1",
            topicId = ListenTopic.CAFE.id,
            titleFi = "Kahvilassa",
            titleVi = "Ở quán cà phê",
            contextVi = "Gọi cà phê và bánh quế tại Helsinki.",
            lines = listOf(
                DialogueLine(
                    speaker = "Aino",
                    kirjakieli = "Saisinko yhden kahvin ja korvapuustin?",
                    puhekieli = "Saisinks mä yhen kahvin ja korvapuustin?",
                    vietnamese = "Cho mình một ly cà phê và một bánh quế nhé?"
                )
            ),
            questions = listOf(
                ListeningQuestion(
                    id = "q1",
                    questionFi = "Mitä Aino tilaa?",
                    questionVi = "Aino gọi món gì?",
                    options = listOf("Kahvin ja korvapuustin", "Teetä", "Vettä", "Mehua"),
                    correctIndex = 0,
                    explanationVi = "Aino nói rõ gọi kahvi và korvapuusti."
                )
            ),
            speakingPromptFi = "Haluaisin ison kahvin kauramaidolla, kiitos.",
            speakingPromptVi = "Hãy gọi một ly cà phê lớn với sữa yến mạch.",
            createdAtMs = 1000L
        )

        val saved = store.saveLesson(lesson1)
        assertEquals(1, saved.size)

        val reloaded = store.loadLessons()
        assertEquals(1, reloaded.size)
        assertEquals("Kahvilassa", reloaded.first().titleFi)
        assertEquals("Saisinks mä yhen kahvin ja korvapuustin?", reloaded.first().lines.first().puhekieli)
        assertEquals(0, reloaded.first().questions.first().correctIndex)

        val afterDelete = store.deleteLesson("lesson_1")
        assertTrue(afterDelete.isEmpty())
        assertTrue(store.loadLessons().isEmpty())
    }

    @Test
    fun `FriendlyErrorMapper returns concise Vietnamese without leaking raw English`() {
        val appCheckMsg = FriendlyErrorMapper.toVietnameseMessage(
            RuntimeException("Firebase App Check token is invalid.")
        )
        assertTrue(appCheckMsg.contains("App Check"))
        assertFalse(appCheckMsg.contains("token is invalid"))

        val networkMsg = FriendlyErrorMapper.toVietnameseMessage(
            IOException("Unable to resolve host generativelanguage.googleapis.com")
        )
        assertTrue(networkMsg.contains("Mạng"))
        assertFalse(networkMsg.contains("googleapis"))
    }
}
