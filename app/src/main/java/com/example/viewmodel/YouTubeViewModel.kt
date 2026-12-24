package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LocalYouTubeCacheStore
import com.example.data.YouTubeLearningService
import com.example.model.CefrLevel
import com.example.model.WordQuickLookup
import com.example.model.YouTubeTranscriptCache
import com.example.model.YouTubeUrlParser
import com.example.util.FriendlyErrorMapper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val TAG_YT_VM = "YouTubeViewModel"

class YouTubeViewModel(
    private val youtubeService: YouTubeLearningService,
    private val cacheStore: LocalYouTubeCacheStore
) : ViewModel() {

    private val _urlInput = MutableStateFlow("")
    val urlInput: StateFlow<String> = _urlInput.asStateFlow()

    private val _cacheMap = MutableStateFlow<Map<String, YouTubeTranscriptCache>>(emptyMap())
    private val _activeVideoId = MutableStateFlow<String?>(null)

    val activeVideo: StateFlow<YouTubeTranscriptCache?> = combine(_cacheMap, _activeVideoId) { map, id ->
        if (id != null) map[id] else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), null)

    val cachedVideosList: StateFlow<List<YouTubeTranscriptCache>> = _cacheMap
        .map { map -> map.values.sortedByDescending { it.updatedAtMs } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val _isTranslatingChunk = MutableStateFlow(false)
    val isTranslatingChunk: StateFlow<Boolean> = _isTranslatingChunk.asStateFlow()

    private val _translatingChunkIndex = MutableStateFlow<Int?>(null)
    val translatingChunkIndex: StateFlow<Int?> = _translatingChunkIndex.asStateFlow()

    private val _ytError = MutableStateFlow<String?>(null)
    val ytError: StateFlow<String?> = _ytError.asStateFlow()

    private val _wordLookup = MutableStateFlow<WordQuickLookup?>(null)
    val wordLookup: StateFlow<WordQuickLookup?> = _wordLookup.asStateFlow()

    private val _isLookingUpWord = MutableStateFlow(false)
    val isLookingUpWord: StateFlow<Boolean> = _isLookingUpWord.asStateFlow()

    private val _wordLookupError = MutableStateFlow<String?>(null)
    val wordLookupError: StateFlow<String?> = _wordLookupError.asStateFlow()

    private var lastLookupArgs: Triple<String, String, String>? = null

    init {
        viewModelScope.launch {
            val loaded = withContext(Dispatchers.IO) { cacheStore.loadAll() }
            _cacheMap.value = loaded
            if (_activeVideoId.value == null && loaded.isNotEmpty()) {
                _activeVideoId.value = loaded.values.maxByOrNull { it.updatedAtMs }?.videoId
            }
        }
    }

    fun updateUrlInput(value: String) {
        _urlInput.value = value
        if (_ytError.value != null) _ytError.value = null
    }

    fun selectCachedVideo(videoId: String) {
        val cached = _cacheMap.value[videoId] ?: return
        _activeVideoId.value = videoId
        _urlInput.value = cached.videoUrl
        _ytError.value = null
    }

    fun deleteCachedVideo(videoId: String) {
        val nextMap = _cacheMap.value - videoId
        _cacheMap.value = nextMap
        if (_activeVideoId.value == videoId) {
            _activeVideoId.value = nextMap.values.maxByOrNull { it.updatedAtMs }?.videoId
        }
        viewModelScope.launch(Dispatchers.IO) {
            cacheStore.saveAll(nextMap)
        }
    }

    fun updateVideoDuration(videoId: String, durationSec: Int) {
        if (durationSec <= 0) return
        val existing = _cacheMap.value[videoId] ?: return
        if (existing.durationSec == durationSec) return
        val updated = existing.copy(durationSec = durationSec)
        val nextMap = _cacheMap.value + (videoId to updated)
        _cacheMap.value = nextMap
        viewModelScope.launch(Dispatchers.IO) {
            cacheStore.saveAll(nextMap)
        }
    }

    fun loadYouTubeUrl(onCachedHit: () -> Unit = {}) {
        val raw = _urlInput.value.trim()
        val videoId = YouTubeUrlParser.extractVideoId(raw)
        if (videoId == null) {
            _ytError.value = "Link YouTube chưa hợp lệ. Hãy dán link video công khai (youtube.com hoặc youtu.be)."
            return
        }
        val canonicalUrl = YouTubeUrlParser.canonicalWatchUrl(videoId)
        _ytError.value = null

        val existing = _cacheMap.value[videoId]
        if (existing != null && existing.segments.isNotEmpty()) {
            _activeVideoId.value = videoId
            onCachedHit()
            return
        }

        viewModelScope.launch {
            val title = youtubeService.fetchVideoTitle(canonicalUrl)
            val initialEntry = existing?.copy(title = title) ?: YouTubeTranscriptCache(
                videoId = videoId,
                videoUrl = canonicalUrl,
                title = title,
                updatedAtMs = System.currentTimeMillis()
            )
            val nextMap = _cacheMap.value + (videoId to initialEntry)
            _cacheMap.value = nextMap
            _activeVideoId.value = videoId
            withContext(Dispatchers.IO) { cacheStore.saveAll(nextMap) }

            // Automatically transcribe & translate first 5-minute chunk
            translateChunk(0)
        }
    }

    fun translateChunk(chunkIndex: Int) {
        val current = activeVideo.value ?: return
        if (_isTranslatingChunk.value) return
        if (chunkIndex in current.loadedChunkIndices) return

        viewModelScope.launch {
            _isTranslatingChunk.value = true
            _translatingChunkIndex.value = chunkIndex
            _ytError.value = null
            try {
                val (estDuration, newSegments) = youtubeService.transcribeAndTranslateChunk(
                    videoId = current.videoId,
                    canonicalWatchUrl = current.videoUrl,
                    chunkIndex = chunkIndex,
                    knownDurationSec = current.durationSec
                )
                val latest = _cacheMap.value[current.videoId] ?: current
                val mergedSegments = (latest.segments + newSegments)
                    .distinctBy { "${it.startSec.toInt()}_${it.finnish.lowercase()}" }
                    .sortedBy { it.startSec }

                val updatedDuration = maxOf(
                    latest.durationSec,
                    estDuration,
                    mergedSegments.maxOfOrNull { it.endSec.toInt() } ?: 0
                )

                val updatedCache = latest.copy(
                    durationSec = updatedDuration,
                    segments = mergedSegments,
                    loadedChunkIndices = latest.loadedChunkIndices + chunkIndex,
                    updatedAtMs = System.currentTimeMillis()
                )
                val nextMap = _cacheMap.value + (current.videoId to updatedCache)
                _cacheMap.value = nextMap
                withContext(Dispatchers.IO) {
                    cacheStore.saveAll(nextMap)
                }
                if (newSegments.isEmpty()) {
                    _ytError.value = "Không nhận diện được lời thoại tiếng Phần Lan trong đoạn này. Bấm Thử lại nếu cần."
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_YT_VM, "YouTube chunk $chunkIndex transcription failed", e)
                _ytError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    "Không lấy được phụ đề cho đoạn này. Kiểm tra video công khai rồi bấm Thử lại."
                )
            } finally {
                _isTranslatingChunk.value = false
                _translatingChunkIndex.value = null
            }
        }
    }

    fun lookupWord(word: String, sentenceFi: String, sentenceVi: String, level: CefrLevel) {
        lastLookupArgs = Triple(word, sentenceFi, sentenceVi)
        viewModelScope.launch {
            _isLookingUpWord.value = true
            _wordLookup.value = null
            _wordLookupError.value = null
            try {
                val result = youtubeService.lookupWordInContext(
                    word = word,
                    sentenceFi = sentenceFi,
                    sentenceVi = sentenceVi,
                    level = level
                )
                _wordLookup.value = result
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_YT_VM, "Word quick lookup failed", e)
                _wordLookupError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    "Không tra được từ này lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isLookingUpWord.value = false
            }
        }
    }

    fun retryLookupWord(level: CefrLevel) {
        val args = lastLookupArgs ?: return
        lookupWord(args.first, args.second, args.third, level)
    }

    fun dismissWordLookup() {
        _wordLookup.value = null
        _wordLookupError.value = null
        _isLookingUpWord.value = false
    }
}
