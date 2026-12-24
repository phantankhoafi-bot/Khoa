package com.example.data

import android.content.Context
import android.util.Log
import com.example.model.PracticeCategory
import com.example.model.ReadingPassageLesson
import com.example.model.ReadingQuestion
import com.example.model.ReadingVocabItem
import com.example.model.WeaknessItem
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.util.UUID

private const val TAG_PR_STORE = "LocalPracticeStore"
private const val MAX_READING_LESSONS = 12
private const val MAX_WEAKNESS_ITEMS = 80

data class PracticeLocalSnapshot(
    val weaknesses: List<WeaknessItem> = emptyList(),
    val readingLessons: List<ReadingPassageLesson> = emptyList(),
    val totalCompletedDrills: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val totalAnsweredQuestions: Int = 0
)

/**
 * Local on-device JSON persistence for Phase 5:
 * - Auto-recorded Weakness List (from timed drills & reading comprehension errors)
 * - Saved Reading Comprehension passages (so re-reading doesn't re-call Gemini)
 * - Practice stats (used directly in Phase 6 Today dashboard too!)
 */
class LocalPracticeStore(
    context: Context,
    userId: String
) {
    private val safeUid = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }
    private val storeFile = File(context.filesDir, "suomi_practice_$safeUid.json")

    @Synchronized
    fun loadSnapshot(): PracticeLocalSnapshot {
        if (!storeFile.exists()) return PracticeLocalSnapshot()
        return try {
            val root = JSONObject(storeFile.readText())
            PracticeLocalSnapshot(
                weaknesses = parseWeaknesses(root.optJSONArray("weaknesses"))
                    .sortedByDescending { it.lastWrongAtMs },
                readingLessons = parseReadings(root.optJSONArray("readingLessons"))
                    .sortedByDescending { it.createdAtMs },
                totalCompletedDrills = root.optInt("totalCompletedDrills", 0),
                totalCorrectAnswers = root.optInt("totalCorrectAnswers", 0),
                totalAnsweredQuestions = root.optInt("totalAnsweredQuestions", 0)
            )
        } catch (e: Exception) {
            Log.w(TAG_PR_STORE, "Failed to read practice store", e)
            PracticeLocalSnapshot()
        }
    }

    /**
     * Automatically adds or updates a mistake in the learner's Weakness List.
     * Deduplicates by (category + normalized promptFi + correctAnswer).
     */
    @Synchronized
    fun recordWeakness(
        category: PracticeCategory,
        promptFi: String,
        userWrongAnswer: String,
        correctAnswer: String,
        explanationVi: String
    ): PracticeLocalSnapshot {
        val current = loadSnapshot()
        val normPrompt = promptFi.trim().lowercase()
        val normCorrect = correctAnswer.trim().lowercase()

        val existing = current.weaknesses.firstOrNull {
            it.category == category &&
                it.promptFi.trim().lowercase() == normPrompt &&
                it.correctAnswer.trim().lowercase() == normCorrect
        }

        val updatedItem = if (existing != null) {
            existing.copy(
                userWrongAnswer = userWrongAnswer.ifBlank { existing.userWrongAnswer },
                explanationVi = explanationVi.ifBlank { existing.explanationVi },
                wrongCount = existing.wrongCount + 1,
                lastWrongAtMs = System.currentTimeMillis()
            )
        } else {
            WeaknessItem(
                id = "wk_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
                category = category,
                promptFi = promptFi.trim(),
                userWrongAnswer = userWrongAnswer.trim(),
                correctAnswer = correctAnswer.trim(),
                explanationVi = explanationVi.trim(),
                wrongCount = 1,
                lastWrongAtMs = System.currentTimeMillis()
            )
        }

        val merged = (listOf(updatedItem) + current.weaknesses.filterNot { it.id == updatedItem.id })
            .take(MAX_WEAKNESS_ITEMS)

        val next = current.copy(weaknesses = merged)
        persist(next)
        return next
    }

    @Synchronized
    fun markWeaknessMastered(weaknessId: String): PracticeLocalSnapshot {
        val current = loadSnapshot()
        val next = current.copy(
            weaknesses = current.weaknesses.filterNot { it.id == weaknessId }
        )
        persist(next)
        return next
    }

    @Synchronized
    fun recordDrillOutcome(correctCount: Int, totalCount: Int): PracticeLocalSnapshot {
        val current = loadSnapshot()
        val next = current.copy(
            totalCompletedDrills = current.totalCompletedDrills + 1,
            totalCorrectAnswers = current.totalCorrectAnswers + correctCount.coerceAtLeast(0),
            totalAnsweredQuestions = current.totalAnsweredQuestions + totalCount.coerceAtLeast(0)
        )
        persist(next)
        return next
    }

    @Synchronized
    fun saveReadingLesson(lesson: ReadingPassageLesson): PracticeLocalSnapshot {
        val current = loadSnapshot()
        val updated = (listOf(lesson) + current.readingLessons.filterNot { it.id == lesson.id })
            .take(MAX_READING_LESSONS)
        val next = current.copy(readingLessons = updated)
        persist(next)
        return next
    }

    @Synchronized
    fun deleteReadingLesson(lessonId: String): PracticeLocalSnapshot {
        val current = loadSnapshot()
        val next = current.copy(
            readingLessons = current.readingLessons.filterNot { it.id == lessonId }
        )
        persist(next)
        return next
    }

    private fun persist(snapshot: PracticeLocalSnapshot) {
        try {
            val root = JSONObject().apply {
                put("weaknesses", serializeWeaknesses(snapshot.weaknesses))
                put("readingLessons", serializeReadings(snapshot.readingLessons))
                put("totalCompletedDrills", snapshot.totalCompletedDrills)
                put("totalCorrectAnswers", snapshot.totalCorrectAnswers)
                put("totalAnsweredQuestions", snapshot.totalAnsweredQuestions)
            }
            val tmp = File(storeFile.parentFile, "${storeFile.name}.tmp")
            tmp.writeText(root.toString())
            if (!tmp.renameTo(storeFile)) {
                storeFile.writeText(root.toString())
                tmp.delete()
            }
        } catch (e: Exception) {
            Log.e(TAG_PR_STORE, "Failed to persist practice snapshot", e)
        }
    }

    private fun serializeWeaknesses(items: List<WeaknessItem>): JSONArray = JSONArray().apply {
        items.forEach { w ->
            put(
                JSONObject().apply {
                    put("id", w.id)
                    put("category", w.category.code)
                    put("promptFi", w.promptFi)
                    put("userWrongAnswer", w.userWrongAnswer)
                    put("correctAnswer", w.correctAnswer)
                    put("explanationVi", w.explanationVi)
                    put("wrongCount", w.wrongCount)
                    put("lastWrongAtMs", w.lastWrongAtMs)
                }
            )
        }
    }

    private fun parseWeaknesses(arr: JSONArray?): List<WeaknessItem> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val id = obj.optString("id", "").trim()
            val prompt = obj.optString("promptFi", "").trim()
            if (id.isNotEmpty() && prompt.isNotEmpty()) {
                add(
                    WeaknessItem(
                        id = id,
                        category = PracticeCategory.fromCode(obj.optString("category", "REKTIO")),
                        promptFi = prompt,
                        userWrongAnswer = obj.optString("userWrongAnswer", ""),
                        correctAnswer = obj.optString("correctAnswer", ""),
                        explanationVi = obj.optString("explanationVi", ""),
                        wrongCount = obj.optInt("wrongCount", 1).coerceAtLeast(1),
                        lastWrongAtMs = obj.optLong("lastWrongAtMs", 0L)
                    )
                )
            }
        }
    }

    private fun serializeReadings(lessons: List<ReadingPassageLesson>): JSONArray = JSONArray().apply {
        lessons.forEach { l ->
            put(
                JSONObject().apply {
                    put("id", l.id)
                    put("levelCode", l.levelCode)
                    put("topicId", l.topicId)
                    put("titleFi", l.titleFi)
                    put("titleVi", l.titleVi)
                    put("passageFi", l.passageFi)
                    put("summaryVi", l.summaryVi)
                    put("createdAtMs", l.createdAtMs)
                    put(
                        "keyVocab",
                        JSONArray().apply {
                            l.keyVocab.forEach { v ->
                                put(
                                    JSONObject().apply {
                                        put("finnishBase", v.finnishBase)
                                        put("vietnamese", v.vietnamese)
                                        put("noteVi", v.noteVi)
                                    }
                                )
                            }
                        }
                    )
                    put(
                        "questions",
                        JSONArray().apply {
                            l.questions.forEach { q ->
                                put(
                                    JSONObject().apply {
                                        put("id", q.id)
                                        put("questionFi", q.questionFi)
                                        put("questionVi", q.questionVi)
                                        put("options", JSONArray(q.options))
                                        put("correctIndex", q.correctIndex)
                                        put("evidenceQuoteFi", q.evidenceQuoteFi)
                                        put("explanationVi", q.explanationVi)
                                    }
                                )
                            }
                        }
                    )
                }
            )
        }
    }

    private fun parseReadings(arr: JSONArray?): List<ReadingPassageLesson> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val passage = obj.optString("passageFi", "").trim()
            if (passage.isEmpty()) continue
            val vocabArr = obj.optJSONArray("keyVocab")
            val vocab = buildList {
                if (vocabArr != null) {
                    for (j in 0 until vocabArr.length()) {
                        val vObj = vocabArr.optJSONObject(j) ?: continue
                        add(
                            ReadingVocabItem(
                                finnishBase = vObj.optString("finnishBase", ""),
                                vietnamese = vObj.optString("vietnamese", ""),
                                noteVi = vObj.optString("noteVi", "")
                            )
                        )
                    }
                }
            }
            val qArr = obj.optJSONArray("questions")
            val qs = buildList {
                if (qArr != null) {
                    for (j in 0 until qArr.length()) {
                        val qObj = qArr.optJSONObject(j) ?: continue
                        val optsArr = qObj.optJSONArray("options")
                        val opts = buildList {
                            if (optsArr != null) {
                                for (k in 0 until optsArr.length()) {
                                    add(optsArr.optString(k, ""))
                                }
                            }
                        }
                        if (opts.size >= 2) {
                            add(
                                ReadingQuestion(
                                    id = qObj.optString("id", "rq_$j"),
                                    questionFi = qObj.optString("questionFi", ""),
                                    questionVi = qObj.optString("questionVi", ""),
                                    options = opts,
                                    correctIndex = qObj.optInt("correctIndex", 0).coerceIn(0, opts.lastIndex),
                                    evidenceQuoteFi = qObj.optString("evidenceQuoteFi", ""),
                                    explanationVi = qObj.optString("explanationVi", "")
                                )
                            )
                        }
                    }
                }
            }
            add(
                ReadingPassageLesson(
                    id = obj.optString("id", "rd_$i"),
                    levelCode = obj.optString("levelCode", "B1"),
                    topicId = obj.optString("topicId", "everyday"),
                    titleFi = obj.optString("titleFi", ""),
                    titleVi = obj.optString("titleVi", ""),
                    passageFi = passage,
                    summaryVi = obj.optString("summaryVi", ""),
                    keyVocab = vocab,
                    questions = qs,
                    createdAtMs = obj.optLong("createdAtMs", 0L)
                )
            )
        }
    }
}
