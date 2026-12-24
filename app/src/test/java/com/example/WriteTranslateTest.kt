package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LocalWriteTranslateStore
import com.example.model.GrammarErrorType
import com.example.model.SavedWritingRecord
import com.example.model.SentenceTranslationGrade
import com.example.model.TranslationDrillItem
import com.example.model.TranslationDrillSet
import com.example.model.WritingErrorItem
import com.example.model.WritingSubmissionGrade
import com.example.ui.screens.buildHighlightedErrorText
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class WriteTranslateTest {

    @Test
    fun `GrammarErrorType maps all 6 Finnish error categories accurately`() {
        assertEquals(GrammarErrorType.CASE, GrammarErrorType.fromCode("CASE"))
        assertEquals(GrammarErrorType.KPT, GrammarErrorType.fromCode("K-P-T"))
        assertEquals(GrammarErrorType.REKTIO, GrammarErrorType.fromCode("rektio"))
        assertEquals(GrammarErrorType.WORD_ORDER, GrammarErrorType.fromCode("WORD_ORDER"))
        assertEquals(GrammarErrorType.VERB_TENSE, GrammarErrorType.fromCode("VERB_TENSE"))
        assertEquals(GrammarErrorType.VOCAB_SPELLING, GrammarErrorType.fromCode("VOCAB_SPELLING"))
    }

    @Test
    fun `buildHighlightedErrorText applies non-overlapping inline spans for wrong fragments`() {
        val text = "Minä tykkään kahvi ja menen pankkissa huomenna."
        val errors = listOf(
            WritingErrorItem(
                category = GrammarErrorType.REKTIO,
                wrongFragment = "kahvi",
                correction = "kahvista",
                explanationVi = "Động từ tykätä đi với -sta/-stä."
            ),
            WritingErrorItem(
                category = GrammarErrorType.KPT,
                wrongFragment = "pankkissa",
                correction = "pankkiin",
                explanationVi = "K-P-T + illatiivi: mennä pankkiin."
            )
        )
        val annotated = buildHighlightedErrorText(text, errors)
        assertEquals(text, annotated.text)
        assertEquals(2, annotated.spanStyles.size)
        val firstSpan = annotated.spanStyles[0]
        assertEquals("kahvi", text.substring(firstSpan.start, firstSpan.end))
        val secondSpan = annotated.spanStyles[1]
        assertEquals("pankkissa", text.substring(secondSpan.start, secondSpan.end))
    }

    @Test
    fun `LocalWriteTranslateStore persists drills, graded writings, and mistake counts`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = LocalWriteTranslateStore(context, "test_uid_wt")

        val drill = TranslationDrillSet(
            id = "drill_test_1",
            levelCode = "B1",
            topicId = "daily",
            titleVi = "Sinh hoạt hằng ngày",
            items = listOf(
                TranslationDrillItem(
                    index = 1,
                    difficultyLabelVi = "Dễ",
                    vietnameseSentence = "Tôi thích cà phê.",
                    hintVi = "tykätä, kahvi",
                    focusGrammarVi = "Rektio tykätä + -sta",
                    userInput = "Minä tykkään kahvi.",
                    grade = SentenceTranslationGrade(
                        scoreOutOf10 = 7,
                        userFinnish = "Minä tykkään kahvi.",
                        correctedFinnish = "Minä tykkään kahvista.",
                        naturalPuhekieli = "Mä tykkään kahvista.",
                        errors = listOf(
                            WritingErrorItem(
                                category = GrammarErrorType.REKTIO,
                                wrongFragment = "kahvi",
                                correction = "kahvista",
                                explanationVi = "tykätä + elatiivi (-sta)."
                            )
                        ),
                        summaryVi = "Chú ý rektio của động từ tykätä."
                    )
                )
            )
        )

        store.upsertDrillSet(drill)
        store.recordMistakes(drill.items.first().grade!!.errors)

        val record = SavedWritingRecord(
            id = "wr_test_1",
            formatId = "email",
            levelCode = "B1",
            titleVi = "Email cho chủ nhà",
            promptInstructionVi = "Hỏi sửa máy giặt",
            grade = WritingSubmissionGrade(
                overallScore = 82,
                caseGrammarScore = 80,
                kptSpellingScore = 75,
                rektioVocabScore = 85,
                wordOrderFlowScore = 88,
                userText = "Hei, pesukone ei toimi keittiössa.",
                errors = listOf(
                    WritingErrorItem(
                        category = GrammarErrorType.CASE,
                        wrongFragment = "keittiössa",
                        correction = "keittiössä",
                        explanationVi = "Hòa âm nguyên âm trước: ä/ö/y dùng -ssä."
                    )
                ),
                correctedTextFi = "Hei, pesukone ei toimi keittiössä.",
                naturalAlternativeFi = "Hei! Meidän keittiön pesukone meni rikki.",
                coachFeedbackVi = "Bố cục rõ ràng, chú ý hòa âm nguyên âm."
            )
        )

        val snap = store.saveWritingRecord(record)
        assertEquals(1, snap.drillSets.size)
        assertEquals(1, snap.writingRecords.size)
        assertEquals(1, snap.mistakeCounts["REKTIO"])
        assertEquals(1, snap.mistakeCounts["CASE"])

        val reloaded = store.loadSnapshot()
        assertEquals("Sinh hoạt hằng ngày", reloaded.drillSets.first().titleVi)
        assertEquals(82, reloaded.writingRecords.first().grade.overallScore)
        assertTrue(reloaded.mistakeCounts["REKTIO"] == 1)
    }
}
