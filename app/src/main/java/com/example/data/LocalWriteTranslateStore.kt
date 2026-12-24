package com.example.data

import android.content.Context
import android.util.Log
import com.example.model.GrammarErrorType
import com.example.model.SavedWritingRecord
import com.example.model.SentenceTranslationGrade
import com.example.model.TranslationDrillItem
import com.example.model.TranslationDrillSet
import com.example.model.WritingErrorItem
import com.example.model.WritingSubmissionGrade
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

private const val TAG_WT_STORE = "LocalWriteTranslateStore"
private const val MAX_SAVED_DRILLS = 10
private const val MAX_SAVED_WRITINGS = 12

data class WriteTranslateSnapshot(
    val drillSets: List<TranslationDrillSet> = emptyList(),
    val writingRecords: List<SavedWritingRecord> = emptyList(),
    val mistakeCounts: Map<String, Int> = emptyMap()
)

/**
 * Local on-device JSON store for Phase 4 (5-sentence translation sets, graded essays/emails,
 * and categorized mistake tallies for weakness tracking in Phases 5 & 6).
 */
class LocalWriteTranslateStore(
    context: Context,
    userId: String
) {
    private val safeUid = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }
    private val storeFile = File(context.filesDir, "suomi_write_translate_$safeUid.json")

    @Synchronized
    fun loadSnapshot(): WriteTranslateSnapshot {
        if (!storeFile.exists()) return WriteTranslateSnapshot()
        return try {
            val root = JSONObject(storeFile.readText())
            val drills = parseDrillSets(root.optJSONArray("drillSets"))
            val writings = parseWritingRecords(root.optJSONArray("writingRecords"))
            val countsObj = root.optJSONObject("mistakeCounts")
            val counts = buildMap {
                if (countsObj != null) {
                    val keys = countsObj.keys()
                    while (keys.hasNext()) {
                        val k = keys.next()
                        put(k, countsObj.optInt(k, 0))
                    }
                }
            }
            WriteTranslateSnapshot(
                drillSets = drills.sortedByDescending { it.createdAtMs },
                writingRecords = writings.sortedByDescending { it.createdAtMs },
                mistakeCounts = counts
            )
        } catch (e: Exception) {
            Log.w(TAG_WT_STORE, "Failed to read write/translate snapshot", e)
            WriteTranslateSnapshot()
        }
    }

    @Synchronized
    fun upsertDrillSet(set: TranslationDrillSet): WriteTranslateSnapshot {
        val current = loadSnapshot()
        val updatedDrills = (listOf(set) + current.drillSets.filterNot { it.id == set.id })
            .take(MAX_SAVED_DRILLS)
        val next = current.copy(drillSets = updatedDrills)
        persist(next)
        return next
    }

    @Synchronized
    fun saveWritingRecord(record: SavedWritingRecord): WriteTranslateSnapshot {
        val current = loadSnapshot()
        val updatedWritings = (listOf(record) + current.writingRecords.filterNot { it.id == record.id })
            .take(MAX_SAVED_WRITINGS)
        val updatedCounts = incrementMistakes(current.mistakeCounts, record.grade.errors)
        val next = current.copy(
            writingRecords = updatedWritings,
            mistakeCounts = updatedCounts
        )
        persist(next)
        return next
    }

    @Synchronized
    fun recordMistakes(errors: List<WritingErrorItem>): WriteTranslateSnapshot {
        val current = loadSnapshot()
        if (errors.isEmpty()) return current
        val next = current.copy(mistakeCounts = incrementMistakes(current.mistakeCounts, errors))
        persist(next)
        return next
    }

    private fun incrementMistakes(
        current: Map<String, Int>,
        errors: List<WritingErrorItem>
    ): Map<String, Int> {
        val mutable = current.toMutableMap()
        errors.forEach { err ->
            val key = err.category.code
            mutable[key] = (mutable[key] ?: 0) + 1
        }
        return mutable
    }

    private fun persist(snapshot: WriteTranslateSnapshot) {
        try {
            val root = JSONObject().apply {
                put("drillSets", serializeDrillSets(snapshot.drillSets))
                put("writingRecords", serializeWritingRecords(snapshot.writingRecords))
                put(
                    "mistakeCounts",
                    JSONObject().apply {
                        snapshot.mistakeCounts.forEach { (k, v) -> put(k, v) }
                    }
                )
            }
            val tmp = File(storeFile.parentFile, "${storeFile.name}.tmp")
            tmp.writeText(root.toString())
            if (!tmp.renameTo(storeFile)) {
                storeFile.writeText(root.toString())
                tmp.delete()
            }
        } catch (e: Exception) {
            Log.e(TAG_WT_STORE, "Failed to persist write/translate snapshot", e)
        }
    }

    private fun serializeErrors(errors: List<WritingErrorItem>): JSONArray = JSONArray().apply {
        errors.forEach { err ->
            put(
                JSONObject().apply {
                    put("category", err.category.code)
                    put("wrongFragment", err.wrongFragment)
                    put("correction", err.correction)
                    put("explanationVi", err.explanationVi)
                }
            )
        }
    }

    private fun parseErrors(arr: JSONArray?): List<WritingErrorItem> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            add(
                WritingErrorItem(
                    category = GrammarErrorType.fromCode(obj.optString("category", "")),
                    wrongFragment = obj.optString("wrongFragment", ""),
                    correction = obj.optString("correction", ""),
                    explanationVi = obj.optString("explanationVi", "")
                )
            )
        }
    }

    private fun serializeDrillSets(sets: List<TranslationDrillSet>): JSONArray = JSONArray().apply {
        sets.forEach { set ->
            put(
                JSONObject().apply {
                    put("id", set.id)
                    put("levelCode", set.levelCode)
                    put("topicId", set.topicId)
                    put("titleVi", set.titleVi)
                    put("createdAtMs", set.createdAtMs)
                    put(
                        "items",
                        JSONArray().apply {
                            set.items.forEach { item ->
                                put(
                                    JSONObject().apply {
                                        put("index", item.index)
                                        put("difficultyLabelVi", item.difficultyLabelVi)
                                        put("vietnameseSentence", item.vietnameseSentence)
                                        put("hintVi", item.hintVi)
                                        put("focusGrammarVi", item.focusGrammarVi)
                                        put("userInput", item.userInput)
                                        item.grade?.let { g ->
                                            put(
                                                "grade",
                                                JSONObject().apply {
                                                    put("scoreOutOf10", g.scoreOutOf10)
                                                    put("userFinnish", g.userFinnish)
                                                    put("correctedFinnish", g.correctedFinnish)
                                                    put("naturalPuhekieli", g.naturalPuhekieli)
                                                    put("errors", serializeErrors(g.errors))
                                                    put("summaryVi", g.summaryVi)
                                                }
                                            )
                                        }
                                    }
                                )
                            }
                        }
                    )
                }
            )
        }
    }

    private fun parseDrillSets(arr: JSONArray?): List<TranslationDrillSet> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val itemsArr = obj.optJSONArray("items") ?: continue
            val items = buildList {
                for (j in 0 until itemsArr.length()) {
                    val iObj = itemsArr.optJSONObject(j) ?: continue
                    val gObj = iObj.optJSONObject("grade")
                    val grade = gObj?.let {
                        SentenceTranslationGrade(
                            scoreOutOf10 = it.optInt("scoreOutOf10", 0),
                            userFinnish = it.optString("userFinnish", ""),
                            correctedFinnish = it.optString("correctedFinnish", ""),
                            naturalPuhekieli = it.optString("naturalPuhekieli", ""),
                            errors = parseErrors(it.optJSONArray("errors")),
                            summaryVi = it.optString("summaryVi", "")
                        )
                    }
                    add(
                        TranslationDrillItem(
                            index = iObj.optInt("index", j + 1),
                            difficultyLabelVi = iObj.optString("difficultyLabelVi", "Câu ${j + 1}"),
                            vietnameseSentence = iObj.optString("vietnameseSentence", ""),
                            hintVi = iObj.optString("hintVi", ""),
                            focusGrammarVi = iObj.optString("focusGrammarVi", ""),
                            userInput = iObj.optString("userInput", ""),
                            grade = grade
                        )
                    )
                }
            }
            if (items.isNotEmpty()) {
                add(
                    TranslationDrillSet(
                        id = obj.optString("id", "drill_$i"),
                        levelCode = obj.optString("levelCode", "B1"),
                        topicId = obj.optString("topicId", "daily"),
                        titleVi = obj.optString("titleVi", ""),
                        items = items,
                        createdAtMs = obj.optLong("createdAtMs", 0L)
                    )
                )
            }
        }
    }

    private fun serializeWritingRecords(records: List<SavedWritingRecord>): JSONArray = JSONArray().apply {
        records.forEach { rec ->
            put(
                JSONObject().apply {
                    put("id", rec.id)
                    put("formatId", rec.formatId)
                    put("levelCode", rec.levelCode)
                    put("titleVi", rec.titleVi)
                    put("promptInstructionVi", rec.promptInstructionVi)
                    put("createdAtMs", rec.createdAtMs)
                    put(
                        "grade",
                        JSONObject().apply {
                            put("overallScore", rec.grade.overallScore)
                            put("caseGrammarScore", rec.grade.caseGrammarScore)
                            put("kptSpellingScore", rec.grade.kptSpellingScore)
                            put("rektioVocabScore", rec.grade.rektioVocabScore)
                            put("wordOrderFlowScore", rec.grade.wordOrderFlowScore)
                            put("userText", rec.grade.userText)
                            put("errors", serializeErrors(rec.grade.errors))
                            put("correctedTextFi", rec.grade.correctedTextFi)
                            put("naturalAlternativeFi", rec.grade.naturalAlternativeFi)
                            put("coachFeedbackVi", rec.grade.coachFeedbackVi)
                        }
                    )
                }
            )
        }
    }

    private fun parseWritingRecords(arr: JSONArray?): List<SavedWritingRecord> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val gObj = obj.optJSONObject("grade") ?: continue
            add(
                SavedWritingRecord(
                    id = obj.optString("id", "wr_$i"),
                    formatId = obj.optString("formatId", "message"),
                    levelCode = obj.optString("levelCode", "B1"),
                    titleVi = obj.optString("titleVi", ""),
                    promptInstructionVi = obj.optString("promptInstructionVi", ""),
                    createdAtMs = obj.optLong("createdAtMs", 0L),
                    grade = WritingSubmissionGrade(
                        overallScore = gObj.optInt("overallScore", 0),
                        caseGrammarScore = gObj.optInt("caseGrammarScore", 0),
                        kptSpellingScore = gObj.optInt("kptSpellingScore", 0),
                        rektioVocabScore = gObj.optInt("rektioVocabScore", 0),
                        wordOrderFlowScore = gObj.optInt("wordOrderFlowScore", 0),
                        userText = gObj.optString("userText", ""),
                        errors = parseErrors(gObj.optJSONArray("errors")),
                        correctedTextFi = gObj.optString("correctedTextFi", ""),
                        naturalAlternativeFi = gObj.optString("naturalAlternativeFi", ""),
                        coachFeedbackVi = gObj.optString("coachFeedbackVi", "")
                    )
                )
            )
        }
    }
}
