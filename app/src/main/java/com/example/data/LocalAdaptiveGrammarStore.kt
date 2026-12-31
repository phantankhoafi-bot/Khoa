package com.example.data

import android.content.Context
import android.util.Log
import com.example.model.AdaptiveAnswerRecord
import com.example.model.AdaptiveGrammarProfile
import com.example.model.AdaptiveGrammarQuestion
import com.example.model.AdaptiveGrammarSession
import com.example.model.AdaptiveQuestionBucket
import com.example.model.AdaptiveSessionMode
import com.example.model.FormulaMasteryRecord
import com.example.model.QuestionKind
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

private const val TAG_ADAPTIVE_STORE = "LocalAdaptiveGrammar"

/**
 * Atomic JSON local store for Adaptive AI Grammar mastery (128 formulas), placement state,
 * 1/3/7-day SRS mistake schedule, and the persisted daily 10-question set.
 * File name contains safeUid so UserDataDeletionManager clears it automatically on "Delete All Data".
 */
class LocalAdaptiveGrammarStore(
    context: Context,
    userId: String
) {
    private val safeUid = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }
    private val storeFile = File(context.filesDir, "suomi_adaptive_grammar_$safeUid.json")

    fun loadProfile(): AdaptiveGrammarProfile {
        if (!storeFile.exists()) return AdaptiveGrammarProfile()
        return try {
            val raw = storeFile.readText(Charsets.UTF_8)
            if (raw.isBlank()) return AdaptiveGrammarProfile()
            parseProfile(JSONObject(raw))
        } catch (e: Exception) {
            Log.e(TAG_ADAPTIVE_STORE, "Failed to load adaptive grammar profile", e)
            AdaptiveGrammarProfile()
        }
    }

    fun saveProfile(profile: AdaptiveGrammarProfile) {
        try {
            val root = serializeProfile(profile)
            val tmp = File(storeFile.parentFile, "${storeFile.name}.tmp")
            tmp.writeText(root.toString(), Charsets.UTF_8)
            if (!tmp.renameTo(storeFile)) {
                storeFile.writeText(root.toString(), Charsets.UTF_8)
                tmp.delete()
            }
        } catch (e: Exception) {
            Log.e(TAG_ADAPTIVE_STORE, "Failed to save adaptive grammar profile", e)
        }
    }

    companion object {
        internal fun serializeProfile(profile: AdaptiveGrammarProfile): JSONObject {
            val root = JSONObject()
            root.put("placementCompleted", profile.placementCompleted)
            root.put("currentLevelCode", profile.currentLevelCode)
            root.put("consecutiveHighScores", profile.consecutiveHighScores)
            root.put("totalSetsCompleted", profile.totalSetsCompleted)

            val masteryArr = JSONArray()
            profile.formulaMastery.values.forEach { rec ->
                masteryArr.put(
                    JSONObject().apply {
                        put("formulaId", rec.formulaId)
                        put("score", rec.score)
                        put("attempts", rec.attempts)
                        put("correctCount", rec.correctCount)
                        put("wrongCount", rec.wrongCount)
                        put("reviewStage", rec.reviewStage)
                        put("nextReviewEpochDay", rec.nextReviewEpochDay)
                        put("lastPracticedAtMs", rec.lastPracticedAtMs)
                    }
                )
            }
            root.put("formulaMastery", masteryArr)

            profile.dailySession?.let { root.put("dailySession", serializeSession(it)) }
            profile.extraSession?.let { root.put("extraSession", serializeSession(it)) }
            profile.placementSession?.let { root.put("placementSession", serializeSession(it)) }

            root.put("reportedSignatures", JSONArray(profile.reportedSignatures.toList()))
            root.put("appliedWeaknessIds", JSONArray(profile.appliedWeaknessIds.toList()))

            val writingObj = JSONObject()
            profile.appliedWritingMistakeCounts.forEach { (k, v) -> writingObj.put(k, v) }
            root.put("appliedWritingMistakeCounts", writingObj)
            return root
        }

        internal fun parseProfile(root: JSONObject): AdaptiveGrammarProfile {
            val masteryMap = mutableMapOf<String, FormulaMasteryRecord>()
            val masteryArr = root.optJSONArray("formulaMastery")
            if (masteryArr != null) {
                for (i in 0 until masteryArr.length()) {
                    val obj = masteryArr.optJSONObject(i) ?: continue
                    val fid = obj.optString("formulaId").trim()
                    if (fid.isEmpty()) continue
                    masteryMap[fid] = FormulaMasteryRecord(
                        formulaId = fid,
                        score = obj.optInt("score", 35).coerceIn(0, 100),
                        attempts = obj.optInt("attempts", 0).coerceAtLeast(0),
                        correctCount = obj.optInt("correctCount", 0).coerceAtLeast(0),
                        wrongCount = obj.optInt("wrongCount", 0).coerceAtLeast(0),
                        reviewStage = obj.optInt("reviewStage", 0).coerceIn(0, 3),
                        nextReviewEpochDay = obj.optLong("nextReviewEpochDay", -1L),
                        lastPracticedAtMs = obj.optLong("lastPracticedAtMs", 0L)
                    )
                }
            }

            val reported = mutableSetOf<String>()
            val repArr = root.optJSONArray("reportedSignatures")
            if (repArr != null) {
                for (i in 0 until repArr.length()) {
                    val s = repArr.optString(i).trim()
                    if (s.isNotEmpty()) reported += s
                }
            }

            val appliedWeak = mutableSetOf<String>()
            val weakArr = root.optJSONArray("appliedWeaknessIds")
            if (weakArr != null) {
                for (i in 0 until weakArr.length()) {
                    val s = weakArr.optString(i).trim()
                    if (s.isNotEmpty()) appliedWeak += s
                }
            }

            val appliedWriting = mutableMapOf<String, Int>()
            val writingObj = root.optJSONObject("appliedWritingMistakeCounts")
            if (writingObj != null) {
                val keys = writingObj.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    appliedWriting[k] = writingObj.optInt(k, 0)
                }
            }

            return AdaptiveGrammarProfile(
                placementCompleted = root.optBoolean("placementCompleted", false),
                currentLevelCode = root.optString("currentLevelCode", "A2").ifBlank { "A2" },
                consecutiveHighScores = root.optInt("consecutiveHighScores", 0),
                totalSetsCompleted = root.optInt("totalSetsCompleted", 0),
                formulaMastery = masteryMap,
                dailySession = root.optJSONObject("dailySession")?.let(::parseSession),
                extraSession = root.optJSONObject("extraSession")?.let(::parseSession),
                placementSession = root.optJSONObject("placementSession")?.let(::parseSession),
                reportedSignatures = reported,
                appliedWeaknessIds = appliedWeak,
                appliedWritingMistakeCounts = appliedWriting
            )
        }

        private fun serializeSession(session: AdaptiveGrammarSession): JSONObject = JSONObject().apply {
            put("id", session.id)
            put("mode", session.mode.name)
            put("dateEpochDay", session.dateEpochDay)
            put("targetLevelCode", session.targetLevelCode)
            put("completed", session.completed)
            put("awardedCompletionXp", session.awardedCompletionXp)
            if (session.difficultyShiftNoteVi != null) {
                put("difficultyShiftNoteVi", session.difficultyShiftNoteVi)
            }
            put("createdAtMs", session.createdAtMs)
            put("reportedQuestionIds", JSONArray(session.reportedQuestionIds.toList()))

            val qArr = JSONArray()
            session.questions.forEach { q ->
                qArr.put(
                    JSONObject().apply {
                        put("id", q.id)
                        put("formulaId", q.formulaId)
                        put("formulaTitleVi", q.formulaTitleVi)
                        put("levelCode", q.levelCode)
                        put("kind", q.kind.name)
                        put("promptFi", q.promptFi)
                        put("promptViHint", q.promptViHint)
                        put("baseCue", q.baseCue)
                        put("options", JSONArray(q.options))
                        put("correctAnswer", q.correctAnswer)
                        put("acceptedAnswers", JSONArray(q.acceptedAnswers))
                        put("explanationVi", q.explanationVi)
                        put("bucket", q.bucket.code)
                        put("verifiedByAi", q.verifiedByAi)
                    }
                )
            }
            put("questions", qArr)

            val ansArr = JSONArray()
            session.answers.values.forEach { a ->
                ansArr.put(
                    JSONObject().apply {
                        put("questionId", a.questionId)
                        put("userAnswer", a.userAnswer)
                        put("isCorrect", a.isCorrect)
                        put("answeredAtMs", a.answeredAtMs)
                    }
                )
            }
            put("answers", ansArr)
        }

        private fun parseSession(obj: JSONObject): AdaptiveGrammarSession {
            val mode = runCatching { AdaptiveSessionMode.valueOf(obj.optString("mode", "DAILY")) }
                .getOrDefault(AdaptiveSessionMode.DAILY)

            val questions = mutableListOf<AdaptiveGrammarQuestion>()
            val qArr = obj.optJSONArray("questions")
            if (qArr != null) {
                for (i in 0 until qArr.length()) {
                    val qObj = qArr.optJSONObject(i) ?: continue
                    val kind = runCatching { QuestionKind.valueOf(qObj.optString("kind", "MCQ")) }
                        .getOrDefault(QuestionKind.MCQ)
                    val opts = mutableListOf<String>()
                    val oArr = qObj.optJSONArray("options")
                    if (oArr != null) {
                        for (j in 0 until oArr.length()) {
                            val v = oArr.optString(j).trim()
                            if (v.isNotEmpty()) opts += v
                        }
                    }
                    val acc = mutableListOf<String>()
                    val aArr = qObj.optJSONArray("acceptedAnswers")
                    if (aArr != null) {
                        for (j in 0 until aArr.length()) {
                            val v = aArr.optString(j).trim()
                            if (v.isNotEmpty()) acc += v
                        }
                    }
                    questions += AdaptiveGrammarQuestion(
                        id = qObj.optString("id", "q_$i"),
                        formulaId = qObj.optString("formulaId"),
                        formulaTitleVi = qObj.optString("formulaTitleVi"),
                        levelCode = qObj.optString("levelCode", "A2"),
                        kind = kind,
                        promptFi = qObj.optString("promptFi"),
                        promptViHint = qObj.optString("promptViHint"),
                        baseCue = qObj.optString("baseCue"),
                        options = opts,
                        correctAnswer = qObj.optString("correctAnswer"),
                        acceptedAnswers = acc,
                        explanationVi = qObj.optString("explanationVi"),
                        bucket = AdaptiveQuestionBucket.fromCode(qObj.optString("bucket", "CURRENT_LEVEL")),
                        verifiedByAi = qObj.optBoolean("verifiedByAi", true)
                    )
                }
            }

            val answers = mutableMapOf<String, AdaptiveAnswerRecord>()
            val ansArr = obj.optJSONArray("answers")
            if (ansArr != null) {
                for (i in 0 until ansArr.length()) {
                    val aObj = ansArr.optJSONObject(i) ?: continue
                    val qId = aObj.optString("questionId").trim()
                    if (qId.isEmpty()) continue
                    answers[qId] = AdaptiveAnswerRecord(
                        questionId = qId,
                        userAnswer = aObj.optString("userAnswer"),
                        isCorrect = aObj.optBoolean("isCorrect", false),
                        answeredAtMs = aObj.optLong("answeredAtMs", 0L)
                    )
                }
            }

            val reported = mutableSetOf<String>()
            val rArr = obj.optJSONArray("reportedQuestionIds")
            if (rArr != null) {
                for (i in 0 until rArr.length()) {
                    val id = rArr.optString(i).trim()
                    if (id.isNotEmpty()) reported += id
                }
            }

            return AdaptiveGrammarSession(
                id = obj.optString("id", "session"),
                mode = mode,
                dateEpochDay = obj.optLong("dateEpochDay", 0L),
                targetLevelCode = obj.optString("targetLevelCode", "A2"),
                questions = questions,
                answers = answers,
                reportedQuestionIds = reported,
                completed = obj.optBoolean("completed", false),
                awardedCompletionXp = obj.optBoolean("awardedCompletionXp", false),
                difficultyShiftNoteVi = obj.optString("difficultyShiftNoteVi").takeIf { it.isNotBlank() },
                createdAtMs = obj.optLong("createdAtMs", 0L)
            )
        }
    }
}
