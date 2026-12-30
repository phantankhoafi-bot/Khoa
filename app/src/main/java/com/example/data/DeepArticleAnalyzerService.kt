package com.example.data

import android.util.Log
import com.example.model.CefrLevel
import com.example.model.DeepSentenceAnalysis
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.SentenceStructure
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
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
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException

private const val TAG = "DeepArticleAnalyzer"
private const val FALLBACK_MODEL_NAME = "gemini-3.5-flash-lite"
private const val VERIFY_MODEL_NAME = "gemini-4-hydrogen"
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val VERIFY_PRIMARY_TIMEOUT_MS = 25_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|500|502|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
    "something unexpected happened",
    "connection reset",
    "broken pipe",
    "timeout",
    "temporarily"
)

class DeepArticleAnalyzerService(
    private val sharedCache: SharedAiCacheRepository? = null,
    private val openRouterClient: OpenRouterClient? = null
) {

    // Focused schema: Natural translation + Section 2 (Sentence Structure) + Section 4 (Concise Word-by-Word)
    private val deepAnalysisSchema: Schema = Schema.obj(
        properties = mapOf(
            "naturalTranslationVi" to Schema.string(
                description = "Dịch tiếng Việt tự nhiên, gọn gàng và sát nghĩa."
            ),
            "structure" to Schema.obj(
                properties = mapOf(
                    "sentenceType" to Schema.string(description = "Loại câu ngắn gọn (vd: Câu đơn hiện tại, Câu phức có cụm phân từ...)."),
                    "clauses" to Schema.array(
                        items = Schema.string(),
                        description = "Tối đa 2-3 mệnh đề/cụm chính, ngắn gọn."
                    ),
                    "subject" to Schema.string(description = "Chủ ngữ (Subjekti) ngắn gọn."),
                    "verbChain" to Schema.string(description = "Động từ / Chuỗi động từ chính."),
                    "obj" to Schema.string(description = "Tân ngữ (Objekti) nếu có, không có để chuỗi rỗng."),
                    "adverbials" to Schema.string(description = "Trạng ngữ (nơi chốn, thời gian, cách thức) ngắn gọn nếu có.")
                )
            ),
            "words" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "index" to Schema.integer(description = "Thứ tự 0-based của từ trong câu."),
                        "wordInSentence" to Schema.string(description = "Từ đúng như trong câu (bỏ dấu câu cuối)."),
                        "baseForm" to Schema.string(description = "ĐÚNG 1 từ gốc từ điển duy nhất (perusmuoto), vd: 'alkaa', 'ampua'. Nếu không chắc ghi 'Chưa chắc'."),
                        "wordType" to Schema.string(description = "Loại từ tiếng Việt ngắn gọn (Danh từ, Động từ, Trợ động từ, Phân từ, Tính từ, Trạng từ, Đại từ, Liên từ...)."),
                        "stem" to Schema.string(description = "Thân từ (vartalo) sau khi tách đuôi."),
                        "endings" to Schema.array(
                            items = Schema.string(),
                            description = "Tách RIÊNG từng đuôi/hậu tố theo thứ tự (vd: ['-nee-', '-n'], ['-ssa']). Rỗng [] nếu không có đuôi."
                        ),
                        "grammarForm" to Schema.string(description = "Cách / thì / ngôi / dạng phân từ chính xác (vd: 'Thì hiện tại (Preesens), ngôi thứ 3 số ít', 'Inessiivi số ít (-ssa)'). TUYỆT ĐỐI KHÔNG viết 'Phần trăm'."),
                        "consonantGradation" to Schema.string(description = "Biến đổi K-P-T nếu thực sự có (vd: 't → tt'), không có ghi 'Không'."),
                        "causedByWord" to Schema.string(description = "Từ nào gây ra dạng này (ngắn gọn 3-8 từ)."),
                        "whyUsedHere" to Schema.string(description = "Lý do dùng dạng này — NGẮN GỌN 1 câu dễ hiểu (tối đa 22 từ)."),
                        "similarExample" to Schema.string(description = "1 ví dụ ngắn cùng cấu trúc (Phần Lan + Việt)."),
                        "vietnameseGloss" to Schema.string(description = "Nghĩa tiếng Việt ngắn gọn của từ này trong câu."),
                        "uncertain" to Schema.boolean(description = "True nếu không chắc và đã ghi 'Chưa chắc'.")
                    )
                ),
                description = "Phân tích ĐỦ MỌI TỪ trong câu, trình bày súc tích, không dài dòng."
            )
        )
    )

    private val verificationSchema: Schema = Schema.obj(
        properties = mapOf(
            "verificationNoteVi" to Schema.string(description = "Nhận xét kiểm duyệt ngắn gọn 1 câu."),
            "correctionsMade" to Schema.array(
                items = Schema.string(),
                description = "Các lỗi đã sửa (rỗng nếu lần 1 đã chuẩn)."
            ),
            "hasDoubt" to Schema.boolean(description = "True nếu còn điểm 'Chưa chắc'."),
            "updatedWords" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "index" to Schema.integer(),
                        "baseForm" to Schema.string(),
                        "wordType" to Schema.string(),
                        "stem" to Schema.string(),
                        "endings" to Schema.array(items = Schema.string()),
                        "grammarForm" to Schema.string(),
                        "consonantGradation" to Schema.string(),
                        "causedByWord" to Schema.string(),
                        "whyUsedHere" to Schema.string(),
                        "uncertain" to Schema.boolean()
                    )
                ),
                description = "CHỈ liệt kê những từ sai cần sửa. Để mảng rỗng [] nếu đã đúng."
            )
        )
    )

    private val pass1SystemPrompt = """
        Bạn là gia sư tiếng Phần Lan cho người Việt (tiếng Phần Lan phổ thông & đời sống).
        QUY TẮC BẮT BUỘC:
        1. Giải thích bằng tiếng Việt NGẮN GỌN, SÚC TÍCH, DỄ HIỂU (không viết dài dòng lan man).
        2. Không bỏ sót từ nào trong câu. KHÔNG BAO GIỜ bịa từ gốc hay biến âm K-P-T; nếu không chắc ghi "Chưa chắc" và uncertain = true.
        3. CẤM LỖI DỊCH THUẬT NGỮ:
           - Thì hiện tại (Preesens) PHẢI ghi là "Thì hiện tại (Preesens)" — TUYỆT ĐỐI KHÔNG bao giờ dịch nhầm thành "Phần trăm"!
           - Mỗi từ chỉ ghi 1 từ gốc chuẩn từ điển (perusmuoto), ví dụ động từ 'alkaa' có gốc là 'alkaa' (KHÔNG viết 'alkua / alkaa').
           - Thì Perfekti (on + NUT-partisiippi): 'on' gốc là 'olla', từ thứ hai (vd: 'ampunut') gốc là động từ chính ('ampua'), KHÔNG nhầm là phân từ của 'olla'.
        4. Tập trung đúng trọng tâm: Dịch tự nhiên + Mục 2 (Cấu trúc câu gọn) + Mục 4 (Mổ xẻ từng từ súc tích).
    """.trimIndent()

    private val pass2VerifierPrompt = """
        Bạn là lớp kiểm duyệt chéo tiếng Phần Lan lần 2.
        Rà soát nhanh JSON lần 1 và CHỈ sửa nếu có lỗi thật về:
        1. Từ gốc (perusmuoto) sai hoặc ghi 2 từ ghép dấu "/" (vd 'alkua / alkaa' -> 'alkaa').
        2. Dịch sai thuật ngữ (vd "Phần trăm" -> "Thì hiện tại (Preesens)", hoặc nhầm phân từ của 'olla').
        3. Sai cách / đuôi biến cách / bịa biến âm K-P-T.
        Nếu mọi từ đã chính xác, trả về updatedWords = [].
    """.trimIndent()

    private fun buildModel(
        modelName: String,
        thinkingLevel: ThinkingLevel,
        schema: Schema,
        maxTokens: Int,
        instruction: String
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = maxTokens
            thinkingConfig = thinkingConfig {
                this.thinkingLevel = thinkingLevel
            }
        },
        systemInstruction = content { text(instruction) }
    )

    private fun isTransientOrRecoverableFailure(e: Throwable): Boolean {
        val msg = e.message.orEmpty().lowercase()
        // Never treat App Check or client-auth 400/401/403 as transient
        if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) {
            return false
        }
        if (e is RequestTimeoutException ||
            e is QuotaExceededException ||
            e is ResponseStoppedException ||
            e is JSONException ||
            e is IOException
        ) {
            return true
        }
        if (e is ServerException || TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) {
            return true
        }
        return TRANSIENT_PHRASES.any { it in msg }
    }

    private suspend fun streamJsonWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        primaryTimeoutMs: Long,
        prompt: String
    ): Pair<String, Boolean> {
        var lastError: Throwable? = null
        // Attempt 1 & quick retry on primary if transient blip
        for (attempt in 0..1) {
            try {
                val text = withTimeout(primaryTimeoutMs) {
                    val sb = StringBuilder()
                    primary.generateContentStream(prompt).collect { chunk ->
                        sb.append(chunk.text.orEmpty())
                    }
                    sb.toString()
                }
                if (text.isNotBlank()) {
                    // Validate JSON before returning so truncated/malformed JSON triggers fallback cleanly
                    JSONObject(text)
                    return text to false
                }
            } catch (e: TimeoutCancellationException) {
                currentCoroutineContext().ensureActive()
                lastError = e
                Log.w(TAG, "Primary timed out (attempt ${attempt + 1}); falling back", e)
                break
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                if (!isTransientOrRecoverableFailure(e)) throw e
                lastError = e
                Log.w(TAG, "Primary transient failure (attempt ${attempt + 1}): ${e.message}")
                if (attempt == 0) {
                    delay(450L)
                }
            }
        }

        // Fallback to fast, ultra-reliable gemini-3.5-flash-lite
        try {
            val fallbackText = withTimeout(FALLBACK_TIMEOUT_MS) {
                val sb = StringBuilder()
                fallback.generateContentStream(prompt).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                sb.toString()
            }
            if (fallbackText.isNotBlank()) {
                JSONObject(fallbackText)
                return fallbackText to true
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Log.e(TAG, "Fallback also failed", e)
            throw e
        }

        throw lastError ?: IllegalStateException("Không nhận được phản hồi JSON hợp lệ từ AI.")
    }

    fun isOpenRouterActive(): Boolean = openRouterClient?.isEnabledForArticleAnalysis() == true

    fun activeEngineLabel(selectedModel: GeminiModelOption): String =
        if (isOpenRouterActive() && openRouterClient != null) {
            "🔑 OpenRouter · ${openRouterClient.shortModelLabel()}"
        } else {
            selectedModel.displayNameVi
        }

    /**
     * Fast cache-only lookup (0 AI calls) used for instant pre-pass before launching batch AI workers.
     */
    suspend fun checkCachedAnalysis(
        sentence: String,
        level: CefrLevel,
        selectedModel: GeminiModelOption
    ): DeepSentenceAnalysis? {
        val cache = sharedCache ?: return null
        val isCostSavingSinglePass = isOpenRouterActive() || selectedModel == GeminiModelOption.FLASH_LITE
        val deepKey = SharedAiCacheKey.forSentenceAnalysis(sentence, level.code, deepVerified = true)
        val fastKey = SharedAiCacheKey.forSentenceAnalysis(sentence, level.code, deepVerified = false)
        val cachedJson = cache.getJson(deepKey)
            ?: if (isCostSavingSinglePass) cache.getJson(fastKey) else null
        if (cachedJson.isNullOrBlank()) return null
        return runCatching {
            val parsed = parseCachedAnalysisJson(sentence, cachedJson)
            if (parsed.naturalTranslationVi.isBlank() || parsed.words.isEmpty()) null else parsed
        }.getOrNull()
    }

    suspend fun analyzeSentenceTwoPass(
        sentence: String,
        level: CefrLevel,
        selectedModel: GeminiModelOption,
        skipCache: Boolean = false,
        onStageChanged: (String) -> Unit
    ): DeepSentenceAnalysis {
        val useOpenRouter = openRouterClient?.isEnabledForArticleAnalysis() == true
        val isCostSavingSinglePass = useOpenRouter || selectedModel == GeminiModelOption.FLASH_LITE
        val deepKey = SharedAiCacheKey.forSentenceAnalysis(sentence, level.code, deepVerified = true)
        val fastKey = SharedAiCacheKey.forSentenceAnalysis(sentence, level.code, deepVerified = false)

        // Strategy 1: Reuse shared cloud cache (0 API calls!)
        if (!skipCache && sharedCache != null) {
            val cachedJson = sharedCache.getJson(deepKey)
                ?: if (isCostSavingSinglePass) sharedCache.getJson(fastKey) else null
            if (!cachedJson.isNullOrBlank()) {
                runCatching {
                    onStageChanged("⚡ Lấy từ bộ nhớ dùng chung (0 lượt AI)...")
                    val cached = parseCachedAnalysisJson(sentence, cachedJson)
                    if (cached.naturalTranslationVi.isNotBlank() && cached.words.isNotEmpty()) {
                        return cached
                    }
                }.onFailure {
                    Log.w(TAG, "Cached sentence analysis malformed; regenerating", it)
                }
            }
        }

        // OpenRouter BYOK path for sentence analysis
        if (useOpenRouter && openRouterClient != null) {
            val orModelLabel = "OpenRouter · ${openRouterClient.shortModelLabel()}"
            onStageChanged("🔑 Đang mổ xẻ qua $orModelLabel...")
            val openRouterPrompt = """
                Trình độ học viên: ${level.code} (${level.titleVi}).
                Mổ xẻ gọn gàng, chính xác câu tiếng Phần Lan sau (KHÔNG bỏ sót từ nào, mỗi trường viết THẬT NGẮN GỌN để JSON gọn và hoàn chỉnh):
                "$sentence"

                Trả về ĐÚNG 1 JSON object theo mẫu sau (không bọc markdown, không giải thích ngoài JSON):
                {
                  "naturalTranslationVi": "Dịch tiếng Việt tự nhiên, sát nghĩa",
                  "structure": {
                    "sentenceType": "Loại câu ngắn gọn",
                    "clauses": ["Tối đa 2 mệnh đề chính ngắn gọn"],
                    "subject": "Chủ ngữ",
                    "verbChain": "Động từ chính",
                    "obj": "Tân ngữ (hoặc \"\")",
                    "adverbials": "Trạng ngữ (hoặc \"\")"
                  },
                  "words": [
                    {
                      "index": 0,
                      "wordInSentence": "Từ trong câu (bỏ dấu câu cuối)",
                      "baseForm": "1 từ gốc từ điển duy nhất (perusmuoto)",
                      "wordType": "Loại từ ngắn gọn",
                      "stem": "Thân từ (vartalo)",
                      "endings": ["-ssa"],
                      "grammarForm": "Cách/thì/ngôi chuẩn (vd: Thì hiện tại (Preesens), Inessiivi số ít (-ssa) — CẤM viết 'Phần trăm')",
                      "consonantGradation": "Biến đổi K-P-T hoặc 'Không'",
                      "causedByWord": "Từ gây ra dạng này (3-6 từ)",
                      "whyUsedHere": "Lý do ngắn gọn (tối đa 16 từ)",
                      "similarExample": "1 cụm/câu ngắn tương tự (FI - VI)",
                      "vietnameseGloss": "Nghĩa ngắn gọn",
                      "uncertain": false
                    }
                  ]
                }
            """.trimIndent()

            var lastParseErr: Exception? = null
            for (completenessAttempt in 0..1) {
                if (completenessAttempt == 1) {
                    onStageChanged("🔁 Đang hoàn thiện lại JSON qua $orModelLabel...")
                }
                val orJson = openRouterClient.completeJson(
                    systemPrompt = pass1SystemPrompt,
                    userPrompt = openRouterPrompt,
                    maxTokens = 8192,
                    timeoutMs = 75_000L
                )
                val parsed = parsePass1Json(
                    originalSentence = sentence,
                    jsonString = orJson,
                    modelUsedLabel = orModelLabel
                )
                if (parsed.naturalTranslationVi.isNotBlank() && parsed.words.isNotEmpty()) {
                    val finalized = parsed.copy(
                        verifiedBySecondPass = false,
                        verificationNoteVi = "🔑 Mổ xẻ bằng $orModelLabel (đã lưu bộ nhớ dùng chung)."
                    )
                    sharedCache?.putJson(
                        cacheKey = fastKey,
                        kind = SharedAiCacheKind.SENTENCE_ANALYSIS,
                        levelCode = level.code,
                        payloadJson = serializeAnalysisForCache(finalized)
                    )
                    return finalized
                }
                lastParseErr = JSONException("JSON thiếu bản dịch hoặc danh sách từ.")
                if (completenessAttempt == 0) delay(500L)
            }
            throw lastParseErr ?: JSONException("OpenRouter trả về phân tích chưa đầy đủ.")
        }

        val stageLabel = if (isCostSavingSinglePass) {
            "Đang mổ xẻ tiết kiệm (${selectedModel.displayNameVi})..."
        } else {
            "Bước 1/2: Đang mổ xẻ (${selectedModel.displayNameVi})..."
        }
        onStageChanged(stageLabel)

        val pass1Primary = buildModel(
            modelName = selectedModel.modelName,
            thinkingLevel = selectedModel.thinkingLevel,
            schema = deepAnalysisSchema,
            maxTokens = selectedModel.maxOutputTokens.coerceAtLeast(8192),
            instruction = pass1SystemPrompt
        )
        // If primary is already Flash-Lite, fall back to Hydrogen LOW for resilience; otherwise fall back to Flash-Lite
        val fallbackName = if (selectedModel == GeminiModelOption.FLASH_LITE) VERIFY_MODEL_NAME else FALLBACK_MODEL_NAME
        val fallbackThinking = if (selectedModel == GeminiModelOption.FLASH_LITE) ThinkingLevel.LOW else ThinkingLevel.MINIMAL
        val pass1Fallback = buildModel(
            modelName = fallbackName,
            thinkingLevel = fallbackThinking,
            schema = deepAnalysisSchema,
            maxTokens = 8192,
            instruction = pass1SystemPrompt
        )

        val pass1Prompt = """
            Trình độ học viên: ${level.code} (${level.titleVi}).
            Mổ xẻ gọn gàng, chính xác câu tiếng Phần Lan sau (KHÔNG bỏ sót từ nào, KHÔNG dài dòng):
            "$sentence"

            Chỉ trả về:
            - Dịch tự nhiên (naturalTranslationVi)
            - Mục 2: Cấu trúc câu (structure)
            - Mục 4: Phân tích từng từ (words) súc tích, chuẩn xác.
        """.trimIndent()

        val (pass1JsonStr, usedFallbackPass1) = streamJsonWithFallback(
            primary = pass1Primary,
            fallback = pass1Fallback,
            primaryTimeoutMs = selectedModel.primaryTimeoutMs,
            prompt = pass1Prompt
        )

        val usedLabel = if (usedFallbackPass1) {
            if (fallbackName == VERIFY_MODEL_NAME) "Gemini Hydrogen · Dự phòng" else "Gemini 3.5 Flash-Lite"
        } else {
            selectedModel.displayNameVi
        }

        val initial = parsePass1Json(
            originalSentence = sentence,
            jsonString = pass1JsonStr,
            modelUsedLabel = usedLabel
        )

        // Strategy 2: In default Flash-Lite cost-saving mode, skip the second verification call (saves 50%+ API calls)
        if (isCostSavingSinglePass) {
            val fastResult = initial.copy(
                verifiedBySecondPass = false,
                verificationNoteVi = "Chế độ tiết kiệm Flash-Lite (1 lượt AI · đã lưu bộ nhớ dùng chung)."
            )
            sharedCache?.putJson(
                cacheKey = fastKey,
                kind = SharedAiCacheKind.SENTENCE_ANALYSIS,
                levelCode = level.code,
                payloadJson = serializeAnalysisForCache(fastResult)
            )
            return fastResult
        }

        // --- PASS 2: Independent check for Hydrogen / Deep models ---
        onStageChanged("Bước 2/2: AI kiểm duyệt chéo...")

        val finalResult = try {
            val pass2Primary = buildModel(
                modelName = VERIFY_MODEL_NAME,
                thinkingLevel = ThinkingLevel.LOW,
                schema = verificationSchema,
                maxTokens = 4096,
                instruction = pass2VerifierPrompt
            )
            val pass2Fallback = buildModel(
                modelName = FALLBACK_MODEL_NAME,
                thinkingLevel = ThinkingLevel.MINIMAL,
                schema = verificationSchema,
                maxTokens = 4096,
                instruction = pass2VerifierPrompt
            )

            val pass2Prompt = """
                Câu gốc: "$sentence"
                JSON lần 1:
                $pass1JsonStr
                Kiểm tra nhanh lỗi từ gốc, thuật ngữ (Preesens, không viết 'Phần trăm'), cách, đuôi và K-P-T. Nếu đúng hết trả về updatedWords = [].
            """.trimIndent()

            val (pass2JsonStr, _) = streamJsonWithFallback(
                primary = pass2Primary,
                fallback = pass2Fallback,
                primaryTimeoutMs = VERIFY_PRIMARY_TIMEOUT_MS,
                prompt = pass2Prompt
            )
            if (pass2JsonStr.isBlank()) initial else applyVerificationPass(initial, pass2JsonStr)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Second verification pass skipped after error", e)
            initial.copy(
                verifiedBySecondPass = false,
                verificationNoteVi = "Đã mổ xẻ xong (bước kiểm duyệt chéo tạm bỏ qua)."
            )
        }

        sharedCache?.putJson(
            cacheKey = if (finalResult.verifiedBySecondPass) deepKey else fastKey,
            kind = SharedAiCacheKind.SENTENCE_ANALYSIS,
            levelCode = level.code,
            payloadJson = serializeAnalysisForCache(finalResult)
        )
        return finalResult
    }

    private fun parsePass1Json(
        originalSentence: String,
        jsonString: String,
        modelUsedLabel: String
    ): DeepSentenceAnalysis {
        val json = JSONObject(jsonString)

        val structObj = json.optJSONObject("structure")
        val structure = SentenceStructure(
            sentenceType = structObj?.optString("sentenceType", "").orEmpty(),
            clauses = structObj?.optJSONArray("clauses").toStringList(),
            subject = structObj?.optString("subject", "").orEmpty(),
            verbChain = structObj?.optString("verbChain", "").orEmpty(),
            obj = structObj?.optString("obj", "").orEmpty(),
            adverbials = structObj?.optString("adverbials", "").orEmpty()
        )

        val words = mutableListOf<DeepWordAnalysis>()
        val wordsArr = json.optJSONArray("words")
        if (wordsArr != null) {
            for (i in 0 until wordsArr.length()) {
                val obj = wordsArr.optJSONObject(i) ?: continue
                val baseForm = obj.optString("baseForm", "Chưa chắc")
                val rawGrammarForm = obj.optString("grammarForm", "")
                    .replace("Phần trăm hiện tại", "Thì hiện tại (Preesens)", ignoreCase = true)
                    .replace("phần trăm hiện tại", "Thì hiện tại (Preesens)", ignoreCase = true)
                val uncertain = obj.optBoolean("uncertain", false) ||
                    baseForm.contains("Chưa chắc", ignoreCase = true) ||
                    rawGrammarForm.contains("Chưa chắc", ignoreCase = true)
                words.add(
                    DeepWordAnalysis(
                        index = obj.optInt("index", i),
                        wordInSentence = obj.optString("wordInSentence", ""),
                        baseForm = baseForm,
                        wordType = obj.optString("wordType", ""),
                        stem = obj.optString("stem", ""),
                        endings = obj.optJSONArray("endings").toStringList(),
                        grammarForm = rawGrammarForm,
                        consonantGradation = obj.optString("consonantGradation", "Không"),
                        causedByWord = obj.optString("causedByWord", ""),
                        whyUsedHere = obj.optString("whyUsedHere", ""),
                        contrastiveMeaning = "",
                        similarExample = obj.optString("similarExample", ""),
                        vietnameseGloss = obj.optString("vietnameseGloss", ""),
                        uncertain = uncertain
                    )
                )
            }
        }

        return DeepSentenceAnalysis(
            originalSentence = originalSentence,
            naturalTranslationVi = json.optString("naturalTranslationVi", ""),
            literalChunks = emptyList(),
            structure = structure,
            wordLinks = emptyList(),
            words = words,
            grammarPoints = emptyList(),
            verifiedBySecondPass = false,
            verificationNoteVi = "",
            correctionsFromSecondPass = emptyList(),
            hasDoubt = words.any { it.uncertain },
            modelUsedLabel = modelUsedLabel
        )
    }

    private fun applyVerificationPass(
        initial: DeepSentenceAnalysis,
        pass2JsonStr: String
    ): DeepSentenceAnalysis {
        val json = JSONObject(pass2JsonStr)
        val noteVi = json.optString("verificationNoteVi", "Đã kiểm duyệt lần 2 hoàn tất.")
        val corrections = json.optJSONArray("correctionsMade").toStringList()
        val hasDoubtFlag = json.optBoolean("hasDoubt", false)

        val updatedMap = mutableMapOf<Int, JSONObject>()
        val updatedArr = json.optJSONArray("updatedWords")
        if (updatedArr != null) {
            for (i in 0 until updatedArr.length()) {
                val obj = updatedArr.optJSONObject(i) ?: continue
                val idx = obj.optInt("index", -1)
                if (idx >= 0) updatedMap[idx] = obj
            }
        }

        val mergedWords = initial.words.map { w ->
            val patch = updatedMap[w.index]
            if (patch == null) {
                w
            } else {
                val newBase = patch.optString("baseForm", w.baseForm).ifBlank { w.baseForm }
                val newGrammar = patch.optString("grammarForm", w.grammarForm)
                    .ifBlank { w.grammarForm }
                    .replace("Phần trăm hiện tại", "Thì hiện tại (Preesens)", ignoreCase = true)
                val newUncertain = patch.optBoolean("uncertain", w.uncertain) ||
                    newBase.contains("Chưa chắc", ignoreCase = true) ||
                    newGrammar.contains("Chưa chắc", ignoreCase = true)
                w.copy(
                    baseForm = newBase,
                    wordType = patch.optString("wordType", w.wordType).ifBlank { w.wordType },
                    stem = patch.optString("stem", w.stem).ifBlank { w.stem },
                    endings = patch.optJSONArray("endings")?.toStringList() ?: w.endings,
                    grammarForm = newGrammar,
                    consonantGradation = patch.optString("consonantGradation", w.consonantGradation)
                        .ifBlank { w.consonantGradation },
                    causedByWord = patch.optString("causedByWord", w.causedByWord)
                        .ifBlank { w.causedByWord },
                    whyUsedHere = patch.optString("whyUsedHere", w.whyUsedHere)
                        .ifBlank { w.whyUsedHere },
                    uncertain = newUncertain
                )
            }
        }

        return initial.copy(
            words = mergedWords,
            verifiedBySecondPass = true,
            verificationNoteVi = noteVi,
            correctionsFromSecondPass = corrections,
            hasDoubt = hasDoubtFlag || mergedWords.any { it.uncertain }
        )
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return buildList {
            for (i in 0 until length()) {
                val s = optString(i, "").trim()
                if (s.isNotEmpty()) add(s)
            }
        }
    }

    companion object {
        fun serializeAnalysisForCache(analysis: DeepSentenceAnalysis): String {
            val root = JSONObject()
            root.put("naturalTranslationVi", analysis.naturalTranslationVi)
            root.put("verifiedBySecondPass", analysis.verifiedBySecondPass)
            root.put("verificationNoteVi", analysis.verificationNoteVi)
            root.put("hasDoubt", analysis.hasDoubt)
            root.put("modelUsedLabel", analysis.modelUsedLabel)

            val correctionsArr = JSONArray()
            analysis.correctionsFromSecondPass.forEach { correctionsArr.put(it) }
            root.put("correctionsFromSecondPass", correctionsArr)

            val structObj = JSONObject()
            structObj.put("sentenceType", analysis.structure.sentenceType)
            val clausesArr = JSONArray()
            analysis.structure.clauses.forEach { clausesArr.put(it) }
            structObj.put("clauses", clausesArr)
            structObj.put("subject", analysis.structure.subject)
            structObj.put("verbChain", analysis.structure.verbChain)
            structObj.put("obj", analysis.structure.obj)
            structObj.put("adverbials", analysis.structure.adverbials)
            root.put("structure", structObj)

            val wordsArr = JSONArray()
            analysis.words.forEach { w ->
                val wObj = JSONObject()
                wObj.put("index", w.index)
                wObj.put("wordInSentence", w.wordInSentence)
                wObj.put("baseForm", w.baseForm)
                wObj.put("wordType", w.wordType)
                wObj.put("stem", w.stem)
                val endArr = JSONArray()
                w.endings.forEach { endArr.put(it) }
                wObj.put("endings", endArr)
                wObj.put("grammarForm", w.grammarForm)
                wObj.put("consonantGradation", w.consonantGradation)
                wObj.put("causedByWord", w.causedByWord)
                wObj.put("whyUsedHere", w.whyUsedHere)
                wObj.put("similarExample", w.similarExample)
                wObj.put("vietnameseGloss", w.vietnameseGloss)
                wObj.put("uncertain", w.uncertain)
                wordsArr.put(wObj)
            }
            root.put("words", wordsArr)
            return root.toString()
        }

        fun parseCachedAnalysisJson(
            originalSentence: String,
            jsonString: String
        ): DeepSentenceAnalysis {
            val json = JSONObject(jsonString)
            val structObj = json.optJSONObject("structure")
            val clausesArr = structObj?.optJSONArray("clauses")
            val clauses = buildList {
                if (clausesArr != null) {
                    for (i in 0 until clausesArr.length()) {
                        val s = clausesArr.optString(i, "").trim()
                        if (s.isNotEmpty()) add(s)
                    }
                }
            }
            val structure = SentenceStructure(
                sentenceType = structObj?.optString("sentenceType", "").orEmpty(),
                clauses = clauses,
                subject = structObj?.optString("subject", "").orEmpty(),
                verbChain = structObj?.optString("verbChain", "").orEmpty(),
                obj = structObj?.optString("obj", "").orEmpty(),
                adverbials = structObj?.optString("adverbials", "").orEmpty()
            )
            val words = mutableListOf<DeepWordAnalysis>()
            val wordsArr = json.optJSONArray("words")
            if (wordsArr != null) {
                for (i in 0 until wordsArr.length()) {
                    val obj = wordsArr.optJSONObject(i) ?: continue
                    val endArr = obj.optJSONArray("endings")
                    val endings = buildList {
                        if (endArr != null) {
                            for (j in 0 until endArr.length()) {
                                val e = endArr.optString(j, "").trim()
                                if (e.isNotEmpty()) add(e)
                            }
                        }
                    }
                    words.add(
                        DeepWordAnalysis(
                            index = obj.optInt("index", i),
                            wordInSentence = obj.optString("wordInSentence", ""),
                            baseForm = obj.optString("baseForm", "Chưa chắc"),
                            wordType = obj.optString("wordType", ""),
                            stem = obj.optString("stem", ""),
                            endings = endings,
                            grammarForm = obj.optString("grammarForm", ""),
                            consonantGradation = obj.optString("consonantGradation", "Không"),
                            causedByWord = obj.optString("causedByWord", ""),
                            whyUsedHere = obj.optString("whyUsedHere", ""),
                            contrastiveMeaning = "",
                            similarExample = obj.optString("similarExample", ""),
                            vietnameseGloss = obj.optString("vietnameseGloss", ""),
                            uncertain = obj.optBoolean("uncertain", false)
                        )
                    )
                }
            }
            val corrArr = json.optJSONArray("correctionsFromSecondPass")
            val corrections = buildList {
                if (corrArr != null) {
                    for (i in 0 until corrArr.length()) {
                        val s = corrArr.optString(i, "").trim()
                        if (s.isNotEmpty()) add(s)
                    }
                }
            }
            val baseModelLabel = json.optString("modelUsedLabel", "Gemini 3.5 Flash-Lite")
            return DeepSentenceAnalysis(
                originalSentence = originalSentence,
                naturalTranslationVi = json.optString("naturalTranslationVi", ""),
                literalChunks = emptyList(),
                structure = structure,
                wordLinks = emptyList(),
                words = words,
                grammarPoints = emptyList(),
                verifiedBySecondPass = json.optBoolean("verifiedBySecondPass", false),
                verificationNoteVi = "⚡ Đã tải từ bộ nhớ dùng chung (0 lượt gọi AI).",
                correctionsFromSecondPass = corrections,
                hasDoubt = json.optBoolean("hasDoubt", words.any { it.uncertain }),
                modelUsedLabel = "$baseModelLabel · Bộ nhớ chung"
            )
        }
    }
}
