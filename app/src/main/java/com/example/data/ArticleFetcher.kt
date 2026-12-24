package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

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

                val title = titleRegex.find(html)?.groupValues?.getOrNull(1)
                    ?.let { cleanHtmlText(it) }
                    ?.substringBefore(" | ")
                    ?.trim()
                    .orEmpty()

                val cleanedHtml = scriptStyleRegex.replace(html, " ")
                val scopeHtml = articleTagRegex.find(cleanedHtml)?.groupValues?.getOrNull(1)
                    ?: mainTagRegex.find(cleanedHtml)?.groupValues?.getOrNull(1)
                    ?: cleanedHtml

                val paragraphs = paragraphRegex.findAll(scopeHtml)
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

                if (paragraphs.isEmpty()) {
                    return@withContext Result.failure(
                        IllegalStateException("Không tách được đoạn văn tiếng Phần Lan từ link này (trang có thể tải bằng JavaScript hoặc khóa trả phí). Bạn hãy copy nội dung bài báo rồi dán vào ô bên dưới nhé!")
                    )
                }

                val body = paragraphs.joinToString("\n\n")
                Result.success(FetchedArticle(url = normalized, title = title, bodyText = body))
            }
        } catch (_: Exception) {
            Result.failure(
                IllegalStateException(
                    "Không thể kết nối lấy bài viết (mạng yếu hoặc trang chặn tải tự động). Bạn hãy copy và dán trực tiếp đoạn văn tiếng Phần Lan vào ô bên dưới."
                )
            )
        }
    }

    private fun normalizeUrl(raw: String): String? {
        val trimmed = raw.trim()
        if (trimmed.isBlank()) return null
        val withScheme = when {
            trimmed.startsWith("https://", ignoreCase = true) -> trimmed
            trimmed.startsWith("http://", ignoreCase = true) -> trimmed
            "." in trimmed && !trimmed.contains(" ") -> "https://$trimmed"
            else -> return null
        }
        return withScheme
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
