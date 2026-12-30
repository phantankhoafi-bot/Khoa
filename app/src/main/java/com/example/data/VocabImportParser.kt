package com.example.data

import android.content.Context
import android.net.Uri
import java.io.BufferedReader
import java.io.InputStreamReader

data class RawVocabImportEntry(
    val finnish: String,
    val vietnameseHint: String = ""
)

data class EnrichedWordDraft(
    val finnish: String,
    val vietnamese: String,
    val wordType: String = "",
    val keyForms: String = "",
    val spokenForm: String = "",
    val exampleSentence: String = "",
    val notes: String = ""
)

data class VocabImportUiState(
    val isImporting: Boolean = false,
    val progressText: String = "",
    val errorMessage: String? = null
)

/**
 * Parses user-typed word lists or imported `.txt` files (plain lines, comma/semicolon lists,
 * AnkiDroid tab-separated lines, or `word - meaning` / `word: meaning` pairs).
 */
object VocabImportParser {
    const val MAX_IMPORT_WORDS = 100
    private const val MAX_TXT_BYTES = 256 * 1024 // 256 KB safety cap

    private val LEADING_BULLET_REGEX = Regex("^(?:\\d+[.)]|[-•*▪▫])\\s+")
    private val HTML_TAG_REGEX = Regex("<[^>]+>")
    private val PAIR_SEPARATOR_REGEX = Regex("\\s+(?:[-–—=:]|->|→)\\s+|:\\s+")

    fun parse(rawText: String, maxWords: Int = MAX_IMPORT_WORDS): List<RawVocabImportEntry> {
        val cleaned = rawText.removePrefix("\uFEFF").trim()
        if (cleaned.isEmpty()) return emptyList()

        val seen = LinkedHashSet<String>()
        val results = mutableListOf<RawVocabImportEntry>()

        val rawLines = cleaned.lines()
        for (rawLine in rawLines) {
            if (results.size >= maxWords) break
            val trimmed = rawLine.trim()
            if (trimmed.isEmpty() || trimmed.startsWith("#")) continue

            val noBullet = LEADING_BULLET_REGEX.replace(trimmed, "").trim()
            if (noBullet.isEmpty()) continue

            // Case 1: Tab-separated (AnkiDroid / spreadsheet .txt)
            if ('\t' in noBullet) {
                val parts = noBullet.split('\t')
                val fi = parts.getOrNull(0).orEmpty().trim()
                val backRaw = parts.getOrNull(1).orEmpty()
                    .replace("<br>", " · ", ignoreCase = true)
                    .replace(HTML_TAG_REGEX, " ")
                    .replace(Regex("\\s+"), " ")
                    .trim()
                addEntry(fi, backRaw.take(120), seen, results, maxWords)
                continue
            }

            // Case 2: Explicit pair separator like `talo - ngôi nhà` or `kirja: sách`
            val sepMatch = PAIR_SEPARATOR_REGEX.find(noBullet)
            if (sepMatch != null) {
                val fi = noBullet.substring(0, sepMatch.range.first).trim()
                val hint = noBullet.substring(sepMatch.range.last + 1).trim()
                if (fi.isNotEmpty() && ',' !in fi && ';' !in fi) {
                    addEntry(fi, hint.take(120), seen, results, maxWords)
                    continue
                }
            }

            // Case 3: Comma or semicolon separated Finnish words on the same line
            if (',' in noBullet || ';' in noBullet) {
                noBullet.split(',', ';').forEach { token ->
                    val cleanedToken = LEADING_BULLET_REGEX.replace(token.trim(), "").trim()
                    addEntry(cleanedToken, "", seen, results, maxWords)
                }
                continue
            }

            // Case 4: Single Finnish word or short phrase per line
            addEntry(noBullet, "", seen, results, maxWords)
        }

        return results
    }

    private fun addEntry(
        rawFinnish: String,
        hint: String,
        seen: MutableSet<String>,
        out: MutableList<RawVocabImportEntry>,
        maxWords: Int
    ) {
        if (out.size >= maxWords) return
        val fi = rawFinnish
            .trim()
            .trim('"', '\'', '“', '”', '.', ',', ';')
            .replace(Regex("\\s+"), " ")
        if (fi.isEmpty() || fi.length > 80) return
        val norm = fi.lowercase()
        if (seen.add(norm)) {
            out.add(RawVocabImportEntry(finnish = fi, vietnameseHint = hint))
        }
    }

    /**
     * Reads a UTF-8 `.txt` document chosen via Android SAF (`OpenDocument`) with a 256 KB safety cap.
     */
    fun readTextFromUri(context: Context, uri: Uri): Result<String> = runCatching {
        context.contentResolver.openInputStream(uri)?.use { stream ->
            val bytes = ByteArray(MAX_TXT_BYTES + 1)
            var totalRead = 0
            while (totalRead < bytes.size) {
                val read = stream.read(bytes, totalRead, bytes.size - totalRead)
                if (read <= 0) break
                totalRead += read
            }
            if (totalRead == 0) {
                error("File .txt đang trống.")
            }
            val effectiveLength = minOf(totalRead, MAX_TXT_BYTES)
            BufferedReader(InputStreamReader(bytes.inputStream(0, effectiveLength), Charsets.UTF_8)).use {
                it.readText()
            }
        } ?: error("Không đọc được file đã chọn.")
    }
}
