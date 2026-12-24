package com.example.data

import android.content.Context
import android.util.Log
import com.example.model.DialogueLine
import com.example.model.ListeningDialogueLesson
import com.example.model.ListeningQuestion
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

private const val TAG_LS_STORE = "LocalListenSpeakStore"
private const val MAX_SAVED_LESSONS = 12

/**
 * Persists generated everyday Finnish listening/speaking lessons locally on device
 * so learners can replay dialogues and review questions without redundant API calls.
 */
class LocalListenSpeakStore(
    context: Context,
    userId: String
) {
    private val safeUid = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }
    private val storeFile = File(context.filesDir, "suomi_listen_speak_$safeUid.json")

    @Synchronized
    fun loadLessons(): List<ListeningDialogueLesson> {
        if (!storeFile.exists()) return emptyList()
        return try {
            val root = JSONObject(storeFile.readText())
            val arr = root.optJSONArray("lessons") ?: return emptyList()
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    parseLesson(obj)?.let { add(it) }
                }
            }.sortedByDescending { it.createdAtMs }
        } catch (e: Exception) {
            Log.w(TAG_LS_STORE, "Failed to read saved listen/speak lessons", e)
            emptyList()
        }
    }

    @Synchronized
    fun saveLesson(lesson: ListeningDialogueLesson): List<ListeningDialogueLesson> {
        val current = loadLessons().filterNot { it.id == lesson.id }
        val updated = (listOf(lesson) + current).take(MAX_SAVED_LESSONS)
        persistList(updated)
        return updated
    }

    @Synchronized
    fun deleteLesson(lessonId: String): List<ListeningDialogueLesson> {
        val updated = loadLessons().filterNot { it.id == lessonId }
        persistList(updated)
        return updated
    }

    private fun persistList(lessons: List<ListeningDialogueLesson>) {
        try {
            val root = JSONObject()
            val arr = JSONArray()
            lessons.forEach { lesson ->
                arr.put(serializeLesson(lesson))
            }
            root.put("lessons", arr)
            val tmp = File(storeFile.parentFile, "${storeFile.name}.tmp")
            tmp.writeText(root.toString())
            if (!tmp.renameTo(storeFile)) {
                storeFile.writeText(root.toString())
                tmp.delete()
            }
        } catch (e: Exception) {
            Log.e(TAG_LS_STORE, "Failed to persist listen/speak lessons", e)
        }
    }

    private fun serializeLesson(lesson: ListeningDialogueLesson): JSONObject = JSONObject().apply {
        put("id", lesson.id)
        put("levelCode", lesson.levelCode)
        put("topicId", lesson.topicId)
        put("titleVi", lesson.titleVi)
        put("titleFi", lesson.titleFi)
        put("contextVi", lesson.contextVi)
        put("speakingPromptFi", lesson.speakingPromptFi)
        put("speakingPromptVi", lesson.speakingPromptVi)
        put("createdAtMs", lesson.createdAtMs)
        put(
            "lines",
            JSONArray().apply {
                lesson.lines.forEach { line ->
                    put(
                        JSONObject().apply {
                            put("speaker", line.speaker)
                            put("kirjakieli", line.kirjakieli)
                            put("puhekieli", line.puhekieli)
                            put("vietnamese", line.vietnamese)
                        }
                    )
                }
            }
        )
        put(
            "questions",
            JSONArray().apply {
                lesson.questions.forEach { q ->
                    put(
                        JSONObject().apply {
                            put("id", q.id)
                            put("questionFi", q.questionFi)
                            put("questionVi", q.questionVi)
                            put("correctIndex", q.correctIndex)
                            put("explanationVi", q.explanationVi)
                            put("options", JSONArray(q.options))
                        }
                    )
                }
            }
        )
    }

    private fun parseLesson(obj: JSONObject): ListeningDialogueLesson? {
        val id = obj.optString("id", "").trim()
        if (id.isEmpty()) return null

        val linesArr = obj.optJSONArray("lines")
        val lines = buildList {
            if (linesArr != null) {
                for (i in 0 until linesArr.length()) {
                    val lObj = linesArr.optJSONObject(i) ?: continue
                    add(
                        DialogueLine(
                            speaker = lObj.optString("speaker", ""),
                            kirjakieli = lObj.optString("kirjakieli", ""),
                            puhekieli = lObj.optString("puhekieli", ""),
                            vietnamese = lObj.optString("vietnamese", "")
                        )
                    )
                }
            }
        }
        if (lines.isEmpty()) return null

        val qArr = obj.optJSONArray("questions")
        val questions = buildList {
            if (qArr != null) {
                for (i in 0 until qArr.length()) {
                    val qObj = qArr.optJSONObject(i) ?: continue
                    val optsArr = qObj.optJSONArray("options")
                    val opts = buildList {
                        if (optsArr != null) {
                            for (j in 0 until optsArr.length()) {
                                add(optsArr.optString(j, ""))
                            }
                        }
                    }
                    if (opts.size >= 2) {
                        add(
                            ListeningQuestion(
                                id = qObj.optString("id", "q_$i"),
                                questionFi = qObj.optString("questionFi", ""),
                                questionVi = qObj.optString("questionVi", ""),
                                options = opts,
                                correctIndex = qObj.optInt("correctIndex", 0).coerceIn(0, opts.lastIndex),
                                explanationVi = qObj.optString("explanationVi", "")
                            )
                        )
                    }
                }
            }
        }

        return ListeningDialogueLesson(
            id = id,
            levelCode = obj.optString("levelCode", "B1"),
            topicId = obj.optString("topicId", "cafe"),
            titleVi = obj.optString("titleVi", ""),
            titleFi = obj.optString("titleFi", ""),
            contextVi = obj.optString("contextVi", ""),
            lines = lines,
            questions = questions,
            speakingPromptFi = obj.optString("speakingPromptFi", ""),
            speakingPromptVi = obj.optString("speakingPromptVi", ""),
            createdAtMs = obj.optLong("createdAtMs", 0L)
        )
    }
}
