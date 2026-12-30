package com.example.data

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

private const val OPENROUTER_ENDPOINT = "https://openrouter.ai/api/v1/chat/completions"
private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

class OpenRouterApiException(
    val httpCode: Int,
    override val message: String
) : IOException(message)

internal data class OpenRouterChoiceResult(
    val content: String,
    val finishReason: String
)

/**
 * Lightweight HTTPS client for OpenRouter Chat Completions API using the user's own API key (BYOK).
 * Never logs the API key. Supports:
 * - Reasoning token suppression (`reasoning.effort = minimal` / `enabled = false` with 400 fallback)
 * - `<think>...</think>` stripping, balanced-brace JSON extraction, and trailing-comma repair
 * - Automatic retry on transient HTTP blips (429/502/503/504) AND on truncated/malformed JSON
 */
class OpenRouterClient(
    private val configProvider: () -> OpenRouterConfig
) {
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(25, TimeUnit.SECONDS)
        .readTimeout(90, TimeUnit.SECONDS)
        .writeTimeout(25, TimeUnit.SECONDS)
        .build()

    fun currentConfig(): OpenRouterConfig = configProvider()

    fun isEnabledForArticleAnalysis(): Boolean = currentConfig().shouldUseForArticleAnalysis()

    fun isEnabledForOtherFeatures(): Boolean = currentConfig().shouldUseForOtherFeatures()

    fun shortModelLabel(): String = currentConfig().shortModelLabel

    /**
     * Calls OpenRouter requesting a JSON object response, validates/repairs clean JSON,
     * and automatically retries once with stricter compact-JSON instructions & higher token budget
     * if the first output was truncated (`finish_reason == "length"`) or malformed.
     */
    suspend fun completeJson(
        systemPrompt: String,
        userPrompt: String,
        maxTokens: Int = 6144,
        timeoutMs: Long = 70_000L
    ): String {
        val cfg = currentConfig()
        val key = cfg.sanitizedApiKey
        if (key.isEmpty()) {
            throw OpenRouterApiException(401, "Chưa nhập OpenRouter API key trong Cài đặt.")
        }

        var lastParseError: Exception? = null

        for (jsonAttempt in 0..1) {
            val isRetry = jsonAttempt > 0
            val attemptMaxTokens = if (isRetry) maxOf(maxTokens, 8192) else maxTokens
            val attemptTemp = if (isRetry) 0.1 else 0.2

            val jsonGuardedSystem = buildString {
                appendLine(systemPrompt.trim())
                appendLine()
                append("QUAN TRỌNG: Chỉ trả về ĐÚNG 1 đối tượng JSON hợp lệ (raw JSON object), KHÔNG viết <think>, KHÔNG viết chữ giải thích, KHÔNG bọc ```json, KHÔNG để dấu phẩy thừa cuối mảng/object.")
                if (isRetry) {
                    append(" Giữ mọi giá trị thật NGẮN GỌN để JSON hoàn chỉnh 100% và đóng đủ ngoặc }.")
                }
            }

            val messages = listOf(
                "system" to jsonGuardedSystem,
                "user" to userPrompt
            )

            val choice = try {
                executeChatCompletion(
                    apiKey = key,
                    modelId = cfg.effectiveModelId,
                    messages = messages,
                    maxTokens = attemptMaxTokens,
                    temperature = attemptTemp,
                    preferJsonObject = true,
                    suppressReasoning = true,
                    timeoutMs = timeoutMs
                )
            } catch (e: OpenRouterApiException) {
                // Some open-weights / reasoning models reject response_format or reasoning flags with HTTP 400
                if (e.httpCode == 400) {
                    executeChatCompletion(
                        apiKey = key,
                        modelId = cfg.effectiveModelId,
                        messages = messages,
                        maxTokens = attemptMaxTokens,
                        temperature = attemptTemp,
                        preferJsonObject = false,
                        suppressReasoning = false,
                        timeoutMs = timeoutMs
                    )
                } else {
                    throw e
                }
            }

            val extracted = extractJsonObject(choice.content)
            if (extracted != null) {
                try {
                    JSONObject(extracted)
                    return extracted
                } catch (e: JSONException) {
                    lastParseError = e
                }
            } else {
                lastParseError = JSONException(
                    if (choice.finishReason.equals("length", ignoreCase = true)) {
                        "Phản hồi OpenRouter bị cắt ngang do quá dài."
                    } else {
                        "OpenRouter không trả về JSON hợp lệ."
                    }
                )
            }

            if (jsonAttempt == 0) {
                delay(650L)
            }
        }

        throw lastParseError ?: JSONException("OpenRouter trả về JSON chưa trọn vẹn.")
    }

    /**
     * Calls OpenRouter for plain-text conversational chat (e.g., AI Coach).
     */
    suspend fun completeChat(
        systemPrompt: String,
        historyAndUser: List<Pair<String, String>>,
        maxTokens: Int = 2048,
        timeoutMs: Long = 50_000L
    ): String {
        val cfg = currentConfig()
        val key = cfg.sanitizedApiKey
        if (key.isEmpty()) {
            throw OpenRouterApiException(401, "Chưa nhập OpenRouter API key trong Cài đặt.")
        }
        val messages = buildList {
            if (systemPrompt.isNotBlank()) add("system" to systemPrompt)
            addAll(historyAndUser)
        }
        val choice = executeChatCompletion(
            apiKey = key,
            modelId = cfg.effectiveModelId,
            messages = messages,
            maxTokens = maxTokens,
            temperature = 0.35,
            preferJsonObject = false,
            suppressReasoning = false,
            timeoutMs = timeoutMs
        )
        return stripThinkBlocks(choice.content).ifBlank { choice.content }
    }

    /**
     * Verifies user-supplied OpenRouter API key & model ID with a minimal ping request.
     */
    suspend fun testConnection(apiKey: String, modelId: String): Result<String> {
        val cleanKey = OpenRouterConfig.sanitizeHeaderToken(apiKey)
        val cleanModel = modelId.trim().ifBlank { DEFAULT_OPENROUTER_MODEL }
        if (cleanKey.isEmpty()) {
            return Result.failure(OpenRouterApiException(401, "Vui lòng dán OpenRouter API key trước khi kiểm tra."))
        }
        val startMs = System.currentTimeMillis()
        return try {
            val choice = executeChatCompletion(
                apiKey = cleanKey,
                modelId = cleanModel,
                messages = listOf("user" to "Reply with exactly: OK"),
                maxTokens = 32,
                temperature = 0.0,
                preferJsonObject = false,
                suppressReasoning = false,
                timeoutMs = 22_000L
            )
            val elapsedMs = System.currentTimeMillis() - startMs
            val preview = stripThinkBlocks(choice.content).ifBlank { "OK" }.take(24)
            Result.success("Kết nối OpenRouter thành công (${cleanModel.substringAfter('/')}, ${elapsedMs}ms · \"$preview\").")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private suspend fun executeChatCompletion(
        apiKey: String,
        modelId: String,
        messages: List<Pair<String, String>>,
        maxTokens: Int,
        temperature: Double,
        preferJsonObject: Boolean,
        suppressReasoning: Boolean,
        timeoutMs: Long
    ): OpenRouterChoiceResult = withTimeout(timeoutMs) {
        withContext(Dispatchers.IO) {
            var lastError: Exception? = null
            for (attempt in 0..2) {
                try {
                    val bodyJson = JSONObject().apply {
                        put("model", modelId)
                        put("max_tokens", maxTokens)
                        put("temperature", temperature)
                        if (preferJsonObject) {
                            put("response_format", JSONObject().put("type", "json_object"))
                        }
                        if (suppressReasoning) {
                            // OpenRouter unified reasoning parameter: keep reasoning out of content & minimal
                            put(
                                "reasoning",
                                JSONObject()
                                    .put("exclude", true)
                                    .put("effort", "minimal")
                            )
                        }
                        val msgArr = JSONArray()
                        messages.forEach { (role, content) ->
                            msgArr.put(
                                JSONObject()
                                    .put("role", role)
                                    .put("content", content)
                            )
                        }
                        put("messages", msgArr)
                    }

                    val request = Request.Builder()
                        .url(OPENROUTER_ENDPOINT)
                        .header("Authorization", "Bearer $apiKey")
                        .header("HTTP-Referer", "https://suomipro.app")
                        .header("X-Title", "SUOMI PRO")
                        .header("Content-Type", "application/json")
                        .post(bodyJson.toString().toRequestBody(JSON_MEDIA_TYPE))
                        .build()

                    httpClient.newCall(request).execute().use { response ->
                        val respBody = response.body?.string().orEmpty()
                        if (!response.isSuccessful) {
                            val code = response.code
                            val providerMsg = extractProviderError(respBody)
                            val retryable = code == 429 || code == 502 || code == 503 || code == 504
                            val ex = OpenRouterApiException(code, mapHttpErrorToVi(code, modelId, providerMsg))
                            if (retryable && attempt < 2) {
                                lastError = ex
                            } else {
                                throw ex
                            }
                        } else {
                            val parsed = parseChoiceResult(respBody)
                            if (parsed.content.isNotBlank()) {
                                return@withContext parsed
                            }
                            // Some reasoning models exhaust max_tokens inside reasoning and emit empty content
                            val emptyErr = if (parsed.finishReason.equals("length", ignoreCase = true)) {
                                JSONException("Model dùng hết token suy nghĩ trước khi xuất JSON.")
                            } else {
                                OpenRouterApiException(502, "OpenRouter trả về nội dung trống. Hãy thử lại.")
                            }
                            if (attempt < 2) {
                                lastError = emptyErr
                            } else {
                                throw emptyErr
                            }
                        }
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: OpenRouterApiException) {
                    if (attempt >= 2 || e.httpCode !in setOf(429, 502, 503, 504)) {
                        throw e
                    }
                    lastError = e
                } catch (e: IOException) {
                    if (attempt >= 2) throw e
                    lastError = e
                }
                // Progressive backoff: 900ms -> 2000ms for 429/5xx stability
                val backoffMs = if (attempt == 0) 900L else 2000L
                delay(backoffMs)
            }
            throw lastError ?: OpenRouterApiException(503, "Không kết nối được OpenRouter. Vui lòng thử lại.")
        }
    }

    companion object {
        private val THINK_BLOCK_REGEX = Regex("<think>[\\s\\S]*?</think>", RegexOption.IGNORE_CASE)
        private val UNCLOSED_THINK_REGEX = Regex("<think>[\\s\\S]*$", RegexOption.IGNORE_CASE)
        private val CODE_FENCE_REGEX = Regex("```(?:json)?\\s*([\\s\\S]*?)\\s*```", RegexOption.IGNORE_CASE)
        private val TRAILING_COMMA_REGEX = Regex(",\\s*([}\\]])")

        fun stripThinkBlocks(raw: String): String {
            if (!raw.contains("<think>", ignoreCase = true)) return raw.trim()
            val withoutClosed = THINK_BLOCK_REGEX.replace(raw, "")
            val withoutUnclosed = UNCLOSED_THINK_REGEX.replace(withoutClosed, "")
            return withoutUnclosed.trim()
        }

        /**
         * Extracts the first valid balanced JSON object from raw model output:
         * 1) Strips `<think>...</think>` reasoning blocks (Qwen3/4, DeepSeek-R1, etc.)
         * 2) Unwraps markdown ```json ... ``` fences if present
         * 3) Uses a quote-aware balanced-brace scanner so stray `{`/`}` in text won't corrupt extraction
         * 4) Repairs trailing commas before `}` or `]`
         */
        fun extractJsonObject(raw: String): String? {
            val cleaned = stripThinkBlocks(raw)
            if (cleaned.isEmpty()) return null

            val candidatePool = buildList {
                CODE_FENCE_REGEX.findAll(cleaned).forEach { match ->
                    val inside = match.groupValues.getOrNull(1)?.trim().orEmpty()
                    if (inside.isNotEmpty()) add(inside)
                }
                add(cleaned)
            }

            for (candidate in candidatePool) {
                val balanced = findFirstBalancedJsonObject(candidate) ?: continue
                val repaired = repairMinorJsonQuirks(balanced)
                if (isValidJsonObject(repaired)) return repaired
            }

            // Last-resort fallback: outer braces with repair
            val firstBrace = cleaned.indexOf('{')
            val lastBrace = cleaned.lastIndexOf('}')
            if (firstBrace >= 0 && lastBrace > firstBrace) {
                val sliced = repairMinorJsonQuirks(cleaned.substring(firstBrace, lastBrace + 1).trim())
                if (isValidJsonObject(sliced)) return sliced
            }
            return null
        }

        private fun findFirstBalancedJsonObject(text: String): String? {
            var start = -1
            var depth = 0
            var inString = false
            var escaped = false

            for (i in text.indices) {
                val c = text[i]
                if (inString) {
                    if (escaped) {
                        escaped = false
                    } else if (c == '\\') {
                        escaped = true
                    } else if (c == '"') {
                        inString = false
                    }
                    continue
                }
                when (c) {
                    '"' -> if (start >= 0) inString = true
                    '{' -> {
                        if (depth == 0) start = i
                        depth++
                    }
                    '}' -> {
                        if (depth > 0) {
                            depth--
                            if (depth == 0 && start >= 0) {
                                return text.substring(start, i + 1).trim()
                            }
                        }
                    }
                }
            }
            return null
        }

        internal fun repairMinorJsonQuirks(jsonCandidate: String): String {
            // Remove BOM if present and fix trailing commas like `{"a": 1,}` or `[1, 2,]`
            val noBom = jsonCandidate.removePrefix("\uFEFF").trim()
            return TRAILING_COMMA_REGEX.replace(noBom, "$1")
        }

        private fun isValidJsonObject(candidate: String): Boolean =
            runCatching { JSONObject(candidate); true }.getOrDefault(false)

        internal fun parseChoiceContent(responseBody: String): String =
            parseChoiceResult(responseBody).content

        internal fun parseChoiceResult(responseBody: String): OpenRouterChoiceResult {
            val root = JSONObject(responseBody)
            val choices = root.optJSONArray("choices") ?: return OpenRouterChoiceResult("", "")
            val first = choices.optJSONObject(0) ?: return OpenRouterChoiceResult("", "")
            val finishReason = first.optString("finish_reason", "").trim()
            val msg = first.optJSONObject("message") ?: return OpenRouterChoiceResult("", finishReason)
            val rawContent = msg.opt("content")
            val text = when (rawContent) {
                null, JSONObject.NULL -> ""
                is String -> rawContent.trim()
                is JSONArray -> buildString {
                    for (i in 0 until rawContent.length()) {
                        val part = rawContent.optJSONObject(i) ?: continue
                        val type = part.optString("type", "")
                        if (type.equals("reasoning", ignoreCase = true) || type.equals("thinking", ignoreCase = true)) {
                            continue
                        }
                        append(part.optString("text", ""))
                    }
                }.trim()
                else -> rawContent.toString().trim()
            }
            return OpenRouterChoiceResult(content = text, finishReason = finishReason)
        }

        private fun extractProviderError(responseBody: String): String {
            return runCatching {
                val root = JSONObject(responseBody)
                val errObj = root.optJSONObject("error")
                errObj?.optString("message", "").orEmpty().trim()
            }.getOrDefault("")
        }

        private fun mapHttpErrorToVi(code: Int, modelId: String, providerDetail: String): String {
            val detailSuffix = if (providerDetail.isNotBlank()) " (${providerDetail.take(90)})" else ""
            return when (code) {
                401 -> "OpenRouter: API key không hợp lệ hoặc đã thu hồi (401). Kiểm tra lại key trong Cài đặt."
                402 -> "OpenRouter: Tài khoản đã hết credit/số dư (402). Nạp thêm hoặc đổi sang model :free."
                403 -> "OpenRouter: Key không có quyền dùng model '$modelId' (403)$detailSuffix."
                404 -> "OpenRouter: Không tìm thấy model '$modelId' (404). Kiểm tra lại tên model trong Cài đặt."
                429 -> "OpenRouter đang giới hạn tốc độ tạm thời (429). Chờ vài giây rồi bấm Thử lại."
                400 -> "OpenRouter từ chối yêu cầu (400)$detailSuffix."
                else -> "OpenRouter tạm lỗi (HTTP $code)$detailSuffix. Hãy bấm Thử lại."
            }
        }
    }
}
