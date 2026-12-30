package com.example.data

import android.util.Log
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeout
import java.security.MessageDigest
import java.util.concurrent.ConcurrentHashMap

private const val TAG_SHARED_CACHE = "SharedAiCache"
private const val SHARED_CACHE_COLLECTION = "shared_ai_cache"
private const val MAX_CACHE_PAYLOAD_CHARS = 80_000
private const val CACHE_READ_TIMEOUT_MS = 3_500L
private const val CACHE_WRITE_TIMEOUT_MS = 4_000L

object SharedAiCacheKind {
    const val SENTENCE_ANALYSIS = "sentence_analysis"
    const val YOUTUBE_CHUNK = "youtube_chunk"
    const val WORD_LOOKUP = "word_lookup"
    const val LISTEN_DIALOGUE = "listen_dialogue"
    const val PRACTICE_DRILL = "practice_drill"
    const val READING_PASSAGE = "reading_passage"
    const val TRANSLATE_DRILL = "translate_drill"
    const val WRITING_PROMPT = "writing_prompt"
}

/**
 * Pure deterministic cache key generator (strictly matches Firestore isValidId regex ^[a-zA-Z0-9_\-]+$, <= 128 chars).
 */
object SharedAiCacheKey {
    private val WHITESPACE_REGEX = Regex("\\s+")
    private val SAFE_KIND_REGEX = Regex("[^a-zA-Z0-9_\\-]")
    private val VALID_LEVELS = setOf("A1", "A2", "B1", "B2", "ALL")

    fun normalizeText(raw: String): String =
        raw.trim().replace(WHITESPACE_REGEX, " ").lowercase()

    fun normalizeLevel(raw: String): String =
        raw.trim().uppercase().takeIf { it in VALID_LEVELS } ?: "ALL"

    fun build(kind: String, vararg parts: String): String {
        val safeKind = kind.replace(SAFE_KIND_REGEX, "_").take(32).ifBlank { "cache" }
        val canonical = buildString {
            append(safeKind)
            parts.forEach { part ->
                append('|')
                append(normalizeText(part))
            }
        }
        val digest = MessageDigest.getInstance("SHA-256").digest(canonical.toByteArray(Charsets.UTF_8))
        val hex = digest.joinToString("") { "%02x".format(it) }.take(40)
        return "${safeKind}_$hex"
    }

    fun forSentenceAnalysis(sentence: String, levelCode: String, deepVerified: Boolean): String =
        build(
            SharedAiCacheKind.SENTENCE_ANALYSIS,
            "v1",
            normalizeLevel(levelCode),
            if (deepVerified) "deep2" else "fast1",
            sentence
        )

    fun forYouTubeChunk(videoId: String, chunkIndex: Int): String =
        build(SharedAiCacheKind.YOUTUBE_CHUNK, "v1", videoId.trim(), chunkIndex.toString())

    fun forWordLookup(word: String, sentenceFi: String, levelCode: String): String =
        build(SharedAiCacheKind.WORD_LOOKUP, "v1", normalizeLevel(levelCode), word, sentenceFi)

    fun forListenDialogue(topicId: String, levelCode: String, slot: Int = 0): String =
        build(SharedAiCacheKind.LISTEN_DIALOGUE, "v1", normalizeLevel(levelCode), topicId, slot.toString())

    fun forPracticeDrill(categoryCode: String, modeCode: String, levelCode: String, slot: Int = 0): String =
        build(SharedAiCacheKind.PRACTICE_DRILL, "v1", normalizeLevel(levelCode), categoryCode, modeCode, slot.toString())

    fun forReadingPassage(topicId: String, levelCode: String, slot: Int = 0): String =
        build(SharedAiCacheKind.READING_PASSAGE, "v1", normalizeLevel(levelCode), topicId, slot.toString())

    fun forTranslateDrill(topicId: String, levelCode: String, slot: Int = 0): String =
        build(SharedAiCacheKind.TRANSLATE_DRILL, "v1", normalizeLevel(levelCode), topicId, slot.toString())

    fun forWritingPrompt(formatCode: String, topicId: String, levelCode: String, slot: Int = 0): String =
        build(SharedAiCacheKind.WRITING_PROMPT, "v1", normalizeLevel(levelCode), formatCode, topicId, slot.toString())
}

/**
 * Two-tier shared AI cache:
 * 1. L1 in-memory cache (0 ms, 0 Firestore reads, 0 Gemini calls)
 * 2. L2 Firestore `/shared_ai_cache/{cacheKey}` (shared across all signed-in learners, 0 Gemini calls)
 *
 * Always fail-soft: network/offline/permission races never block or fail the AI call.
 */
class SharedAiCacheRepository(
    private val db: FirebaseFirestore,
    private val currentUserId: String
) {
    private val memoryCache = ConcurrentHashMap<String, String>()

    private val _savedApiCallsCount = MutableStateFlow(0)
    val savedApiCallsCount: StateFlow<Int> = _savedApiCallsCount.asStateFlow()

    suspend fun getJson(cacheKey: String): String? {
        if (cacheKey.isBlank()) return null

        memoryCache[cacheKey]?.let { hit ->
            _savedApiCallsCount.update { it + 1 }
            return hit
        }

        if (currentUserId.isBlank()) return null

        return try {
            val snap = withTimeout(CACHE_READ_TIMEOUT_MS) {
                db.collection(SHARED_CACHE_COLLECTION).document(cacheKey).get().await()
            }
            if (snap.exists()) {
                val payload = snap.getString("payloadJson").orEmpty()
                if (payload.length >= 2) {
                    memoryCache[cacheKey] = payload
                    _savedApiCallsCount.update { it + 1 }
                    payload
                } else {
                    null
                }
            } else {
                null
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.d(TAG_SHARED_CACHE, "Shared cache read skipped for $cacheKey: ${e.message}")
            null
        }
    }

    suspend fun putJson(
        cacheKey: String,
        kind: String,
        levelCode: String,
        payloadJson: String
    ) {
        val trimmed = payloadJson.trim()
        if (cacheKey.isBlank() || trimmed.length !in 2..MAX_CACHE_PAYLOAD_CHARS) return

        memoryCache[cacheKey] = trimmed
        if (currentUserId.isBlank()) return

        val safeLevel = SharedAiCacheKey.normalizeLevel(levelCode)
        val payload = hashMapOf<String, Any>(
            "kind" to kind,
            "payloadJson" to trimmed,
            "levelCode" to safeLevel,
            "createdBy" to currentUserId,
            "createdAt" to FieldValue.serverTimestamp()
        )

        try {
            withTimeout(CACHE_WRITE_TIMEOUT_MS) {
                db.collection(SHARED_CACHE_COLLECTION)
                    .document(cacheKey)
                    .set(payload)
                    .await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // Expected if another learner populated the exact same immutable cacheKey first
            Log.d(TAG_SHARED_CACHE, "Shared cache write ignored for $cacheKey: ${e.message}")
        }
    }
}
