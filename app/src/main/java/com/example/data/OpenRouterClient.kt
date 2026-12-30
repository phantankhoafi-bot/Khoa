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

/**
 * Lightweight HTTPS client for OpenRouter Chat Completions API using the user's own API key (BYOK).
 * Never logs the API key. Supports strict JSON extraction (including markdown code-fence stripping)
 * and automatic retry on transient 429/502/503 blips.
 */
class OpenRouterClient(
    private val configProvider: () -> OpenRouterConfig
) {
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()

    fun currentConfig(): OpenRouterConfig = configProvider()

    fun isEnabledForArticleAnalysis(): Boolean = currentConfig().shouldUseForArticleAnalysis()

    fun isEnabledForOtherFeatures(): Boolean = currentConfig().shouldUseForOtherFeatures()

    fun shortModelLabel(): String = currentConfig().shortModelLabel

    /**
     * Calls OpenRouter requesting a JSON object response and validates/extracts clean JSON.
     */
    suspend fun completeJson(
        systemPrompt: String,
        userPrompt: String,
        maxTokens: Int = 4096,
        timeoutMs: Long = 50_000L
    ): String {
        val cfg = currentConfig()
        val key = cfg.sanitizedApiKey
        if (key.isEmpty()) {
            throw OpenRouterApiException(401, "Chưa nhập OpenRouter API key trong Cài đặt.")
        }

        val jsonGuardedSystem = buildString {
            appendLine(systemPrompt.trim())
            appendLine()
            append("QUAN TRỌNG: Chỉ trả về ĐÚNG 1 đối tượng JSON hợp lệ (raw JSON object), KHÔNG viết thêm chữ giải thích hay bọc trong ```json.")
        }

        val messages = listOf(
            "system" to jsonGuardedSystem,
            "user" to userPrompt
        )

        val rawText = try {
            executeChatCompletion(
                apiKey = key,
                modelId = cfg.effectiveModelId,
                messages = messages,
                maxTokens = maxTokens,
                preferJsonObject = true,
                timeoutMs = timeoutMs
            )
        } catch (e: OpenRouterApiException) {
            // Some open-weights / free models on OpenRouter reject response_format=json_object with HTTP 400
            if (e.httpCode == 400) {
                executeChatCompletion(
                    apiKey = key,
                    modelId = cfg.effectiveModelId,
                    messages = messages,
                    maxTokens = maxTokens,
                    preferJsonObject = false,
                    timeoutMs = timeoutMs
                )
            } else {
                throw e
            }
        }

        val extracted = extractJsonObject(rawText)
            ?: throw JSONException("OpenRouter không trả về JSON hợp lệ.")
        // Verify valid JSON structure before returning
        JSONObject(extracted)
        return extracted
    }

    /**
     * Calls OpenRouter for plain-text conversational chat (e.g., AI Coach).
     */
    suspend fun completeChat(
        systemPrompt: String,
        historyAndUser: List<Pair<String, String>>,
        maxTokens: Int = 2048,
        timeoutMs: Long = 45_000L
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
        return executeChatCompletion(
            apiKey = key,
            modelId = cfg.effectiveModelId,
            messages = messages,
            maxTokens = maxTokens,
            preferJsonObject = false,
            timeoutMs = timeoutMs
        )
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
            val reply = executeChatCompletion(
                apiKey = cleanKey,
                modelId = cleanModel,
                messages = listOf("user" to "Reply with exactly: OK"),
                maxTokens = 16,
                preferJsonObject = false,
                timeoutMs = 20_000L
            )
            val elapsedMs = System.currentTimeMillis() - startMs
            Result.success("Kết nối OpenRouter thành công (${cleanModel.substringAfter('/')}, ${elapsedMs}ms · \"${reply.take(24)}\").")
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
        preferJsonObject: Boolean,
        timeoutMs: Long
    ): String = withTimeout(timeoutMs) {
        withContext(Dispatchers.IO) {
            var lastError: Exception? = null
            for (attempt in 0..1) {
                try {
                    val bodyJson = JSONObject().apply {
                        put("model", modelId)
                        put("max_tokens", maxTokens)
                        put("temperature", 0.25)
                        if (preferJsonObject) {
                            put("response_format", JSONObject().put("type", "json_object"))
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
                            if (retryable && attempt == 0) {
                                lastError = ex
                            } else {
                                throw ex
                            }
                        } else {
                            val contentText = parseChoiceContent(respBody)
                            if (contentText.isNotBlank()) {
                                return@withContext contentText
                            }
                            throw OpenRouterApiException(502, "OpenRouter trả về nội dung trống. Hãy thử lại.")
                        }
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: OpenRouterApiException) {
                    if (attempt == 1 || e.httpCode !in setOf(429, 502, 503, 504)) {
                        throw e
                    }
                    lastError = e
                } catch (e: IOException) {
                    if (attempt == 1) throw e
                    lastError = e
                }
                delay(700L)
            }
            throw lastError ?: OpenRouterApiException(503, "Không kết nối được OpenRouter. Vui lòng thử lại.")
        }
    }

    companion object {
        private val CODE_FENCE_REGEX = Regex("^```(?:json)?\\s*([\\s\\S]*?)\\s*```$", RegexOption.IGNORE_CASE)

        fun extractJsonObject(raw: String): String? {
            val trimmed = raw.trim()
            if (trimmed.isEmpty()) return null

            val unfenced = CODE_FENCE_REGEX.matchEntire(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: trimmed
            if (unfenced.startsWith("{") && unfenced.endsWith("}")) {
                return unfenced
            }

            val firstBrace = unfenced.indexOf('{')
            val lastBrace = unfenced.lastIndexOf('}')
            if (firstBrace >= 0 && lastBrace > firstBrace) {
                return unfenced.substring(firstBrace, lastBrace + 1).trim()
            }
            return null
        }

        internal fun parseChoiceContent(responseBody: String): String {
            val root = JSONObject(responseBody)
            val choices = root.optJSONArray("choices") ?: return ""
            val first = choices.optJSONObject(0) ?: return ""
            val msg = first.optJSONObject("message") ?: return ""
            val rawContent = msg.opt("content") ?: return ""
            return when (rawContent) {
                is String -> rawContent.trim()
                is JSONArray -> buildString {
                    for (i in 0 until rawContent.length()) {
                        val part = rawContent.optJSONObject(i) ?: continue
                        append(part.optString("text", ""))
                    }
                }.trim()
                else -> rawContent.toString().trim()
            }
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
