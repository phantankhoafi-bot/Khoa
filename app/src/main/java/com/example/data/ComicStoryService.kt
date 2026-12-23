package com.example.data

import android.graphics.Bitmap
import android.util.Log
import com.example.model.CefrLevel
import com.example.model.ComicChapter
import com.example.model.ComicPanel
import com.example.model.ComicStyle
import com.example.model.SavedWord
import com.example.model.SmartCardScheduleItem
import com.example.model.SmartDailyPlan
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ImagePart
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.ResponseStoppedException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.util.UUID

private const val TAG = "ComicStoryService"
private const val TEXT_PRIMARY_MODEL = "gemini-4-hydrogen"
private const val TEXT_FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val IMAGE_MODEL = "gemini-nano-banana-2.1"

private const val SCRIPT_PRIMARY_TIMEOUT_MS = 25_000L
private const val SCRIPT_FALLBACK_TIMEOUT_MS = 35_000L
private const val IMAGE_GENERATION_TIMEOUT_MS = 60_000L

class ComicStoryService {

    private val comicScriptSchema: Schema = Schema.obj(
        properties = mapOf(
            "titleFi" to Schema.string(description = "Tiêu đề ngắn tiếng Phần Lan cho trang truyện này."),
            "titleVi" to Schema.string(description = "Tiêu đề tiếng Việt vui nhộn kiểu truyện tranh tập tiếp theo."),
            "recapForNextEpisode" to Schema.string(description = "Tóm tắt 1-2 câu diễn biến cuối trang để nối mạch sang trang truyện tiếp theo."),
            "panels" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "panelNumber" to Schema.integer(description = "Số khung tranh từ 1 đến 4."),
                        "sceneDescriptionEn" to Schema.string(description = "Vivid visual description in English for the comic artist showing action, characters, props, and expressions in this panel."),
                        "finnishDialogue" to Schema.string(description = "Lời thoại tiếng Phần Lan tự nhiên, ngắn gọn (1-2 câu) có lồng ghép tự nhiên các từ mới được giao."),
                        "vietnameseTranslation" to Schema.string(description = "Dịch tiếng Việt vui nhộn, sát nghĩa cho lời thoại khung tranh này."),
                        "usedWords" to Schema.array(
                            items = Schema.string(),
                            description = "Các từ mục tiêu đã xuất hiện trong khung tranh này."
                        )
                    )
                ),
                description = "Đúng 4 khung tranh tạo thành 1 trang truyện tranh hoàn chỉnh và kết mở sang tập sau."
            )
        )
    )

    private val smartPlanSchema: Schema = Schema.obj(
        properties = mapOf(
            "headlineVi" to Schema.string(description = "Lời nhắn động viên ngắn gọn bằng tiếng Việt cho buổi ôn flashcard hôm nay."),
            "orderedItems" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "wordId" to Schema.string(description = "ID chính xác của từ trong danh sách đầu vào."),
                        "priorityScore" to Schema.integer(description = "Điểm ưu tiên ôn tập từ 1 đến 100 (càng cao càng cần học trước)."),
                        "difficultyTagVi" to Schema.string(description = "Nhãn ngắn (vd: 'Từ mới hôm nay', 'Khó nhớ · Ôn gấp', 'Dễ nhầm K-P-T', 'Củng cố')."),
                        "reasonVi" to Schema.string(description = "Lý do ngắn gọn 6-12 từ giải thích vì sao AI xếp từ này vào lượt hôm nay.")
                    )
                ),
                description = "Danh sách các từ được AI sắp xếp xen kẽ từ cũ khó nhớ và từ mới để học hiệu quả nhất hôm nay."
            )
        )
    )

    private fun buildScriptModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = comicScriptSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content {
                text(
                    """
                    Bạn là họa sĩ kịch bản truyện tranh giáo dục tiếng Phần Lan cực kỳ hài hước và sáng tạo (phong cách Doraemon / Songoku / Minecraft).
                    NHIỆM VỤ:
                    - Luôn tạo ĐÚNG 4 khung tranh cho 1 trang truyện liên hoàn (nối tiếp cốt truyện tập trước nếu có).
                    - Phải lồng ghép TẤT CẢ các từ vựng tiếng Phần Lan mục tiêu một cách tự nhiên, đúng ngữ pháp tiếng Phần Lan (được phép chia cách/thì tự nhiên, tuyệt đối không bịa từ sai).
                    - Mỗi khung tranh phải có câu thoại tiếng Phần Lan rõ ràng, ngắn gọn, dễ nhớ, kèm dịch tiếng Việt dí dỏm và mô tả cảnh chi tiết bằng tiếng Anh cho họa sĩ vẽ minh họa.
                    """.trimIndent()
                )
            }
        )

    private val primaryScriptModel by lazy { buildScriptModel(TEXT_PRIMARY_MODEL, ThinkingLevel.LOW) }
    private val fallbackScriptModel by lazy { buildScriptModel(TEXT_FALLBACK_MODEL, ThinkingLevel.MINIMAL) }

    private val smartPlannerModel by lazy {
        Firebase.ai.generativeModel(
            modelName = TEXT_FALLBACK_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = smartPlanSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    // Minimal, safe zero-configuration baseline per Firebase AI Logic image-generation guidelines (1:1 1K canvas)
    private val comicImageModel by lazy {
        Firebase.ai.generativeModel(
            modelName = IMAGE_MODEL,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.IMAGE)
            }
        )
    }

    private fun isTransient(e: Throwable): Boolean {
        val msg = e.message.orEmpty().lowercase()
        if ("app check" in msg || Regex("\\b(?:400|401|403)\\b").containsMatchIn(msg)) return false
        return e is RequestTimeoutException ||
            e is QuotaExceededException ||
            e is ResponseStoppedException ||
            e is ServerException ||
            e is JSONException ||
            e is IOException ||
            "something unexpected happened" in msg ||
            "overloaded" in msg ||
            "unavailable" in msg
    }

    suspend fun generateComicScript(
        words: List<SavedWord>,
        style: ComicStyle,
        level: CefrLevel,
        episodeNumber: Int,
        previousRecap: String?
    ): ComicChapter {
        val wordSummary = words.joinToString("\n") { w ->
            "- ${w.finnish} (${w.vietnamese.ifBlank { "từ tiếng Phần Lan" }})"
        }
        val continuityBlock = if (!previousRecap.isNullOrBlank()) {
            "Tóm tắt tập trước (Trang ${episodeNumber - 1}) để nối tiếp mạch truyện tự nhiên:\n$previousRecap"
        } else {
            "Đây là Trang 1 (tập mở đầu) của bộ truyện tranh hành trình học tiếng Phần Lan!"
        }

        val prompt = """
            Phong cách truyện: ${style.labelVi} (${style.subtitleVi}).
            Trình độ tiếng Phần Lan của người đọc: ${level.code}.
            Tập hiện tại: Trang $episodeNumber.
            $continuityBlock

            Hãy lồng ghép ĐẦY ĐỦ tất cả các từ tiếng Phần Lan sau vào 4 khung tranh của Trang $episodeNumber:
            $wordSummary
        """.trimIndent()

        val jsonStr = try {
            withTimeout(SCRIPT_PRIMARY_TIMEOUT_MS) {
                val sb = StringBuilder()
                primaryScriptModel.generateContentStream(prompt).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                val s = sb.toString()
                JSONObject(s)
                s
            }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            streamFallbackScript(prompt)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            if (!isTransient(e)) throw e
            Log.w(TAG, "Primary comic script model failed transiently, using fallback", e)
            streamFallbackScript(prompt)
        }

        val json = JSONObject(jsonStr)
        val panelsArr = json.optJSONArray("panels")
        val panels = buildList {
            if (panelsArr != null) {
                for (i in 0 until panelsArr.length()) {
                    val obj = panelsArr.optJSONObject(i) ?: continue
                    val usedArr = obj.optJSONArray("usedWords")
                    val usedList = buildList {
                        if (usedArr != null) {
                            for (j in 0 until usedArr.length()) {
                                val token = usedArr.optString(j, "").trim()
                                if (token.isNotEmpty()) add(token)
                            }
                        }
                    }
                    add(
                        ComicPanel(
                            panelNumber = obj.optInt("panelNumber", i + 1),
                            sceneDescriptionEn = obj.optString("sceneDescriptionEn", ""),
                            finnishDialogue = obj.optString("finnishDialogue", ""),
                            vietnameseTranslation = obj.optString("vietnameseTranslation", ""),
                            usedWords = usedList
                        )
                    )
                }
            }
        }

        return ComicChapter(
            id = UUID.randomUUID().toString(),
            episodeNumber = episodeNumber,
            titleVi = json.optString("titleVi", "Trang $episodeNumber: Cuộc phiêu lưu tiếng Phần Lan"),
            titleFi = json.optString("titleFi", "Osa $episodeNumber"),
            style = style,
            targetWords = words.map { it.finnish },
            panels = panels,
            recapForNextEpisode = json.optString("recapForNextEpisode", ""),
            isGeneratingImage = true
        )
    }

    private suspend fun streamFallbackScript(prompt: String): String {
        return withTimeout(SCRIPT_FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            fallbackScriptModel.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
    }

    suspend fun generateComicPageArtwork(chapter: ComicChapter): Bitmap {
        val panelPrompts = chapter.panels.take(4).joinToString("\n") { p ->
            "Panel ${p.panelNumber}: ${p.sceneDescriptionEn} (Short speech bubble in Finnish: \"${p.finnishDialogue.take(65)}\")"
        }
        val imagePrompt = """
            Create a single full-color 4-panel comic book page arranged in a clean 2x2 grid (Panel 1 top-left, Panel 2 top-right, Panel 3 bottom-left, Panel 4 bottom-right) with bold black panel borders and white gutters.
            Art Style: ${chapter.style.artPromptDirective}
            Episode ${chapter.episodeNumber}: ${chapter.titleFi}.
            Consistent recurring characters across all 4 panels, expressive faces, humorous visual storytelling, colorful and lively!
            $panelPrompts
        """.trimIndent()

        val bitmap = withTimeout(IMAGE_GENERATION_TIMEOUT_MS) {
            val response = comicImageModel.generateContent(imagePrompt)
            response.candidates.firstOrNull()
                ?.content?.parts
                ?.filterIsInstance<ImagePart>()
                ?.firstOrNull()
                ?.image
        }

        return bitmap ?: throw IllegalStateException("Mô hình vẽ truyện chưa trả về ảnh. Hãy bấm Vẽ lại trang này.")
    }

    suspend fun buildSmartDailyFlashcardPlan(
        words: List<SavedWord>,
        level: CefrLevel
    ): SmartDailyPlan {
        if (words.isEmpty()) {
            return SmartDailyPlan(
                headlineVi = "Chưa có từ vựng nào trong Rương từ. Hãy lưu từ mới từ tab Đọc báo!",
                items = emptyList(),
                generatedByAi = false
            )
        }

        // Send up to 30 most relevant words to AI for difficulty-aware ordering
        val nowMs = System.currentTimeMillis()
        val candidates = words.sortedWith(
            compareBy<SavedWord> { it.masteryLevel }
                .thenBy { it.reviewCount }
                .thenByDescending { it.createdAt?.toDate()?.time ?: 0L }
        ).take(30)

        val serialized = candidates.joinToString("\n") { w ->
            val createdMs = w.createdAt?.toDate()?.time ?: nowMs
            val updatedMs = w.updatedAt?.toDate()?.time ?: 0L
            val ageHours = ((nowMs - createdMs).coerceAtLeast(0L) / 3_600_000L)
            val daysSinceReview = if (w.reviewCount == 0L || updatedMs == 0L) 999L else ((nowMs - updatedMs).coerceAtLeast(0L) / 86_400_000L)
            "id=${w.id} | fi=${w.finnish} | vi=${w.vietnamese} | mastery=${w.masteryLevel}/5 | reviews=${w.reviewCount} | addedHoursAgo=$ageHours | daysSinceReview=$daysSinceReview"
        }

        val prompt = """
            Bạn là hệ thống SRS thông minh cho người Việt học tiếng Phần Lan trình độ ${level.code}.
            Hãy sắp xếp danh sách từ vựng sau thành thứ tự ôn Flashcard tối ưu cho HÔM NAY:
            - Xen kẽ hợp lý giữa TỪ CŨ khó nhớ / mastery thấp / lâu chưa ôn và TỪ MỚI vừa nạp gần đây.
            - Đánh giá độ khó tiếng Phần Lan thực tế (từ dài, từ ghép, biến âm K-P-T, phân từ, động từ rektio khó được ưu tiên cao hơn).
            - GIỮ ĐÚNG wordId y hệt đầu vào.

            Danh sách từ:
            $serialized
        """.trimIndent()

        val jsonStr = withTimeout(25_000L) {
            val sb = StringBuilder()
            smartPlannerModel.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }

        val json = JSONObject(jsonStr)
        val headline = json.optString("headlineVi", "AI đã trộn từ cũ khó nhớ và từ mới hôm nay theo độ khó của bạn!")
        val arr = json.optJSONArray("orderedItems")
        val validIds = candidates.map { it.id }.toSet()
        val items = buildList {
            if (arr != null) {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("wordId", "")
                    if (id in validIds) {
                        add(
                            SmartCardScheduleItem(
                                wordId = id,
                                priorityScore = obj.optInt("priorityScore", 50),
                                difficultyTagVi = obj.optString("difficultyTagVi", "Ôn hôm nay"),
                                reasonVi = obj.optString("reasonVi", "Cần củng cố hôm nay")
                            )
                        )
                    }
                }
            }
        }

        return SmartDailyPlan(
            headlineVi = headline,
            items = items,
            generatedByAi = items.isNotEmpty()
        )
    }
}
