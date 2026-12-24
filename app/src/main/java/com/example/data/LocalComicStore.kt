package com.example.data

import android.content.Context
import android.net.Uri
import android.util.Log
import com.example.model.ComicChapter
import com.example.model.ComicPanel
import com.example.model.ComicStyle
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream

private const val TAG_COMIC_STORE = "LocalComicStore"

/**
 * Persists generated comic chapters AND user-uploaded comic page images in app-private storage
 * so pages and attached illustrations remain available across sessions.
 */
class LocalComicStore(
    private val context: Context,
    private val userId: String
) {
    private fun sanitizeId(raw: String): String =
        raw.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }

    private val storageFile: File
        get() = File(context.filesDir, "suomi_comics_${sanitizeId(userId)}.json")

    private val imagesDir: File
        get() = File(context.filesDir, "comic_images_${sanitizeId(userId)}").apply { mkdirs() }

    fun loadChapters(): List<ComicChapter> {
        val file = storageFile
        if (!file.exists()) return emptyList()
        return try {
            val arr = JSONArray(file.readText())
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val panelsArr = obj.optJSONArray("panels")
                    val panels = buildList {
                        if (panelsArr != null) {
                            for (p in 0 until panelsArr.length()) {
                                val pObj = panelsArr.optJSONObject(p) ?: continue
                                val usedArr = pObj.optJSONArray("usedWords")
                                val used = buildList {
                                    if (usedArr != null) {
                                        for (u in 0 until usedArr.length()) {
                                            val w = usedArr.optString(u, "").trim()
                                            if (w.isNotEmpty()) add(w)
                                        }
                                    }
                                }
                                add(
                                    ComicPanel(
                                        panelNumber = pObj.optInt("panelNumber", p + 1),
                                        settingEn = pObj.optString("settingEn", ""),
                                        actionEn = pObj.optString("actionEn", ""),
                                        expressionEn = pObj.optString("expressionEn", ""),
                                        cameraAngleEn = pObj.optString("cameraAngleEn", ""),
                                        finnishDialogue = pObj.optString("finnishDialogue", ""),
                                        vietnameseTranslation = pObj.optString("vietnameseTranslation", ""),
                                        usedWords = used
                                    )
                                )
                            }
                        }
                    }
                    val targetArr = obj.optJSONArray("targetWords")
                    val targets = buildList {
                        if (targetArr != null) {
                            for (t in 0 until targetArr.length()) {
                                val w = targetArr.optString(t, "").trim()
                                if (w.isNotEmpty()) add(w)
                            }
                        }
                    }
                    val imgPath = obj.optString("attachedImagePath", "").takeIf {
                        it.isNotBlank() && File(it).exists()
                    }
                    add(
                        ComicChapter(
                            id = obj.optString("id"),
                            episodeNumber = obj.optInt("episodeNumber", i + 1),
                            titleVi = obj.optString("titleVi", "Trang ${i + 1}"),
                            titleFi = obj.optString("titleFi", "Sivu ${i + 1}"),
                            style = ComicStyle.fromId(obj.optString("styleId", "")),
                            targetWords = targets,
                            panels = panels,
                            englishImagePrompt = obj.optString("englishImagePrompt", ""),
                            recapForNextEpisode = obj.optString("recapForNextEpisode", ""),
                            attachedImagePath = imgPath
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Log.w(TAG_COMIC_STORE, "Failed to load saved comic chapters", e)
            emptyList()
        }
    }

    fun saveChapters(chapters: List<ComicChapter>) {
        try {
            val arr = JSONArray()
            chapters.forEach { chapter ->
                val panelsArr = JSONArray()
                chapter.panels.forEach { p ->
                    panelsArr.put(
                        JSONObject().apply {
                            put("panelNumber", p.panelNumber)
                            put("settingEn", p.settingEn)
                            put("actionEn", p.actionEn)
                            put("expressionEn", p.expressionEn)
                            put("cameraAngleEn", p.cameraAngleEn)
                            put("finnishDialogue", p.finnishDialogue)
                            put("vietnameseTranslation", p.vietnameseTranslation)
                            put("usedWords", JSONArray(p.usedWords))
                        }
                    )
                }
                arr.put(
                    JSONObject().apply {
                        put("id", chapter.id)
                        put("episodeNumber", chapter.episodeNumber)
                        put("titleVi", chapter.titleVi)
                        put("titleFi", chapter.titleFi)
                        put("styleId", chapter.style.id)
                        put("targetWords", JSONArray(chapter.targetWords))
                        put("panels", panelsArr)
                        put("englishImagePrompt", chapter.englishImagePrompt)
                        put("recapForNextEpisode", chapter.recapForNextEpisode)
                        put("attachedImagePath", chapter.attachedImagePath.orEmpty())
                    }
                )
            }
            storageFile.writeText(arr.toString())
        } catch (e: Exception) {
            Log.e(TAG_COMIC_STORE, "Failed to save comic chapters", e)
        }
    }

    /**
     * Copies a user-selected image URI (from Android Photo Picker) into app-private storage
     * and returns its permanent local file path.
     */
    fun copyPickedImageForChapter(chapterId: String, uri: Uri): String? {
        return try {
            val dest = File(imagesDir, "${sanitizeId(chapterId)}_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(dest).use { output ->
                    input.copyTo(output)
                }
            } ?: return null
            if (dest.exists() && dest.length() > 0L) dest.absolutePath else null
        } catch (e: Exception) {
            Log.e(TAG_COMIC_STORE, "Failed to copy picked comic image", e)
            null
        }
    }
}
