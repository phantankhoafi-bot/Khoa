package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.URI
import java.util.concurrent.TimeUnit

private const val TAG_ARTICLE_FETCH = "ArticleFetcher"
private const val ARTICLE_GEMINI_MODEL = "gemini-3.5-flash-lite"
private const val ARTICLE_GEMINI_TIMEOUT_MS = 22_000L

data class FetchedArticle(
    val url: String,
    val title: String,
    val bodyText: String
)

object ArticleFetcher {
    private val client = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    private val scriptStyleRegex = Regex(
        "<(script|style|noscript|svg|nav|header|footer|aside|iframe)[^>]*>[\\s\\S]*?</\\1>",
        RegexOption.IGNORE_CASE
    )
    private val titleRegex = Regex("<title[^>]*>([\\s\\S]*?)</title>", RegexOption.IGNORE_CASE)
    private val articleTagRegex = Regex("<article[^>]*>([\\s\\S]*?)</article>", RegexOption.IGNORE_CASE)
    private val mainTagRegex = Regex("<main[^>]*>([\\s\\S]*?)</main>", RegexOption.IGNORE_CASE)
    private val paragraphRegex = Regex("<(p|h1|h2|h3)[^>]*>([\\s\\S]*?)</\\1>", RegexOption.IGNORE_CASE)
    private val htmlTagRegex = Regex("<[^>]+>")
    private val multiSpaceRegex = Regex("[ \\t\\r\\f]+")
    private val urlExtractRegex = Regex("(?:https?://)?(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}(?:/[^\\s\"'<>]*)?")

    private val articleExtractSchema: Schema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Exact Finnish headline/title of the news article."),
            "paragraphs" to Schema.array(
                items = Schema.string(description = "One clean Finnish body paragraph verbatim from the article."),
                description = "Ordered clean Finnish article body paragraphs (exclude navigation, cookies, ads, photo captions, related links, and author boilerplate)."
            )
        )
    )

    private val geminiArticleCleaner by lazy {
        Firebase.ai.generativeModel(
            modelName = ARTICLE_GEMINI_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = articleExtractSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = content {
                text(
                    """
                    Bạn là bộ lọc bài báo tiếng Phần Lan cho người học ngôn ngữ.
                    Nhiệm vụ: từ văn bản thô trích xuất từ trang web báo chí Phần Lan (Yle, Selkouutiset, HS, Iltalehti...),
                    hãy trích ĐÚNG NGUYÊN VĂN tiêu đề (title) và các đoạn nội dung chính của bài báo (paragraphs) bằng tiếng Phần Lan.
                    QUY TẮC:
                    - KHÔNG dịch, KHÔNG tóm tắt, KHÔNG viết lại câu tiếng Phần Lan — giữ nguyên văn từng câu để người học mổ xẻ.
                    - Loại bỏ toàn bộ rác web: menu, cookie/eväste, quảng cáo, chú thích ảnh (Kuva:), bài liên quan (Lue lisää), bình luận.
                    """.trimIndent()
                )
            }
        )
    }

    suspend fun fetchFromUrl(rawUrl: String): Result<FetchedArticle> = withContext(Dispatchers.IO) {
        val normalized = normalizeUrl(rawUrl)
            ?: return@withContext Result.failure(
                IllegalArgumentException("Link bài báo không hợp lệ. Hãy nhập link bắt đầu bằng https:// hoặc dán trực tiếp nội dung bài báo.")
            )
        try {
            val request = Request.Builder()
                .url(normalized)
                .header(
                    "User-Agent",
                    "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36"
                )
                .header("Accept-Language", "fi-FI,fi;q=0.9,en;q=0.8")
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext Result.failure(
                        IllegalStateException(
                            "Không tải được bài báo (mã HTTP ${response.code}). Trang có thể yêu cầu đăng nhập hoặc chặn tải tự động — bạn hãy copy & dán nội dung bài báo vào ô bên dưới nhé."
                        )
                    )
                }
                val html = response.body?.string().orEmpty()
                if (html.isBlank()) {
                    return@withContext Result.failure(
                        IllegalStateException("Trang trả về nội dung trống. Vui lòng copy & dán văn bản tiếng Phần Lan trực tiếp.")
                    )
                }

                val htmlTitle = titleRegex.find(html)?.groupValues?.getOrNull(1)
                    ?.let { cleanHtmlText(it) }
                    ?.substringBefore(" | ")
                    ?.trim()
                    .orEmpty()

                val cleanedHtml = scriptStyleRegex.replace(html, " ")
                val scopeHtml = articleTagRegex.find(cleanedHtml)?.groupValues?.getOrNull(1)
                    ?: mainTagRegex.find(cleanedHtml)?.groupValues?.getOrNull(1)
                    ?: cleanedHtml

                val regexParagraphs = paragraphRegex.findAll(scopeHtml)
                    .map { cleanHtmlText(it.groupValues[2]) }
                    .filter { p ->
                        p.length >= 25 &&
                            !p.contains("eväste", ignoreCase = true) &&
                            !p.contains("cookie", ignoreCase = true) &&
                            !p.startsWith("Kuva:", ignoreCase = true) &&
                            !p.startsWith("Lue lisää", ignoreCase = true)
                    }
                    .distinct()
                    .take(45)
                    .toList()

                val rawTextForGemini = if (regexParagraphs.isNotEmpty()) {
                    regexParagraphs.joinToString("\n\n").take(14_000)
                } else {
                    cleanHtmlText(scopeHtml).take(14_000)
                }

                // Use Gemini (Firebase AI Logic) to cleanly isolate real Finnish article headline & body paragraphs
                val geminiCleaned = extractArticleWithGemini(
                    url = normalized,
                    fallbackTitle = htmlTitle,
                    rawPageText = rawTextForGemini
                )
                if (geminiCleaned != null && geminiCleaned.bodyText.isNotBlank()) {
                    return@withContext Result.success(geminiCleaned)
                }

                if (regexParagraphs.isEmpty()) {
                    return@withContext Result.failure(
                        IllegalStateException("Không tách được đoạn văn tiếng Phần Lan từ link này (trang có thể tải bằng JavaScript hoặc khóa trả phí). Bạn hãy copy nội dung bài báo rồi dán vào ô bên dưới nhé!")
                    )
                }

                val body = regexParagraphs.joinToString("\n\n")
                Result.success(FetchedArticle(url = normalized, title = htmlTitle, bodyText = body))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            Result.failure(
                IllegalStateException(
                    "Không thể kết nối lấy bài viết (mạng yếu hoặc trang chặn tải tự động). Bạn hãy copy và dán trực tiếp đoạn văn tiếng Phần Lan vào ô bên dưới."
                )
            )
        }
    }

    private suspend fun extractArticleWithGemini(
        url: String,
        fallbackTitle: String,
        rawPageText: String
    ): FetchedArticle? {
        if (rawPageText.length < 40) return null
        return try {
            val prompt = """
                URL: $url
                Tiêu đề gợi ý: "$fallbackTitle"

                Nội dung thô từ trang web:
                $rawPageText

                Trích NGUYÊN VĂN tiêu đề và từng đoạn thân bài tiếng Phần Lan sạch (bỏ rác điều hướng, cookie, quảng cáo, bài liên quan).
            """.trimIndent()

            val jsonStr = withTimeout(ARTICLE_GEMINI_TIMEOUT_MS) {
                val sb = StringBuilder()
                geminiArticleCleaner.generateContentStream(prompt).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                sb.toString()
            }
            if (jsonStr.isBlank()) return null

            val json = JSONObject(jsonStr)
            val title = json.optString("title", fallbackTitle).trim().ifBlank { fallbackTitle }
            val arr = json.optJSONArray("paragraphs") ?: return null
            val paragraphs = buildList {
                for (i in 0 until arr.length()) {
                    val p = arr.optString(i, "").trim()
                    if (p.length >= 15) add(p)
                }
            }
            if (paragraphs.isEmpty()) return null
            FetchedArticle(
                url = url,
                title = title,
                bodyText = paragraphs.joinToString("\n\n")
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.d(TAG_ARTICLE_FETCH, "Gemini article cleaner fallback to direct HTML parse: ${e.message}")
            null
        }
    }

    internal fun normalizeUrl(raw: String): String? {
        val trimmed = raw.trim()
        if (trimmed.isBlank()) return null
        val extracted = urlExtractRegex.find(trimmed)?.value?.trimEnd('.', ',', ';', ')', ']', '"', '\'')
            ?: return null
        val withScheme = when {
            extracted.startsWith("https://", ignoreCase = true) -> extracted
            extracted.startsWith("http://", ignoreCase = true) -> extracted
            else -> "https://$extracted"
        }
        val uri = runCatching { URI(withScheme) }.getOrNull() ?: return null
        val scheme = uri.scheme?.lowercase() ?: return null
        if (scheme != "http" && scheme != "https") return null
        val host = uri.host?.lowercase() ?: return null
        if (isPrivateOrLocalHost(host)) return null
        return withScheme
    }

    private fun isPrivateOrLocalHost(host: String): Boolean {
        if (host == "localhost" || host.endsWith(".local") || host == "::1") return true
        if (host.startsWith("127.") || host.startsWith("10.") || host.startsWith("192.168.") || host.startsWith("169.254.") || host == "0.0.0.0") {
            return true
        }
        if (host.startsWith("172.")) {
            val secondOctet = host.split('.').getOrNull(1)?.toIntOrNull()
            if (secondOctet != null && secondOctet in 16..31) return true
        }
        return false
    }

    private fun cleanHtmlText(fragment: String): String {
        val withoutTags = htmlTagRegex.replace(fragment, " ")
        val decoded = withoutTags
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&apos;", "'")
            .replace("&ndash;", "–")
            .replace("&mdash;", "—")
            .replace("&auml;", "ä")
            .replace("&Auml;", "Ä")
            .replace("&ouml;", "ö")
            .replace("&Ouml;", "Ö")
            .replace("&aring;", "å")
            .replace("&Aring;", "Å")
            .replace(Regex("&#(\\d+);")) { m ->
                m.groupValues[1].toIntOrNull()?.toChar()?.toString() ?: ""
            }
        return multiSpaceRegex.replace(decoded, " ").trim()
    }
}

/**
 * Splits Finnish text into clean individual sentences without breaking on decimals/times
 * (e.g. "kello 11.55", "20.5.", abbreviations like "esim.", "mm.", "n.", "klo.").
 */
fun splitFinnishSentences(rawText: String): List<String> {
    val cleaned = rawText
        .replace("\r\n", "\n")
        .replace('\r', '\n')
        .trim()
    if (cleaned.isBlank()) return emptyList()

    val abbreviations = setOf("esim.", "mm.", "ym.", "jne.", "klo.", "n.", "vrt.", "ks.", "ml.", "v.", "s.")
    val results = mutableListOf<String>()

    val paragraphs = cleaned.split(Regex("\\n+"))
    for (para in paragraphs) {
        val trimmedPara = para.trim()
        if (trimmedPara.isEmpty()) continue

        val current = StringBuilder()
        val tokens = trimmedPara.split(Regex("\\s+"))
        for (i in tokens.indices) {
            val token = tokens[i]
            if (current.isNotEmpty()) current.append(' ')
            current.append(token)

            val endsWithSentencePunct = token.endsWith(".") || token.endsWith("!") || token.endsWith("?") ||
                token.endsWith(".\"") || token.endsWith("?”") || token.endsWith("!”") || token.endsWith(".”")

            val lowerToken = token.lowercase().trimEnd('"', '”', ')', ']')
            val isAbbrev = lowerToken in abbreviations
            // Ordinal date/number like "15." or time like "11.55" followed by lowercase word
            val isNumericDot = Regex("^\\d+\\.$").matches(lowerToken)
            val nextToken = tokens.getOrNull(i + 1)
            val nextStartsUpper = nextToken?.firstOrNull { it.isLetter() }?.isUpperCase() == true

            val shouldSplit = when {
                !endsWithSentencePunct -> false
                isAbbrev -> false
                isNumericDot && !nextStartsUpper -> false
                else -> nextToken == null || nextStartsUpper || token.endsWith("!") || token.endsWith("?")
            }

            if (shouldSplit) {
                val sentence = current.toString().trim()
                if (sentence.isNotEmpty()) results.add(sentence)
                current.clear()
            }
        }
        val tail = current.toString().trim()
        if (tail.isNotEmpty()) results.add(tail)
    }

    return results
}
