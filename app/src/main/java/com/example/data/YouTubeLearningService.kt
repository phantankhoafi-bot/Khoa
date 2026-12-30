package com.example.data

import android.util.Log
import com.example.model.CefrLevel
import com.example.model.WordQuickLookup
import com.example.model.YOUTUBE_CHUNK_SECONDS
import com.example.model.YouTubeSubtitleSegment
import com.example.model.formatTimestampSec
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.FileDataPart
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ResponseStoppedException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.URLEncoder
import java.util.concurrent.TimeUnit

private const val TAG_YT_AI = "YouTubeLearningService"
private const val YT_PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val YT_FALLBACK_MODEL = "gemini-4-hydrogen"

private const val YT_PRIMARY_TIMEOUT_MS = 45_000L
private const val YT_FALLBACK_TIMEOUT_MS = 50_000L
private const val WORD_LOOKUP_TIMEOUT_MS = 20_000L

class YouTubeLearningService(
    private val sharedCache: SharedAiCacheRepository? = null,
    private val openRouterClient: OpenRouterClient? = null
) {

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(8, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .build()

    private val subtitleSchema: Schema = Schema.obj(
        properties = mapOf(
            "estimatedTotalDurationSec" to Schema.integer(
                description = "Estimated total length of the video in seconds if observable, else 0."
            ),
            "segments" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "startSec" to Schema.double(description = "Absolute start timestamp in seconds from beginning of video (e.g., 12.5)."),
                        "endSec" to Schema.double(description = "Absolute end timestamp in seconds from beginning of video (e.g., 16.8)."),
                        "finnish" to Schema.string(description = "Exact spoken Finnish sentence(s) in this segment. If unclear/inaudible, write [không rõ] — NEVER fabricate."),
                        "vietnamese" to Schema.string(description = "Natural, concise, context-accurate Vietnamese translation. No added ideas, no omitted ideas, no explanations. Translate idioms by meaning.")
                    )
                ),
                description = "Ordered list of timestamped bilingual subtitle segments within the requested 5-minute window."
            )
        )
    )

    private val wordLookupSchema: Schema = Schema.obj(
        properties = mapOf(
            "baseForm" to Schema.string(description = "Exact Finnish dictionary base form (perusmuoto / 1st infinitive)."),
            "wordType" to Schema.string(description = "Part of speech in Vietnamese (Danh từ, Động từ, Tính từ, Trạng từ...)."),
            "grammarForm" to Schema.string(description = "Exact Finnish grammatical form in this sentence (e.g., 'Partitiivi số ít (-a)', 'Preesens ngôi 3 số ít', 'Inessiivi (-ssa)')."),
            "vietnameseMeaning" to Schema.string(description = "Concise, accurate Vietnamese meaning in this sentence's context."),
            "noteVi" to Schema.string(description = "Very short Vietnamese grammar/K-P-T/rektio note (max 1 sentence).")
        )
    )

    private fun buildSubtitleModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = subtitleSchema
                maxOutputTokens = 8192
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content {
                text(
                    """
                    Bạn là chuyên gia phiên âm tiếng Phần Lan và dịch phụ đề Phần Lan → Việt chuẩn xác cho video YouTube.
                    QUY TẮC BẮT BUỘC:
                    1. Nghe thật kỹ lời nói tiếng Phần Lan trong đúng khoảng thời gian được yêu cầu và gắn mốc thời gian tuyệt đối chính xác (startSec, endSec tính bằng giây từ đầu video).
                    2. Chia thành các câu/nhịp nói ngắn gọn dễ học (khoảng 3–8 giây mỗi câu).
                    3. Dịch tiếng Việt ĐÚNG NGHĨA THEO NGỮ CẢNH, tự nhiên, ngắn gọn.
                    4. KHÔNG thêm ý, KHÔNG bỏ ý, KHÔNG giải thích lan man trong bản dịch.
                    5. Thành ngữ / khẩu ngữ tiếng Phần Lan dịch thoát theo đúng nghĩa tiếng Việt.
                    6. Đoạn nào nghe không rõ, ồn hoặc không có tiếng nói rõ ràng thì ghi đúng "[không rõ]" — TUYỆT ĐỐI KHÔNG ĐƯỢC BỊA lời thoại.
                    """.trimIndent()
                )
            }
        )

    private val primarySubtitleModel by lazy { buildSubtitleModel(YT_PRIMARY_MODEL, ThinkingLevel.MINIMAL) }
    private val fallbackSubtitleModel by lazy { buildSubtitleModel(YT_FALLBACK_MODEL, ThinkingLevel.LOW) }

    private val wordLookupModel by lazy {
        Firebase.ai.generativeModel(
            modelName = YT_PRIMARY_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = wordLookupSchema
                maxOutputTokens = 1024
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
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

    /**
     * Fetches the real public YouTube video title via YouTube's public oEmbed endpoint (no API key required).
     */
    suspend fun fetchVideoTitle(canonicalWatchUrl: String): String = withContext(Dispatchers.IO) {
        try {
            val encoded = URLEncoder.encode(canonicalWatchUrl, "UTF-8")
            val req = Request.Builder()
                .url("https://www.youtube.com/oembed?url=$encoded&format=json")
                .header("User-Agent", "Mozilla/5.0")
                .build()
            httpClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@withContext "Video YouTube"
                val body = resp.body?.string().orEmpty()
                val title = JSONObject(body).optString("title", "").trim()
                title.ifBlank { "Video YouTube" }
            }
        } catch (_: Exception) {
            "Video YouTube"
        }
    }

    /**
     * Sends the public YouTube video URL directly as Gemini multimodal video input (FileDataPart)
     * and extracts timestamped Finnish + Vietnamese subtitles for a single 5-minute window.
     */
    suspend fun transcribeAndTranslateChunk(
        videoId: String,
        canonicalWatchUrl: String,
        chunkIndex: Int,
        knownDurationSec: Int
    ): Pair<Int, List<YouTubeSubtitleSegment>> {
        val windowStartSec = chunkIndex * YOUTUBE_CHUNK_SECONDS
        val rawWindowEndSec = (chunkIndex + 1) * YOUTUBE_CHUNK_SECONDS
        val windowEndSec = if (knownDurationSec > 0) rawWindowEndSec.coerceAtMost(knownDurationSec) else rawWindowEndSec

        val startStr = formatTimestampSec(windowStartSec.toDouble())
        val endStr = formatTimestampSec(windowEndSec.toDouble())

        val instruction = """
            Hãy phiên âm lời nói tiếng Phần Lan và dịch sang tiếng Việt cho ĐÚNG ĐOẠN VIDEO TỪ $startStr ($windowStartSec giây) ĐẾN $endStr ($windowEndSec giây).
            - Chỉ trả về các câu nằm trong khoảng [$windowStartSec, $windowEndSec] giây (dùng mốc thời gian tuyệt đối tính từ 00:00 của video).
            - Nếu video kết thúc trước $endStr thì chỉ trả về tới hết video và ghi đúng estimatedTotalDurationSec.
            - Dịch đúng nghĩa theo ngữ cảnh, tự nhiên, ngắn gọn. Không thêm ý, không bỏ ý, không giải thích lan man. Thành ngữ dịch theo nghĩa.
            - Đoạn nghe không rõ ghi [không rõ], tuyệt đối không bịa nội dung.
        """.trimIndent()

        val multimodalInput = content {
            part(FileDataPart(uri = canonicalWatchUrl, mimeType = "video/mp4"))
            text(instruction)
        }

        val cacheKey = SharedAiCacheKey.forYouTubeChunk(videoId, chunkIndex)
        val cachedJson = sharedCache?.getJson(cacheKey)
        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val freshJson = try {
                withTimeout(YT_PRIMARY_TIMEOUT_MS) {
                    val sb = StringBuilder()
                    primarySubtitleModel.generateContentStream(multimodalInput).collect { chunk ->
                        sb.append(chunk.text.orEmpty())
                    }
                    val s = sb.toString()
                    JSONObject(s)
                    s
                }
            } catch (e: TimeoutCancellationException) {
                currentCoroutineContext().ensureActive()
                streamFallbackSubtitles(multimodalInput)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                if (!isTransient(e)) throw e
                Log.w(TAG_YT_AI, "Primary subtitle model failed transiently, switching to fallback", e)
                streamFallbackSubtitles(multimodalInput)
            }
            sharedCache?.putJson(
                cacheKey = cacheKey,
                kind = SharedAiCacheKind.YOUTUBE_CHUNK,
                levelCode = "ALL",
                payloadJson = freshJson
            )
            freshJson
        }

        val json = JSONObject(jsonStr)
        val estDuration = json.optInt("estimatedTotalDurationSec", knownDurationSec)
        val segArr = json.optJSONArray("segments")
        val parsed = buildList {
            if (segArr != null) {
                for (i in 0 until segArr.length()) {
                    val obj = segArr.optJSONObject(i) ?: continue
                    val start = obj.optDouble("startSec", windowStartSec.toDouble()).coerceAtLeast(0.0)
                    val end = obj.optDouble("endSec", start + 3.0).coerceAtLeast(start + 0.5)
                    val fi = obj.optString("finnish", "").trim()
                    val vi = obj.optString("vietnamese", "").trim()
                    if (fi.isNotEmpty() || vi.isNotEmpty()) {
                        add(
                            YouTubeSubtitleSegment(
                                id = "${videoId}_${chunkIndex}_${i}_${start.toInt()}",
                                startSec = start,
                                endSec = end,
                                finnish = fi.ifBlank { "[không rõ]" },
                                vietnamese = vi.ifBlank { "[không rõ]" }
                            )
                        )
                    }
                }
            }
        }.sortedBy { it.startSec }

        return estDuration to parsed
    }

    private suspend fun streamFallbackSubtitles(input: com.google.firebase.ai.type.Content): String {
        return withTimeout(YT_FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            fallbackSubtitleModel.generateContentStream(input).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
    }

    suspend fun lookupWordInContext(
        word: String,
        sentenceFi: String,
        sentenceVi: String,
        level: CefrLevel
    ): WordQuickLookup {
        val cleanWord = word.trim().trim { !it.isLetterOrDigit() && it != '-' && it != '\'' }
        val cacheKey = SharedAiCacheKey.forWordLookup(cleanWord.ifBlank { word }, sentenceFi, level.code)
        val cachedJson = sharedCache?.getJson(cacheKey)

        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val prompt = """
                Phân tích nhanh từ tiếng Phần Lan "$cleanWord" trong câu:
                - Câu Phần Lan: "$sentenceFi"
                - Bản dịch Việt: "$sentenceVi"
                - Trình độ người học: ${level.code}

                Trả về JSON đúng các khóa sau:
                {
                  "baseForm": "dạng gốc từ điển (perusmuoto)",
                  "wordType": "loại từ bằng tiếng Việt",
                  "grammarForm": "dạng biến cách/thì (tuyệt đối không dịch nhầm Preesens thành Phần trăm — phải ghi Thì hiện tại (Preesens))",
                  "vietnameseMeaning": "nghĩa tiếng Việt sát ngữ cảnh",
                  "noteVi": "1 ghi chú cực ngắn (K-P-T / rektio nếu có)"
                }
            """.trimIndent()

            val freshJson = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                openRouterClient.completeJson(
                    systemPrompt = "Bạn là từ điển ngữ pháp tiếng Phần Lan cho người Việt. Chỉ trả về JSON hợp lệ.",
                    userPrompt = prompt,
                    maxTokens = 768,
                    timeoutMs = WORD_LOOKUP_TIMEOUT_MS
                )
            } else {
                withTimeout(WORD_LOOKUP_TIMEOUT_MS) {
                    val sb = StringBuilder()
                    wordLookupModel.generateContentStream(prompt).collect { chunk ->
                        sb.append(chunk.text.orEmpty())
                    }
                    val s = sb.toString()
                    JSONObject(s)
                    s
                }
            }
            sharedCache?.putJson(
                cacheKey = cacheKey,
                kind = SharedAiCacheKind.WORD_LOOKUP,
                levelCode = level.code,
                payloadJson = freshJson
            )
            freshJson
        }

        val json = JSONObject(jsonStr)
        val rawGrammar = json.optString("grammarForm", "")
            .replace("Phần trăm hiện tại", "Thì hiện tại (Preesens)", ignoreCase = true)
            .replace("phần trăm", "thì hiện tại (Preesens)", ignoreCase = true)

        return WordQuickLookup(
            wordInContext = cleanWord.ifBlank { word },
            baseForm = json.optString("baseForm", cleanWord).ifBlank { cleanWord },
            wordType = json.optString("wordType", ""),
            grammarForm = rawGrammar,
            vietnameseMeaning = json.optString("vietnameseMeaning", ""),
            noteVi = json.optString("noteVi", ""),
            sentenceFi = sentenceFi,
            sentenceVi = sentenceVi
        )
    }
}
