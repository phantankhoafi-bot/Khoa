package com.example

import com.example.data.GrammarFormulaBank
import com.example.data.LocalAdaptiveGrammarStore
import com.example.model.AdaptiveAnswerRecord
import com.example.model.AdaptiveDailyGrammarSummary
import com.example.model.AdaptiveGrammarEngine
import com.example.model.AdaptiveGrammarProfile
import com.example.model.AdaptiveGrammarQuestion
import com.example.model.AdaptiveGrammarSession
import com.example.model.AdaptiveQuestionBucket
import com.example.model.AdaptiveSessionMode
import com.example.model.DailyProgressCalculator
import com.example.model.DailySrsSummary
import com.example.model.PracticeCategory
import com.example.model.QuestionKind
import com.example.model.TodayPlanAction
import com.example.model.WeaknessItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class AdaptiveGrammarEngineTest {

    @Test
    fun initializesAll128FormulasWithin0To100() {
        assertEquals(128, GrammarFormulaBank.formulas.size)
        val profile = AdaptiveGrammarEngine.ensureAllFormulasInitialized(
            AdaptiveGrammarProfile(currentLevelCode = "A2")
        )
        assertEquals(128, profile.formulaMastery.size)
        assertTrue(profile.formulaMastery.values.all { it.score in 0..100 })
    }

    @Test
    fun placementSlotsCoverA1ToB2With12BalancedQuestions() {
        val slots = AdaptiveGrammarEngine.planPlacementSlots()
        assertEquals(12, slots.size)
        assertEquals(6, slots.count { it.kind == QuestionKind.MCQ })
        assertEquals(6, slots.count { it.kind == QuestionKind.FILL_BLANK })
        assertEquals(3, slots.count { it.levelCode == "A1" })
        assertEquals(3, slots.count { it.levelCode == "A2" })
        assertEquals(3, slots.count { it.levelCode == "B1" })
        assertEquals(3, slots.count { it.levelCode == "B2" })
    }

    @Test
    fun placementScoringAssignsCorrectCefrLevel() {
        val slots = AdaptiveGrammarEngine.planPlacementSlots()
        val questions = slots.map { slot ->
            AdaptiveGrammarQuestion(
                id = "q_${slot.slotIndex}",
                formulaId = slot.formula.id,
                formulaTitleVi = slot.formula.titleVi,
                levelCode = slot.levelCode,
                kind = slot.kind,
                promptFi = "Asun ____.",
                promptViHint = "Tôi sống...",
                correctAnswer = "Tampereella",
                acceptedAnswers = listOf("Tampereella"),
                explanationVi = "Adessiivi",
                bucket = AdaptiveQuestionBucket.PLACEMENT
            )
        }
        // Only A1 & A2 correct -> should place at A2
        val a2Answers = questions.associate { q ->
            q.id to AdaptiveAnswerRecord(
                questionId = q.id,
                userAnswer = if (q.levelCode in setOf("A1", "A2")) "Tampereella" else "wrong",
                isCorrect = q.levelCode in setOf("A1", "A2")
            )
        }
        val baseProfile = AdaptiveGrammarEngine.ensureAllFormulasInitialized(AdaptiveGrammarProfile())
        val a2Session = AdaptiveGrammarSession(
            id = "p_a2",
            mode = AdaptiveSessionMode.PLACEMENT,
            dateEpochDay = 20_000L,
            targetLevelCode = "A2",
            questions = questions,
            answers = a2Answers
        )
        val resA2 = AdaptiveGrammarEngine.completePlacementTest(baseProfile, a2Session)
        assertTrue(resA2.updatedProfile.placementCompleted)
        assertEquals("A2", resA2.updatedProfile.currentLevelCode)

        // All 12 correct -> should place at B2
        val b2Answers = questions.associate { q ->
            q.id to AdaptiveAnswerRecord(q.id, "Tampereella", isCorrect = true)
        }
        val resB2 = AdaptiveGrammarEngine.completePlacementTest(
            baseProfile,
            a2Session.copy(answers = b2Answers)
        )
        assertEquals("B2", resB2.updatedProfile.currentLevelCode)
    }

    @Test
    fun dailySetBlueprintHas5Fill5McqAnd6Weakness3Level1New() {
        val today = 20_100L
        var profile = AdaptiveGrammarEngine.ensureAllFormulasInitialized(
            AdaptiveGrammarProfile(placementCompleted = true, currentLevelCode = "B1")
        )
        // Mark 2 formulas as due for SRS review
        val f0 = GrammarFormulaBank.formulas[0]
        val f1 = GrammarFormulaBank.formulas[1]
        val q0 = AdaptiveGrammarQuestion(
            id = "w0", formulaId = f0.id, formulaTitleVi = f0.titleVi, levelCode = f0.level,
            kind = QuestionKind.FILL_BLANK, promptFi = "A ____", promptViHint = "x",
            correctAnswer = "x", explanationVi = "e"
        )
        profile = AdaptiveGrammarEngine.recordAnswer(profile, q0, isCorrect = false, todayEpochDay = today - 1L)
        profile = AdaptiveGrammarEngine.recordAnswer(
            profile, q0.copy(id = "w1", formulaId = f1.id), isCorrect = false, todayEpochDay = today - 2L
        )

        val slots = AdaptiveGrammarEngine.planDailySetSlots(profile, todayEpochDay = today)
        assertEquals(10, slots.size)
        assertEquals(5, slots.count { it.kind == QuestionKind.FILL_BLANK })
        assertEquals(5, slots.count { it.kind == QuestionKind.MCQ })
        val weaknessAndDueCount = slots.count {
            it.bucket == AdaptiveQuestionBucket.DUE_REVIEW || it.bucket == AdaptiveQuestionBucket.WEAKNESS
        }
        assertEquals(6, weaknessAndDueCount)
        assertEquals(3, slots.count { it.bucket == AdaptiveQuestionBucket.CURRENT_LEVEL })
        assertEquals(1, slots.count { it.bucket == AdaptiveQuestionBucket.NEW_FORMULA })
        // Due review formulas must be prioritized first
        assertTrue(slots.any { it.formula.id == f0.id && it.bucket == AdaptiveQuestionBucket.DUE_REVIEW })
        assertTrue(slots.any { it.formula.id == f1.id && it.bucket == AdaptiveQuestionBucket.DUE_REVIEW })
    }

    @Test
    fun spacedRepetitionSchedules1Then3Then7Days() {
        val day0 = 20_200L
        val formula = GrammarFormulaBank.formulas.first()
        val q = AdaptiveGrammarQuestion(
            id = "q1", formulaId = formula.id, formulaTitleVi = formula.titleVi, levelCode = formula.level,
            kind = QuestionKind.FILL_BLANK, promptFi = "Asun ____ (Tampere).", promptViHint = "Tôi sống ở Tampere.",
            baseCue = "(Tampere)", correctAnswer = "Tampereella", explanationVi = "Adessiivi"
        )
        var profile = AdaptiveGrammarEngine.ensureAllFormulasInitialized(AdaptiveGrammarProfile())

        // Wrong on day 0 -> stage 1, due day 0 + 1
        profile = AdaptiveGrammarEngine.recordAnswer(profile, q, isCorrect = false, todayEpochDay = day0)
        var rec = profile.formulaMastery.getValue(formula.id)
        assertEquals(1, rec.reviewStage)
        assertEquals(day0 + 1L, rec.nextReviewEpochDay)

        // Correct on day + 1 -> stage 2, due (day + 1) + 3
        profile = AdaptiveGrammarEngine.recordAnswer(profile, q, isCorrect = true, todayEpochDay = day0 + 1L)
        rec = profile.formulaMastery.getValue(formula.id)
        assertEquals(2, rec.reviewStage)
        assertEquals(day0 + 4L, rec.nextReviewEpochDay)

        // Correct on day + 4 -> stage 3, due (day + 4) + 7
        profile = AdaptiveGrammarEngine.recordAnswer(profile, q, isCorrect = true, todayEpochDay = day0 + 4L)
        rec = profile.formulaMastery.getValue(formula.id)
        assertEquals(3, rec.reviewStage)
        assertEquals(day0 + 11L, rec.nextReviewEpochDay)

        // Correct on day + 11 -> graduated (stage 0, cleared)
        profile = AdaptiveGrammarEngine.recordAnswer(profile, q, isCorrect = true, todayEpochDay = day0 + 11L)
        rec = profile.formulaMastery.getValue(formula.id)
        assertEquals(0, rec.reviewStage)
        assertEquals(-1L, rec.nextReviewEpochDay)
    }

    @Test
    fun autoDifficultyUpgradesAfterTwo80PercentSetsAndDowngradesBelow50() {
        var profile = AdaptiveGrammarProfile(placementCompleted = true, currentLevelCode = "A2")

        // First >=80% set -> stays A2, consecutiveHighScores = 1
        val after1 = AdaptiveGrammarEngine.applySetCompletionDifficultyRule(profile, 0.80f)
        assertEquals("A2", after1.updatedProfile.currentLevelCode)
        assertEquals(1, after1.updatedProfile.consecutiveHighScores)

        // Second >=80% set -> upgrades to B1, resets streak
        val after2 = AdaptiveGrammarEngine.applySetCompletionDifficultyRule(after1.updatedProfile, 0.90f)
        assertEquals("B1", after2.updatedProfile.currentLevelCode)
        assertEquals(0, after2.updatedProfile.consecutiveHighScores)
        assertNotNull(after2.noteVi)

        // <50% set -> downgrades back to A2
        val afterLow = AdaptiveGrammarEngine.applySetCompletionDifficultyRule(after2.updatedProfile, 0.40f)
        assertEquals("A2", afterLow.updatedProfile.currentLevelCode)
        assertEquals(0, afterLow.updatedProfile.consecutiveHighScores)
    }

    @Test
    fun strictFinnishGradingPreservesDiacriticsAndAcceptsValidAlternatives() {
        val q = AdaptiveGrammarQuestion(
            id = "q_fill",
            formulaId = "vokaaliharmonia",
            formulaTitleVi = "Hòa âm nguyên âm",
            levelCode = "A1",
            kind = QuestionKind.FILL_BLANK,
            promptFi = "Asun ____ (Helsinki).",
            promptViHint = "Tôi sống ở Helsinki.",
            baseCue = "(Helsinki)",
            correctAnswer = "Helsingissä",
            acceptedAnswers = listOf("Helsingissä", "Helsingin keskustassa"),
            explanationVi = "Chỉ có e, i nên dùng -ssä."
        )

        // Case & extra spaces ignored
        assertTrue(AdaptiveGrammarEngine.isAnswerCorrect(q, "  helsingissä  "))
        assertTrue(AdaptiveGrammarEngine.isAnswerCorrect(q, "HELSINGISSÄ."))
        // Alternative accepted answer works
        assertTrue(AdaptiveGrammarEngine.isAnswerCorrect(q, "helsingin   keskustassa"))
        // Missing ä -> strictly rejected!
        assertFalse(AdaptiveGrammarEngine.isAnswerCorrect(q, "Helsingissa"))
    }

    @Test
    fun reportingFaultyQuestionExcludesItAndRollsBackWrongPenalty() {
        val formula = GrammarFormulaBank.formulas.first()
        val q = AdaptiveGrammarQuestion(
            id = "q_bad",
            formulaId = formula.id,
            formulaTitleVi = formula.titleVi,
            levelCode = formula.level,
            kind = QuestionKind.MCQ,
            promptFi = "Bad AI ____ sentence.",
            promptViHint = "Câu lỗi",
            options = listOf("a", "b", "c", "d"),
            correctAnswer = "a",
            explanationVi = "e"
        )
        val initial = AdaptiveGrammarEngine.ensureAllFormulasInitialized(AdaptiveGrammarProfile())
        val scoreBefore = initial.formulaMastery.getValue(formula.id).score
        val afterWrong = AdaptiveGrammarEngine.recordAnswer(initial, q, isCorrect = false, todayEpochDay = 20_000L)
        assertTrue(afterWrong.formulaMastery.getValue(formula.id).score < scoreBefore)

        val session = AdaptiveGrammarSession(
            id = "s1",
            mode = AdaptiveSessionMode.DAILY,
            dateEpochDay = 20_000L,
            targetLevelCode = "A2",
            questions = listOf(q),
            answers = mapOf(q.id to AdaptiveAnswerRecord(q.id, "b", isCorrect = false))
        )
        val (restoredProfile, updatedSession) = AdaptiveGrammarEngine.reportFaultyQuestion(afterWrong, session, q.id)
        assertEquals(scoreBefore, restoredProfile.formulaMastery.getValue(formula.id).score)
        assertTrue(updatedSession.activeQuestions.isEmpty())
        assertTrue(restoredProfile.reportedSignatures.isNotEmpty())
    }

    @Test
    fun externalSignalsSyncStudiedFormulasWeaknessesAndWritingMistakesIdempotently() {
        val formulaId = GrammarFormulaBank.formulas.first().id
        val initial = AdaptiveGrammarEngine.ensureAllFormulasInitialized(AdaptiveGrammarProfile(currentLevelCode = "A1"))
        val weakness = WeaknessItem(
            id = "w_kpt_1",
            category = PracticeCategory.KPT,
            promptFi = "Minä ____ (nukkua).",
            correctAnswer = "nukun",
            userWrongAnswer = "nukkun",
            explanationVi = "K-P-T thuận kk -> k",
            wrongCount = 2
        )
        val synced1 = AdaptiveGrammarEngine.syncExternalSignals(
            profile = initial,
            studiedFormulaIds = setOf(formulaId),
            weaknesses = listOf(weakness),
            writingMistakeCounts = mapOf("KPT" to 2),
            todayEpochDay = 20_300L
        )
        assertTrue(synced1.formulaMastery.getValue(formulaId).score >= 68)
        val kptScoreAfterFirst = synced1.formulaMastery["kpt_suora"]?.score ?: 100
        assertTrue(kptScoreAfterFirst < 58)

        // Running sync again with the exact same signals must NOT drain score further
        val synced2 = AdaptiveGrammarEngine.syncExternalSignals(
            profile = synced1,
            studiedFormulaIds = setOf(formulaId),
            weaknesses = listOf(weakness),
            writingMistakeCounts = mapOf("KPT" to 2),
            todayEpochDay = 20_300L
        )
        assertEquals(kptScoreAfterFirst, synced2.formulaMastery["kpt_suora"]?.score)
    }

    @Test
    fun localStoreJsonSerializationRoundTripsDailySessionAndMastery() {
        val base = AdaptiveGrammarEngine.ensureAllFormulasInitialized(
            AdaptiveGrammarProfile(
                placementCompleted = true,
                currentLevelCode = "B1",
                consecutiveHighScores = 1,
                totalSetsCompleted = 3
            )
        )
        val q = AdaptiveGrammarQuestion(
            id = "q_rt",
            formulaId = "kpt_suora",
            formulaTitleVi = "Biến âm K-P-T thuận",
            levelCode = "A2",
            kind = QuestionKind.FILL_BLANK,
            promptFi = "Minä ____ (nukkua).",
            promptViHint = "Tôi ngủ.",
            baseCue = "(nukkua, minä)",
            correctAnswer = "nukun",
            acceptedAnswers = listOf("nukun"),
            explanationVi = "kk -> k",
            bucket = AdaptiveQuestionBucket.WEAKNESS
        )
        val daily = AdaptiveGrammarSession(
            id = "daily_1",
            mode = AdaptiveSessionMode.DAILY,
            dateEpochDay = 20_400L,
            targetLevelCode = "B1",
            questions = listOf(q),
            answers = mapOf(q.id to AdaptiveAnswerRecord(q.id, "nukun", isCorrect = true))
        )
        val withDaily = base.copy(dailySession = daily)
        val json = LocalAdaptiveGrammarStore.serializeProfile(withDaily)
        val restored = LocalAdaptiveGrammarStore.parseProfile(json)

        assertEquals(true, restored.placementCompleted)
        assertEquals("B1", restored.currentLevelCode)
        assertEquals(1, restored.consecutiveHighScores)
        assertEquals(128, restored.formulaMastery.size)
        assertNotNull(restored.dailySession)
        assertEquals(20_400L, restored.dailySession?.dateEpochDay)
        assertEquals("nukun", restored.dailySession?.answers?.get("q_rt")?.userAnswer)
    }

    @Test
    fun todayPlanIncludesDailyGrammarItem() {
        val plan = DailyProgressCalculator.buildTodayPlan(
            srsSummary = DailySrsSummary(),
            weaknesses = emptyList(),
            studiedFormulaCount = 5,
            totalFormulaCount = 128,
            todayXp = 10,
            dailyGoalXp = 50,
            dailyGrammarSummary = AdaptiveDailyGrammarSummary(
                placementCompleted = true,
                currentLevelCode = "B1",
                answeredCount = 4,
                totalCount = 10,
                isCompleted = false,
                dueReviewCount = 2
            )
        )
        val grammarItem = plan.firstOrNull { it.action == TodayPlanAction.OPEN_DAILY_GRAMMAR }
        assertNotNull(grammarItem)
        assertTrue(grammarItem!!.titleVi.contains("Bài ngữ pháp hôm nay"))
        assertTrue(grammarItem.titleVi.contains("4/10"))
    }
}
