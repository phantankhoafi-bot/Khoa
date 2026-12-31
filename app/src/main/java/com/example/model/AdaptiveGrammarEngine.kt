package com.example.model

import com.example.data.GrammarFormula
import com.example.data.GrammarFormulaBank
import java.time.LocalDate
import kotlin.math.min

/**
 * Pure deterministic engine for Adaptive AI Grammar:
 * - 12-question A1 -> B2 placement test slot planning & level assignment
 * - 0..100 mastery tracking across all 128 formulas in GrammarFormulaBank
 * - External signal sync (studied formulas, stored WeaknessItems, Write/Translate mistakes)
 * - 10-question daily set planning (5 FILL_BLANK + 5 MCQ; ~6 weakness/due, 3 level, 1 new)
 * - 1 / 3 / 7-day spaced repetition scheduling for mistakes
 * - Auto difficulty adjustment (>=80% x2 -> up; <50% -> down)
 * - Faulty AI question reporting with penalty rollback
 */
object AdaptiveGrammarEngine {

    val LEVEL_ORDER: List<String> = listOf("A1", "A2", "B1", "B2")

    private val SRS_REVIEW_DAYS: Map<Int, Long> = mapOf(
        1 to 1L,
        2 to 3L,
        3 to 7L
    )

    fun currentEpochDay(): Long = LocalDate.now().toEpochDay()

    fun normalizeLevelCode(raw: String?): String {
        val code = raw?.trim()?.uppercase().orEmpty()
        return if (code in LEVEL_ORDER) code else "A2"
    }

    fun levelIndex(levelCode: String): Int =
        LEVEL_ORDER.indexOf(normalizeLevelCode(levelCode)).coerceAtLeast(0)

    /**
     * Ensures all 128 formulas exist in [profile.formulaMastery] with sensible initial 0..100 scores.
     */
    fun ensureAllFormulasInitialized(
        profile: AdaptiveGrammarProfile,
        allFormulas: List<GrammarFormula> = GrammarFormulaBank.formulas
    ): AdaptiveGrammarProfile {
        val currentIdx = levelIndex(profile.currentLevelCode)
        val merged = profile.formulaMastery.toMutableMap()
        var changed = false

        allFormulas.forEach { formula ->
            if (formula.id !in merged) {
                val fIdx = levelIndex(formula.level)
                val defaultScore = when {
                    fIdx < currentIdx -> 58
                    fIdx == currentIdx -> 35
                    else -> 15
                }
                merged[formula.id] = FormulaMasteryRecord(
                    formulaId = formula.id,
                    score = defaultScore
                )
                changed = true
            }
        }
        return if (changed) profile.copy(formulaMastery = merged) else profile
    }

    /**
     * Idempotently incorporates external app learning signals into the 128-formula mastery map:
     * 1. Studied formulas from TodayViewModel -> floors mastery at >= 68
     * 2. New WeaknessItems from Practice -> reduces matching formula mastery & queues immediate review
     * 3. Incremental Write/Translate mistake deltas -> reduces matching category formulas
     */
    fun syncExternalSignals(
        profile: AdaptiveGrammarProfile,
        studiedFormulaIds: Set<String>,
        weaknesses: List<WeaknessItem>,
        writingMistakeCounts: Map<String, Int>,
        todayEpochDay: Long = currentEpochDay(),
        allFormulas: List<GrammarFormula> = GrammarFormulaBank.formulas
    ): AdaptiveGrammarProfile {
        val base = ensureAllFormulasInitialized(profile, allFormulas)
        val mastery = base.formulaMastery.toMutableMap()
        val appliedWeaknesses = base.appliedWeaknessIds.toMutableSet()
        val appliedWriting = base.appliedWritingMistakeCounts.toMutableMap()
        var changed = false

        // 1. Studied formulas ("Đánh dấu đã hiểu") boost floor to 68
        studiedFormulaIds.forEach { fid ->
            val rec = mastery[fid]
            if (rec != null && rec.score < 68) {
                mastery[fid] = rec.copy(score = 68)
                changed = true
            }
        }

        // 2. Stored WeaknessItems from Practice (apply each unique weakness ID once)
        weaknesses.forEach { w ->
            if (w.id !in appliedWeaknesses) {
                val matched = matchFormulasForWeakness(w, base.currentLevelCode, allFormulas)
                matched.take(2).forEach { formula ->
                    val rec = mastery[formula.id] ?: FormulaMasteryRecord(formula.id)
                    val penalty = (10 + w.wrongCount * 4).coerceAtMost(24)
                    val newScore = (rec.score - penalty).coerceIn(8, 100)
                    val nextDue = if (rec.nextReviewEpochDay > 0L) {
                        min(rec.nextReviewEpochDay, todayEpochDay)
                    } else {
                        todayEpochDay
                    }
                    mastery[formula.id] = rec.copy(
                        score = newScore,
                        wrongCount = rec.wrongCount + 1,
                        reviewStage = maxOf(rec.reviewStage, 1),
                        nextReviewEpochDay = nextDue
                    )
                }
                appliedWeaknesses += w.id
                changed = true
            }
        }

        // 3. Write/Translate error counts (apply only newly accumulated delta per category)
        writingMistakeCounts.forEach { (rawCode, totalCount) ->
            val code = rawCode.trim().uppercase()
            val previousCount = appliedWriting[code] ?: 0
            val delta = totalCount - previousCount
            if (delta > 0) {
                val matched = matchFormulasForWritingError(code, base.currentLevelCode, allFormulas)
                matched.take(3).forEach { formula ->
                    val rec = mastery[formula.id] ?: FormulaMasteryRecord(formula.id)
                    val penalty = (delta * 8).coerceAtMost(24)
                    mastery[formula.id] = rec.copy(
                        score = (rec.score - penalty).coerceIn(10, 100),
                        wrongCount = rec.wrongCount + delta,
                        reviewStage = maxOf(rec.reviewStage, 1),
                        nextReviewEpochDay = if (rec.nextReviewEpochDay > 0L) {
                            min(rec.nextReviewEpochDay, todayEpochDay)
                        } else {
                            todayEpochDay
                        }
                    )
                }
                appliedWriting[code] = totalCount
                changed = true
            }
        }

        return if (changed) {
            base.copy(
                formulaMastery = mastery,
                appliedWeaknessIds = appliedWeaknesses,
                appliedWritingMistakeCounts = appliedWriting
            )
        } else {
            base
        }
    }

    /**
     * Plans the 12-question Placement Test ordered strictly from easy to hard (3 A1, 3 A2, 3 B1, 3 B2),
     * balanced with 6 MCQ + 6 FILL_BLANK.
     */
    fun planPlacementSlots(
        allFormulas: List<GrammarFormula> = GrammarFormulaBank.formulas
    ): List<PlannedGrammarSlot> {
        val chosen = mutableListOf<GrammarFormula>()
        LEVEL_ORDER.forEach { level ->
            val levelPool = allFormulas.filter { it.level.equals(level, ignoreCase = true) }
            val pickedForLevel = pickDiverseFormulas(levelPool, count = 3, excludeIds = chosen.map { it.id }.toSet())
            chosen += pickedForLevel
        }
        // Fallback fill if bank ever had fewer items for a level
        if (chosen.size < 12) {
            val used = chosen.map { it.id }.toMutableSet()
            allFormulas.forEach { f ->
                if (chosen.size < 12 && f.id !in used) {
                    chosen += f
                    used += f.id
                }
            }
        }
        return chosen.take(12).mapIndexed { index, formula ->
            // Alternate MCQ and FILL_BLANK -> 6 MCQ + 6 FILL_BLANK across A1..B2
            val kind = if (index % 2 == 0) QuestionKind.MCQ else QuestionKind.FILL_BLANK
            PlannedGrammarSlot(
                slotIndex = index,
                formula = formula,
                kind = kind,
                bucket = AdaptiveQuestionBucket.PLACEMENT,
                levelCode = normalizeLevelCode(formula.level)
            )
        }
    }

    /**
     * Plans a 10-question daily (or extra) set:
     * - Exactly 5 FILL_BLANK + 5 MCQ
     * - ~6 weakness / due 1-3-7 day review slots
     * - 3 current-level slots
     * - 1 new unpracticed formula slot
     */
    fun planDailySetSlots(
        profile: AdaptiveGrammarProfile,
        todayEpochDay: Long = currentEpochDay(),
        allFormulas: List<GrammarFormula> = GrammarFormulaBank.formulas,
        excludeFormulaIds: Set<String> = emptySet()
    ): List<PlannedGrammarSlot> {
        val normalized = ensureAllFormulasInitialized(profile, allFormulas)
        val mastery = normalized.formulaMastery
        val currentLevel = normalizeLevelCode(normalized.currentLevelCode)
        val currentIdx = levelIndex(currentLevel)

        val picked = mutableListOf<Pair<GrammarFormula, AdaptiveQuestionBucket>>()
        val usedIds = excludeFormulaIds.toMutableSet()

        fun addCandidate(formula: GrammarFormula, bucket: AdaptiveQuestionBucket): Boolean {
            if (formula.id in usedIds) return false
            usedIds += formula.id
            picked += formula to bucket
            return true
        }

        // 1) Up to 6 weakness/due slots: first due SRS mistakes (1/3/7 days), then lowest-mastery weaknesses
        val dueFormulas = allFormulas
            .filter { it.id !in usedIds }
            .filter { mastery[it.id]?.isDueForReview(todayEpochDay) == true }
            .sortedWith(
                compareBy<GrammarFormula> { mastery[it.id]?.nextReviewEpochDay ?: Long.MAX_VALUE }
                    .thenBy { mastery[it.id]?.score ?: 50 }
            )

        for (f in dueFormulas) {
            if (picked.size >= 6) break
            addCandidate(f, AdaptiveQuestionBucket.DUE_REVIEW)
        }

        if (picked.size < 6) {
            val weakFormulas = allFormulas
                .filter { it.id !in usedIds }
                .filter { formula ->
                    val rec = mastery[formula.id]
                    val fIdx = levelIndex(formula.level)
                    fIdx <= currentIdx + 1 && (rec == null || rec.score < 65 || rec.wrongCount > 0)
                }
                .sortedWith(
                    compareByDescending<GrammarFormula> { (mastery[it.id]?.wrongCount ?: 0) > 0 }
                        .thenBy { mastery[it.id]?.score ?: 35 }
                        .thenBy { kotlin.math.abs(levelIndex(it.level) - currentIdx) }
                )
            for (f in weakFormulas) {
                if (picked.size >= 6) break
                addCandidate(f, AdaptiveQuestionBucket.WEAKNESS)
            }
        }

        // 2) 3 current-level slots
        var levelAdded = 0
        val currentLevelPool = allFormulas
            .filter { it.id !in usedIds && normalizeLevelCode(it.level) == currentLevel }
            .sortedWith(
                compareBy<GrammarFormula> { mastery[it.id]?.lastPracticedAtMs ?: 0L }
                    .thenBy { mastery[it.id]?.score ?: 35 }
            )
        for (f in currentLevelPool) {
            if (levelAdded >= 3 || picked.size >= 9) break
            if (addCandidate(f, AdaptiveQuestionBucket.CURRENT_LEVEL)) {
                levelAdded++
            }
        }

        // 3) 1 new formula slot (unpracticed formula at current level or 1 step above)
        val newFormulaCandidate = allFormulas
            .filter { it.id !in usedIds && (mastery[it.id]?.attempts ?: 0) == 0 }
            .sortedWith(
                compareBy<GrammarFormula> {
                    val diff = levelIndex(it.level) - currentIdx
                    when (diff) {
                        0 -> 0
                        1 -> 1
                        -1 -> 2
                        else -> 3 + kotlin.math.abs(diff)
                    }
                }.thenBy { mastery[it.id]?.score ?: 35 }
            )
            .firstOrNull()

        if (newFormulaCandidate != null && picked.size < 10) {
            addCandidate(newFormulaCandidate, AdaptiveQuestionBucket.NEW_FORMULA)
        }

        // 4) Guarantee exactly 10 slots even if excludeFormulaIds filtered many
        if (picked.size < 10) {
            val fallbackPool = allFormulas
                .filter { it.id !in usedIds }
                .sortedBy { kotlin.math.abs(levelIndex(it.level) - currentIdx) }
            for (f in fallbackPool) {
                if (picked.size >= 10) break
                addCandidate(f, AdaptiveQuestionBucket.CURRENT_LEVEL)
            }
        }
        // Final safeguard if excludeFormulaIds was huge
        if (picked.size < 10) {
            val alreadyPickedIds = picked.map { it.first.id }.toSet()
            allFormulas.filter { it.id !in alreadyPickedIds }.take(10 - picked.size).forEach { f ->
                picked += f to AdaptiveQuestionBucket.CURRENT_LEVEL
            }
        }

        // Assign exactly 5 FILL_BLANK and 5 MCQ (alternating so the set feels dynamic & balanced)
        return picked.take(10).mapIndexed { index, (formula, bucket) ->
            val kind = if (index % 2 == 0) QuestionKind.FILL_BLANK else QuestionKind.MCQ
            PlannedGrammarSlot(
                slotIndex = index,
                formula = formula,
                kind = kind,
                bucket = bucket,
                levelCode = normalizeLevelCode(formula.level)
            )
        }
    }

    /**
     * Evaluates a user's answer using strict Finnish diacritic rules:
     * - Ignores case, extra whitespace, and outer punctuation
     * - Strictly distinguishes a/ä and o/ö
     * - Accepts every valid answer in [question.acceptedAnswers]
     */
    fun isAnswerCorrect(
        question: AdaptiveGrammarQuestion,
        userRawAnswer: String
    ): Boolean {
        val allAccepted = (listOf(question.correctAnswer) + question.acceptedAnswers)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()
        return PracticeAnswerEvaluator.isAnswerCorrect(
            userRaw = userRawAnswer,
            correctAnswer = question.correctAnswer,
            acceptedAnswers = allAccepted
        )
    }

    /**
     * Records a single answer into mastery (0..100) and updates 1 -> 3 -> 7 day SRS review schedule.
     */
    fun recordAnswer(
        profile: AdaptiveGrammarProfile,
        question: AdaptiveGrammarQuestion,
        isCorrect: Boolean,
        todayEpochDay: Long = currentEpochDay(),
        nowMs: Long = System.currentTimeMillis()
    ): AdaptiveGrammarProfile {
        val base = ensureAllFormulasInitialized(profile)
        val current = base.formulaMastery[question.formulaId] ?: FormulaMasteryRecord(question.formulaId)

        val updatedRecord = if (isCorrect) {
            val newScore = (current.score + 14).coerceIn(0, 100)
            val (nextStage, nextDueDay) = when {
                current.reviewStage == 1 && current.isDueForReview(todayEpochDay) -> 2 to (todayEpochDay + SRS_REVIEW_DAYS.getValue(2))
                current.reviewStage == 2 && current.isDueForReview(todayEpochDay) -> 3 to (todayEpochDay + SRS_REVIEW_DAYS.getValue(3))
                current.reviewStage >= 3 && current.isDueForReview(todayEpochDay) -> 0 to -1L
                current.reviewStage > 0 -> {
                    // Answered correctly ahead of schedule -> advance 1 step
                    val promoted = current.reviewStage + 1
                    if (promoted > 3) 0 to -1L else promoted to (todayEpochDay + SRS_REVIEW_DAYS.getValue(promoted))
                }
                else -> 0 to -1L
            }
            current.copy(
                score = newScore,
                attempts = current.attempts + 1,
                correctCount = current.correctCount + 1,
                reviewStage = nextStage,
                nextReviewEpochDay = nextDueDay,
                lastPracticedAtMs = nowMs
            )
        } else {
            val newScore = (current.score - 18).coerceIn(0, 100)
            // Schedule review in 1 day (stage 1 -> 3 -> 7 days on subsequent correct reviews)
            current.copy(
                score = newScore,
                attempts = current.attempts + 1,
                wrongCount = current.wrongCount + 1,
                reviewStage = 1,
                nextReviewEpochDay = todayEpochDay + SRS_REVIEW_DAYS.getValue(1),
                lastPracticedAtMs = nowMs
            )
        }

        val updatedMap = base.formulaMastery.toMutableMap()
        updatedMap[question.formulaId] = updatedRecord
        return base.copy(formulaMastery = updatedMap)
    }

    /**
     * Completes the 12-question Placement Test: determines A1/A2/B1/B2 and seeds baseline mastery
     * across all 128 formulas while keeping per-question scores earned during the test.
     */
    fun completePlacementTest(
        profile: AdaptiveGrammarProfile,
        session: AdaptiveGrammarSession,
        allFormulas: List<GrammarFormula> = GrammarFormulaBank.formulas
    ): AdaptiveLevelAdjustment {
        val active = session.activeQuestions
        fun accuracyFor(level: String): Float {
            val qs = active.filter { it.levelCode.equals(level, ignoreCase = true) }
            if (qs.isEmpty()) return 0f
            val right = qs.count { session.answers[it.id]?.isCorrect == true }
            return right.toFloat() / qs.size.toFloat()
        }

        val overall = session.accuracyFraction
        val accA2 = accuracyFor("A2")
        val accB1 = accuracyFor("B1")
        val accB2 = accuracyFor("B2")

        val placedLevel = when {
            accB2 >= 0.66f && overall >= 0.75f -> "B2"
            accB1 >= 0.66f && overall >= 0.55f -> "B1"
            accA2 >= 0.66f && overall >= 0.35f -> "A2"
            overall >= 0.85f -> "B2"
            overall >= 0.62f -> "B1"
            overall >= 0.35f -> "A2"
            else -> "A1"
        }

        val placedIdx = levelIndex(placedLevel)
        val testedFormulaIds = active.map { it.formulaId }.toSet()
        val updatedMastery = profile.formulaMastery.toMutableMap()

        allFormulas.forEach { f ->
            if (f.id !in testedFormulaIds) {
                val fIdx = levelIndex(f.level)
                val existing = updatedMastery[f.id]
                val seededScore = when {
                    fIdx < placedIdx -> maxOf(existing?.score ?: 0, 62)
                    fIdx == placedIdx -> existing?.score?.takeIf { (existing.attempts) > 0 } ?: 38
                    else -> minOf(existing?.score ?: 18, 22)
                }
                updatedMastery[f.id] = (existing ?: FormulaMasteryRecord(f.id)).copy(score = seededScore)
            }
        }

        val updatedProfile = profile.copy(
            placementCompleted = true,
            currentLevelCode = placedLevel,
            consecutiveHighScores = 0,
            formulaMastery = updatedMastery
        )
        val pct = (overall * 100f).toInt()
        val note = "🎯 Đã xếp trình độ $placedLevel ($pct% câu đúng). Từ nay bộ 10 câu mỗi ngày sẽ tự động tối ưu theo điểm yếu của bạn."
        return AdaptiveLevelAdjustment(updatedProfile, note)
    }

    /**
     * Auto-adjusts difficulty after completing a DAILY or EXTRA set:
     * - >=80% accuracy on 2 consecutive sets -> level up (A1 -> A2 -> B1 -> B2)
     * - <50% accuracy -> level down (B2 -> B1 -> A2 -> A1)
     */
    fun applySetCompletionDifficultyRule(
        profile: AdaptiveGrammarProfile,
        accuracyFraction: Float
    ): AdaptiveLevelAdjustment {
        val currentIdx = levelIndex(profile.currentLevelCode)
        val currentCode = LEVEL_ORDER[currentIdx]
        val nextTotal = profile.totalSetsCompleted + 1

        return when {
            accuracyFraction >= 0.80f -> {
                val streak = profile.consecutiveHighScores + 1
                if (streak >= 2) {
                    val upgradedIdx = (currentIdx + 1).coerceAtMost(LEVEL_ORDER.lastIndex)
                    val upgradedCode = LEVEL_ORDER[upgradedIdx]
                    val note = if (upgradedIdx > currentIdx) {
                        "⬆️ Xuất sắc! Bạn đạt ≥80% hai bộ liên tiếp — tự động tăng độ khó lên $upgradedCode."
                    } else {
                        "🏆 Giữ vững phong độ B2 xuất sắc (2 bộ liên tiếp ≥80%)!"
                    }
                    AdaptiveLevelAdjustment(
                        updatedProfile = profile.copy(
                            currentLevelCode = upgradedCode,
                            consecutiveHighScores = 0,
                            totalSetsCompleted = nextTotal
                        ),
                        noteVi = note
                    )
                } else {
                    AdaptiveLevelAdjustment(
                        updatedProfile = profile.copy(
                            consecutiveHighScores = streak,
                            totalSetsCompleted = nextTotal
                        ),
                        noteVi = "🔥 Đạt ≥80%! Thêm 1 bộ nữa ≥80% để tự động tăng độ khó."
                    )
                }
            }

            accuracyFraction < 0.50f -> {
                val loweredIdx = (currentIdx - 1).coerceAtLeast(0)
                val loweredCode = LEVEL_ORDER[loweredIdx]
                val note = if (loweredIdx < currentIdx) {
                    "⬇️ Kết quả dưới 50% — tự động hạ độ khó về $loweredCode để củng cố chắc hơn."
                } else {
                    "💡 Tiếp tục củng cố nền tảng $currentCode — các công thức sai đã vào lịch ôn 1-3-7 ngày."
                }
                AdaptiveLevelAdjustment(
                    updatedProfile = profile.copy(
                        currentLevelCode = loweredCode,
                        consecutiveHighScores = 0,
                        totalSetsCompleted = nextTotal
                    ),
                    noteVi = note
                )
            }

            else -> {
                AdaptiveLevelAdjustment(
                    updatedProfile = profile.copy(
                        consecutiveHighScores = 0,
                        totalSetsCompleted = nextTotal
                    ),
                    noteVi = null
                )
            }
        }
    }

    /**
     * Flags an AI-generated question as faulty ("Câu này bị lỗi"), removes it from accuracy scoring,
     * rolls back any mastery penalty if the user already answered it wrong, and stores its signature.
     */
    fun reportFaultyQuestion(
        profile: AdaptiveGrammarProfile,
        session: AdaptiveGrammarSession,
        questionId: String
    ): Pair<AdaptiveGrammarProfile, AdaptiveGrammarSession> {
        val question = session.questions.firstOrNull { it.id == questionId }
            ?: return profile to session
        if (questionId in session.reportedQuestionIds) {
            return profile to session
        }

        val updatedSession = session.copy(
            reportedQuestionIds = session.reportedQuestionIds + questionId
        )

        val existingAnswer = session.answers[questionId]
        val updatedMastery = profile.formulaMastery.toMutableMap()
        if (existingAnswer != null && !existingAnswer.isCorrect) {
            val rec = updatedMastery[question.formulaId]
            if (rec != null) {
                val restoredWrong = (rec.wrongCount - 1).coerceAtLeast(0)
                updatedMastery[question.formulaId] = rec.copy(
                    score = (rec.score + 18).coerceIn(0, 100),
                    attempts = (rec.attempts - 1).coerceAtLeast(0),
                    wrongCount = restoredWrong,
                    reviewStage = if (restoredWrong == 0) 0 else rec.reviewStage,
                    nextReviewEpochDay = if (restoredWrong == 0) -1L else rec.nextReviewEpochDay
                )
            }
        }

        val signature = questionSignature(question.formulaId, question.promptFi)
        val updatedProfile = profile.copy(
            formulaMastery = updatedMastery,
            reportedSignatures = (profile.reportedSignatures + signature).toList().takeLast(80).toSet()
        )
        return updatedProfile to updatedSession
    }

    fun questionSignature(formulaId: String, promptFi: String): String {
        val cleanPrompt = promptFi.lowercase().replace(Regex("\\s+"), " ").trim().take(80)
        return "${formulaId.trim().lowercase()}|$cleanPrompt"
    }

    fun buildDailySummary(
        profile: AdaptiveGrammarProfile,
        todayEpochDay: Long = currentEpochDay()
    ): AdaptiveDailyGrammarSummary {
        val dueCount = profile.formulaMastery.values.count { it.isDueForReview(todayEpochDay) }
        val daily = profile.dailySession?.takeIf { it.dateEpochDay == todayEpochDay }
        val total = daily?.activeQuestions?.size ?: 10
        val answered = daily?.answeredActiveCount ?: 0
        val completed = daily?.completed == true || (daily != null && daily.isAllActiveAnswered)
        return AdaptiveDailyGrammarSummary(
            placementCompleted = profile.placementCompleted,
            currentLevelCode = normalizeLevelCode(profile.currentLevelCode),
            answeredCount = answered,
            totalCount = total.coerceAtLeast(1),
            isCompleted = completed,
            dueReviewCount = dueCount
        )
    }

    fun masteredFormulaCount(profile: AdaptiveGrammarProfile): Int =
        profile.formulaMastery.values.count { it.score >= 70 }

    fun averageMasteryScore(profile: AdaptiveGrammarProfile): Int {
        if (profile.formulaMastery.isEmpty()) return 0
        return (profile.formulaMastery.values.sumOf { it.score } / profile.formulaMastery.size).coerceIn(0, 100)
    }

    private fun pickDiverseFormulas(
        pool: List<GrammarFormula>,
        count: Int,
        excludeIds: Set<String>
    ): List<GrammarFormula> {
        val available = pool.filter { it.id !in excludeIds }
        if (available.size <= count) return available
        val picked = mutableListOf<GrammarFormula>()
        val usedCategories = mutableSetOf<String>()
        // Pass 1: distinct categories spaced evenly across the list
        val step = (available.size / count).coerceAtLeast(1)
        var i = 0
        while (picked.size < count && i < available.size) {
            val candidate = available[i]
            if (candidate.category !in usedCategories) {
                picked += candidate
                usedCategories += candidate.category
            }
            i += step
        }
        // Pass 2: fill any remaining from available
        for (candidate in available) {
            if (picked.size >= count) break
            if (candidate.id !in picked.map { it.id }) {
                picked += candidate
            }
        }
        return picked
    }

    private fun matchFormulasForWeakness(
        weakness: WeaknessItem,
        levelCode: String,
        allFormulas: List<GrammarFormula>
    ): List<GrammarFormula> {
        val hay = "${weakness.promptFi} ${weakness.explanationVi} ${weakness.correctAnswer}".lowercase()
        val directKeywords = listOf(
            "k-p-t", "astevaihtelu", "rektio", "partitiivi", "illatiivi", "inessiivi",
            "elatiivi", "adessiivi", "ablatiivi", "allatiivi", "genetiivi", "passiivi",
            "nut", "tava", "va", "ttu", "imperatiivi", "konditionaali"
        ).filter { it in hay }

        val byKeyword = if (directKeywords.isNotEmpty()) {
            allFormulas.filter { f ->
                val text = "${f.id} ${f.titleVi} ${f.category} ${f.rulePattern}".lowercase()
                directKeywords.any { kw -> kw in text }
            }
        } else {
            emptyList()
        }
        if (byKeyword.isNotEmpty()) {
            val targetIdx = levelIndex(levelCode)
            return byKeyword.sortedBy { kotlin.math.abs(levelIndex(it.level) - targetIdx) }
        }

        val categoryMatches = when (weakness.category) {
            PracticeCategory.REKTIO -> allFormulas.filter {
                "rektio" in it.id.lowercase() || "rektio" in it.category.lowercase() || "rektio" in it.titleVi.lowercase()
            }
            PracticeCategory.KPT -> allFormulas.filter {
                "kpt" in it.id.lowercase() || "k-p-t" in it.titleVi.lowercase() || "astevaihtelu" in it.titleVi.lowercase()
            }
            PracticeCategory.PARTICIPLES -> allFormulas.filter {
                "partisiip" in it.id.lowercase() || "phân từ" in it.titleVi.lowercase() || "phân từ" in it.category.lowercase()
            }
            PracticeCategory.PASSIVE -> allFormulas.filter {
                "passiiv" in it.id.lowercase() || "bị động" in it.titleVi.lowercase()
            }
            else -> allFormulas.filter { it.level.equals(levelCode, ignoreCase = true) }
        }
        val targetIdx = levelIndex(levelCode)
        return categoryMatches.sortedBy { kotlin.math.abs(levelIndex(it.level) - targetIdx) }
    }

    private fun matchFormulasForWritingError(
        errorCode: String,
        levelCode: String,
        allFormulas: List<GrammarFormula>
    ): List<GrammarFormula> {
        val matches = when (errorCode) {
            "CASE" -> allFormulas.filter {
                "cách" in it.category.lowercase() || "partitiivi" in it.id || "genetiivi" in it.id || "illatiivi" in it.id
            }
            "KPT" -> allFormulas.filter {
                "kpt" in it.id.lowercase() || "k-p-t" in it.titleVi.lowercase() || "astevaihtelu" in it.titleVi.lowercase()
            }
            "REKTIO" -> allFormulas.filter {
                "rektio" in it.id.lowercase() || "rektio" in it.titleVi.lowercase() || "rektio" in it.category.lowercase()
            }
            "WORD_ORDER" -> allFormulas.filter {
                "trật tự" in it.titleVi.lowercase() || "câu" in it.category.lowercase() || "sanajarjestys" in it.id.lowercase()
            }
            "VERB_TENSE" -> allFormulas.filter {
                "động từ" in it.category.lowercase() || "thì" in it.category.lowercase() || "verbi" in it.id.lowercase()
            }
            else -> allFormulas.filter {
                "hòa âm" in it.titleVi.lowercase() || "vokaaliharmonia" in it.id.lowercase() || it.level.equals(levelCode, ignoreCase = true)
            }
        }
        val targetIdx = levelIndex(levelCode)
        return matches.sortedBy { kotlin.math.abs(levelIndex(it.level) - targetIdx) }
    }
}
