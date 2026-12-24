package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LocalPracticeStore
import com.example.model.PracticeAnswerEvaluator
import com.example.model.PracticeCategory
import com.example.model.ReadingPassageLesson
import com.example.model.ReadingQuestion
import com.example.model.ReadingVocabItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PracticeTest {

    @Test
    fun `PracticeAnswerEvaluator respects Finnish diacritics while ignoring case and punctuation`() {
        assertTrue(PracticeAnswerEvaluator.isAnswerCorrect("  Kahvista. ", "kahvista"))
        assertTrue(PracticeAnswerEvaluator.isAnswerCorrect("Puhutaan!", "puhutaan"))
        assertTrue(
            PracticeAnswerEvaluator.isAnswerCorrect(
                userRaw = "tykkään",
                correctAnswer = "pidän",
                acceptedAnswers = listOf("tykkään")
            )
        )
        // Finnish umlaut distinction MUST remain strict (a != ä, o != ö)
        assertFalse(PracticeAnswerEvaluator.isAnswerCorrect("tykkaan", "tykkään"))
        assertFalse(PracticeAnswerEvaluator.isAnswerCorrect("syotava", "syötävä"))
    }

    @Test
    fun `LocalPracticeStore auto-records, deduplicates, increments, and masters weaknesses`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = LocalPracticeStore(context, "test_uid_pr")

        val snap1 = store.recordWeakness(
            category = PracticeCategory.REKTIO,
            promptFi = "Minä tykkään ____.",
            userWrongAnswer = "kahvi",
            correctAnswer = "kahvista",
            explanationVi = "tykätä + elatiivi (-sta/-stä)."
        )
        assertEquals(1, snap1.weaknesses.size)
        assertEquals(1, snap1.weaknesses.first().wrongCount)

        // Making the same mistake again deduplicates and increments wrongCount to 2
        val snap2 = store.recordWeakness(
            category = PracticeCategory.REKTIO,
            promptFi = "Minä tykkään ____.",
            userWrongAnswer = "kahvia",
            correctAnswer = "kahvista",
            explanationVi = "tykätä + elatiivi (-sta/-stä)."
        )
        assertEquals(1, snap2.weaknesses.size)
        assertEquals(2, snap2.weaknesses.first().wrongCount)
        assertEquals("kahvia", snap2.weaknesses.first().userWrongAnswer)

        val id = snap2.weaknesses.first().id
        val snap3 = store.markWeaknessMastered(id)
        assertTrue(snap3.weaknesses.isEmpty())
    }

    @Test
    fun `LocalPracticeStore persists reading comprehension passages and drill outcomes`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = LocalPracticeStore(context, "test_uid_pr_read")

        val lesson = ReadingPassageLesson(
            id = "rd_test_1",
            levelCode = "B1",
            topicId = "everyday",
            titleFi = "Kirjasto Suomessa",
            titleVi = "Thư viện ở Phần Lan",
            passageFi = "Suomessa kirjasto on ilmainen kaikille.",
            summaryVi = "Thư viện ở Phần Lan miễn phí cho mọi người.",
            keyVocab = listOf(ReadingVocabItem("ilmainen", "miễn phí", "tính từ")),
            questions = listOf(
                ReadingQuestion(
                    id = "rq1",
                    questionFi = "Paljonko kirjasto maksaa?",
                    questionVi = "Thư viện tốn bao nhiêu tiền?",
                    options = listOf("Se on ilmainen", "10 euroa", "50 euroa", "5 euroa"),
                    correctIndex = 0,
                    evidenceQuoteFi = "Suomessa kirjasto on ilmainen kaikille.",
                    explanationVi = "Đoạn văn nói rõ thư viện miễn phí."
                )
            )
        )

        store.saveReadingLesson(lesson)
        store.recordDrillOutcome(correctCount = 7, totalCount = 8)

        val reloaded = store.loadSnapshot()
        assertEquals(1, reloaded.readingLessons.size)
        assertEquals("Kirjasto Suomessa", reloaded.readingLessons.first().titleFi)
        assertEquals(1, reloaded.totalCompletedDrills)
        assertEquals(7, reloaded.totalCorrectAnswers)
        assertEquals(8, reloaded.totalAnsweredQuestions)
    }
}
