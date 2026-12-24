package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.WordQuickLookup
import com.example.model.YOUTUBE_CHUNK_SECONDS
import com.example.model.YouTubeSubtitleSegment
import com.example.model.YouTubeTranscriptCache
import com.example.model.formatTimestampSec
import com.example.ui.components.VoxelAmethyst
import com.example.ui.components.VoxelBlockCard
import com.example.ui.components.VoxelDiamond
import com.example.ui.components.VoxelGold
import com.example.ui.components.VoxelGrassDark
import com.example.ui.components.VoxelGrassGreen
import com.example.ui.components.YouTubeIframePlayer
import com.example.ui.components.YouTubePlayerController
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager
import kotlin.math.abs

private val PLAYBACK_SPEEDS = listOf(0.5f, 0.75f, 1.0f, 1.25f, 1.5f)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun YouTubeStudyScreen(
    urlInput: String,
    activeVideo: YouTubeTranscriptCache?,
    cachedVideos: List<YouTubeTranscriptCache>,
    isTranslatingChunk: Boolean,
    translatingChunkIndex: Int?,
    ytError: String?,
    wordLookup: WordQuickLookup?,
    isLookingUpWord: Boolean,
    wordLookupError: String?,
    savedFinnishSet: Set<String>,
    onUrlInputChange: (String) -> Unit,
    onLoadYouTubeUrl: () -> Unit,
    onSelectCachedVideo: (String) -> Unit,
    onDeleteCachedVideo: (String) -> Unit,
    onUpdateVideoDuration: (String, Int) -> Unit,
    onTranslateChunk: (Int) -> Unit,
    onLookupWord: (String, String, String) -> Unit,
    onRetryLookupWord: () -> Unit,
    onDismissWordLookup: () -> Unit,
    onSaveLookupWord: (WordQuickLookup) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val ttsManager = remember(context) { FinnishTtsManager(context) }
    DisposableEffect(ttsManager) {
        onDispose { ttsManager.shutdown() }
    }

    val playerController = remember { YouTubePlayerController() }
    val listState = rememberLazyListState()

    var currentTimeSec by remember(activeVideo?.videoId) { mutableDoubleStateOf(0.0) }
    var isPlaying by remember(activeVideo?.videoId) { mutableStateOf(false) }
    var playbackRate by remember { mutableFloatStateOf(1.0f) }
    var timeOffsetSec by remember(activeVideo?.videoId) { mutableDoubleStateOf(0.0) }
    var loopSegmentId by remember(activeVideo?.videoId) { mutableStateOf<String?>(null) }
    var playerError by remember(activeVideo?.videoId) { mutableStateOf<String?>(null) }

    val segments = activeVideo?.segments.orEmpty()
    val effectiveTime = currentTimeSec - timeOffsetSec

    val activeSegmentIndex = remember(segments, effectiveTime) {
        segments.indexOfFirst { effectiveTime >= it.startSec - 0.15 && effectiveTime <= it.endSec + 0.15 }
    }

    // Handle sentence loop seamlessly while video plays
    LaunchedEffect(currentTimeSec, loopSegmentId, timeOffsetSec, isPlaying) {
        val targetId = loopSegmentId ?: return@LaunchedEffect
        val seg = segments.firstOrNull { it.id == targetId } ?: return@LaunchedEffect
        val endBoundary = (seg.endSec + timeOffsetSec).coerceAtLeast(0.5)
        if (isPlaying && currentTimeSec >= endBoundary) {
            playerController.seekTo((seg.startSec + timeOffsetSec).coerceAtLeast(0.0), autoPlay = true)
        }
    }

    // Auto-scroll smoothly to active subtitle when playing
    LaunchedEffect(activeSegmentIndex, isPlaying) {
        if (isPlaying && activeSegmentIndex >= 0) {
            listState.animateScrollToItem(activeSegmentIndex)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // --- Compact YouTube Link Input Card ---
            VoxelBlockCard(accentColor = VoxelDiamond) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = urlInput,
                        onValueChange = onUrlInputChange,
                        placeholder = { Text("Dán link YouTube công khai...") },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = SuomiCyanPrimary,
                            unfocusedBorderColor = SuomiBorder
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("youtube_url_input")
                    )
                    Button(
                        onClick = onLoadYouTubeUrl,
                        enabled = urlInput.isNotBlank() && !isTranslatingChunk,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                        modifier = Modifier
                            .height(52.dp)
                            .testTag("youtube_load_button")
                    ) {
                        if (isTranslatingChunk && activeVideo == null) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Text(
                                text = "Mở",
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }

                // Cached video history chips (zero API re-call!)
                if (cachedVideos.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(cachedVideos, key = { it.videoId }) { item ->
                            val isCurrent = activeVideo?.videoId == item.videoId
                            Surface(
                                onClick = { onSelectCachedVideo(item.videoId) },
                                shape = RoundedCornerShape(8.dp),
                                color = if (isCurrent) SuomiVioletAi.copy(alpha = 0.28f) else SuomiSurfaceInput,
                                border = BorderStroke(
                                    1.dp,
                                    if (isCurrent) VoxelAmethyst else SuomiBorder
                                ),
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.History,
                                        contentDescription = null,
                                        tint = VoxelDiamond,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "${item.title} (${item.segments.size} câu)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.widthIn(max = 175.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // --- Error Banner (Short Vietnamese + Retry) ---
            val combinedError = ytError ?: playerError
            if (combinedError != null) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = combinedError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                playerError = null
                                val retryIdx = translatingChunkIndex ?: activeVideo?.nextUnloadedChunkIndex() ?: 0
                                if (activeVideo != null) {
                                    onTranslateChunk(retryIdx)
                                } else {
                                    onLoadYouTubeUrl()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("youtube_error_retry_button")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Thử lại", style = MaterialTheme.typography.labelSmall, color = Color.White)
                        }
                    }
                }
            }

            // --- Empty Welcome State when no video loaded yet ---
            if (activeVideo == null) {
                VoxelBlockCard(accentColor = VoxelGrassGreen) {
                    Text(
                        text = "🎧 Học nghe qua video YouTube tiếng Phần Lan",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = VoxelGrassGreen
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "• Dán bất kỳ link YouTube công khai nào (Yle, vlog, phỏng vấn, bài học tiếng Phần Lan).\n" +
                            "• Gemini nghe trực tiếp video theo từng đoạn 5 phút, tạo phụ đề Phần–Việt chuẩn ngữ cảnh.\n" +
                            "• Chạm câu để tua, bật lặp câu, chỉnh tốc độ, bù lệch thời gian và chạm từng từ để lưu Anki.\n" +
                            "• Video đã dịch tự lưu trên máy, xem lại không gọi API nữa.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE2E8F0)
                    )
                }
            } else {
                // --- Official YouTube IFrame Player ---
                YouTubeIframePlayer(
                    videoId = activeVideo.videoId,
                    controller = playerController,
                    onDurationReady = { dur -> onUpdateVideoDuration(activeVideo.videoId, dur) },
                    onTimeUpdate = { sec -> currentTimeSec = sec },
                    onPlayingChanged = { playing -> isPlaying = playing },
                    onError = { msg -> playerError = msg }
                )

                // --- Compact Playback + Sync + Loop Controls Bar ---
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiSurfaceCard,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = activeVideo.title,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = { onDeleteCachedVideo(activeVideo.videoId) },
                                modifier = Modifier.testTag("youtube_delete_cache_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Xoá video đã lưu",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Speed selector button
                            Surface(
                                onClick = {
                                    val idx = PLAYBACK_SPEEDS.indexOf(playbackRate)
                                    val next = PLAYBACK_SPEEDS[(idx + 1) % PLAYBACK_SPEEDS.size]
                                    playbackRate = next
                                    playerController.setPlaybackRate(next)
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = SuomiSurfaceElevated,
                                border = BorderStroke(1.dp, VoxelDiamond.copy(alpha = 0.6f)),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("youtube_speed_button")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Filled.Speed, contentDescription = null, tint = VoxelDiamond, modifier = Modifier.size(15.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${playbackRate}x",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }

                            // Sentence loop toggle
                            val isLooping = loopSegmentId != null
                            Surface(
                                onClick = {
                                    loopSegmentId = if (isLooping) {
                                        null
                                    } else {
                                        val target = segments.getOrNull(activeSegmentIndex) ?: segments.firstOrNull()
                                        if (target != null) {
                                            playerController.seekTo((target.startSec + timeOffsetSec).coerceAtLeast(0.0))
                                            target.id
                                        } else null
                                    }
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = if (isLooping) VoxelGrassDark else SuomiSurfaceElevated,
                                border = BorderStroke(1.dp, if (isLooping) VoxelGrassGreen else SuomiBorder),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("youtube_loop_toggle_button")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (isLooping) Icons.Filled.RepeatOne else Icons.Filled.Repeat,
                                        contentDescription = null,
                                        tint = if (isLooping) VoxelGrassGreen else Color.White,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (isLooping) "Đang lặp" else "Lặp câu",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.weight(1f))

                            // Time offset sync controls (-0.5s / reset / +0.5s)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Surface(
                                    onClick = { timeOffsetSec = ((timeOffsetSec - 0.5) * 10).toInt() / 10.0 },
                                    shape = RoundedCornerShape(6.dp),
                                    color = SuomiSurfaceElevated,
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Text(
                                        text = "-0.5s",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = VoxelGold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
                                    )
                                }
                                Surface(
                                    onClick = { timeOffsetSec = 0.0 },
                                    shape = RoundedCornerShape(6.dp),
                                    color = SuomiSurfaceInput,
                                    border = BorderStroke(1.dp, SuomiBorder),
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Filled.Tune, contentDescription = null, tint = VoxelDiamond, modifier = Modifier.size(12.dp))
                                        Spacer(modifier = Modifier.width(3.dp))
                                        val offsetStr = if (abs(timeOffsetSec) < 0.05) "0s"
                                        else if (timeOffsetSec > 0) "+%.1fs".format(timeOffsetSec)
                                        else "%.1fs".format(timeOffsetSec)
                                        Text(
                                            text = offsetStr,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White
                                        )
                                    }
                                }
                                Surface(
                                    onClick = { timeOffsetSec = ((timeOffsetSec + 0.5) * 10).toInt() / 10.0 },
                                    shape = RoundedCornerShape(6.dp),
                                    color = SuomiSurfaceElevated,
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Text(
                                        text = "+0.5s",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = VoxelGold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        // --- 5-Minute Chunk Loader Strip ---
                        val totalChunks = activeVideo.totalChunks()
                        val nextChunk = activeVideo.nextUnloadedChunkIndex()
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "📄 Đã dịch ${activeVideo.loadedChunkIndices.size}/$totalChunks đoạn (mỗi đoạn 5 phút) · ${segments.size} câu",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuomiTealBright,
                                modifier = Modifier.weight(1f)
                            )
                            if (nextChunk != null) {
                                val cStart = formatTimestampSec((nextChunk * YOUTUBE_CHUNK_SECONDS).toDouble())
                                val cEnd = formatTimestampSec(((nextChunk + 1) * YOUTUBE_CHUNK_SECONDS).toDouble())
                                Button(
                                    onClick = { onTranslateChunk(nextChunk) },
                                    enabled = !isTranslatingChunk,
                                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    modifier = Modifier.testTag("youtube_translate_next_chunk_button")
                                ) {
                                    if (isTranslatingChunk) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(14.dp),
                                            strokeWidth = 2.dp,
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Đang dịch...", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                    } else {
                                        Icon(Icons.Filled.ClosedCaption, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = if (activeVideo.loadedChunkIndices.isEmpty()) "Dịch $cStart–$cEnd"
                                            else "Dịch tiếp $cStart–$cEnd",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // --- Bilingual Interactive Subtitles List ---
                if (segments.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SuomiSurfaceCard,
                        border = BorderStroke(1.dp, SuomiBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (isTranslatingChunk) {
                                CircularProgressIndicator(color = SuomiCyanPrimary)
                                Text(
                                    text = "Gemini đang nghe video và tạo phụ đề song ngữ Phần–Việt (đoạn 5 phút đầu)...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE2E8F0)
                                )
                            } else {
                                Text(
                                    text = "Chưa có phụ đề cho video này. Bấm nút bên dưới để Gemini lấy phụ đề Phần–Việt.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFCBD5E1)
                                )
                                Button(
                                    onClick = { onTranslateChunk(0) },
                                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi)
                                ) {
                                    Text("Lấy phụ đề đoạn 00:00–05:00", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 84.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(segments, key = { it.id }) { seg ->
                            val isActive = segments.getOrNull(activeSegmentIndex)?.id == seg.id
                            val isLoopTarget = loopSegmentId == seg.id
                            SubtitleLineCard(
                                segment = seg,
                                isActive = isActive,
                                isLoopTarget = isLoopTarget,
                                savedFinnishSet = savedFinnishSet,
                                onSeekClick = {
                                    playerController.seekTo((seg.startSec + timeOffsetSec).coerceAtLeast(0.0), autoPlay = true)
                                },
                                onToggleLoopThis = {
                                    loopSegmentId = if (isLoopTarget) {
                                        null
                                    } else {
                                        playerController.seekTo((seg.startSec + timeOffsetSec).coerceAtLeast(0.0), autoPlay = true)
                                        seg.id
                                    }
                                },
                                onWordTap = { token ->
                                    playerController.pause()
                                    onLookupWord(token, seg.finnish, seg.vietnamese)
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // --- Instant Tap-a-Word Grammar & Anki Save Sheet ---
    if (isLookingUpWord || wordLookup != null || wordLookupError != null) {
        ModalBottomSheet(
            onDismissRequest = onDismissWordLookup,
            containerColor = SuomiSurfaceCard
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                when {
                    isLookingUpWord -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.padding(vertical = 16.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(22.dp), color = SuomiCyanPrimary)
                            Text("Đang tra dạng gốc & biến cách...", color = Color.White)
                        }
                    }

                    wordLookupError != null -> {
                        Text(
                            text = wordLookupError,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(
                            onClick = onRetryLookupWord,
                            colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Thử lại", color = Color.White)
                        }
                    }

                    wordLookup != null -> {
                        val isSaved = wordLookup.baseForm.trim().lowercase() in savedFinnishSet ||
                            wordLookup.wordInContext.trim().lowercase() in savedFinnishSet

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = wordLookup.wordInContext,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Gốc: ${wordLookup.baseForm} · ${wordLookup.wordType}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = VoxelDiamond
                                )
                            }
                            IconButton(
                                onClick = {
                                    if (!ttsManager.speak(wordLookup.baseForm, slow = false)) {
                                        onShowMessage("Thiết bị chưa tải gói giọng đọc tiếng Phần Lan (fi-FI).")
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Nghe phát âm ${wordLookup.baseForm}",
                                    tint = VoxelDiamond
                                )
                            }
                        }

                        if (wordLookup.grammarForm.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = SuomiSurfaceInput,
                                border = BorderStroke(1.dp, VoxelGold.copy(alpha = 0.6f))
                            ) {
                                Text(
                                    text = "📌 ${wordLookup.grammarForm}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = VoxelGold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }

                        Text(
                            text = "🇻🇳 ${wordLookup.vietnameseMeaning}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = VoxelGrassGreen
                        )

                        if (wordLookup.noteVi.isNotBlank()) {
                            Text(
                                text = "💡 ${wordLookup.noteVi}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFE2E8F0)
                            )
                        }

                        Button(
                            onClick = { onSaveLookupWord(wordLookup) },
                            enabled = !isSaved,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSaved) VoxelGrassDark else SuomiCyanPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("youtube_save_word_anki_button")
                        ) {
                            Icon(
                                imageVector = if (isSaved) Icons.Filled.BookmarkAdded else Icons.Filled.BookmarkAdd,
                                contentDescription = null,
                                tint = if (isSaved) Color.White else MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isSaved) "Đã có trong Rương từ / Anki" else "Lưu vào Rương từ / Anki",
                                fontWeight = FontWeight.Bold,
                                color = if (isSaved) Color.White else MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SubtitleLineCard(
    segment: YouTubeSubtitleSegment,
    isActive: Boolean,
    isLoopTarget: Boolean,
    savedFinnishSet: Set<String>,
    onSeekClick: () -> Unit,
    onToggleLoopThis: () -> Unit,
    onWordTap: (String) -> Unit
) {
    val tokens = remember(segment.finnish) {
        segment.finnish.split(Regex("\\s+")).filter { it.isNotBlank() }
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = when {
            isActive -> Color(0xFF1E486E)
            else -> SuomiSurfaceCard
        },
        border = BorderStroke(
            width = if (isActive || isLoopTarget) 1.8.dp else 1.dp,
            color = when {
                isLoopTarget -> VoxelGrassGreen
                isActive -> SuomiCyanPrimary
                else -> SuomiBorder
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSeekClick() }
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    onClick = onSeekClick,
                    shape = RoundedCornerShape(6.dp),
                    color = if (isActive) SuomiCyanPrimary else SuomiSurfaceInput,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = "Tua tới câu này",
                            tint = if (isActive) MaterialTheme.colorScheme.onPrimary else VoxelDiamond,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "${formatTimestampSec(segment.startSec)}–${formatTimestampSec(segment.endSec)}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isActive) MaterialTheme.colorScheme.onPrimary else VoxelDiamond
                        )
                    }
                }
                IconButton(onClick = onToggleLoopThis) {
                    Icon(
                        imageVector = if (isLoopTarget) Icons.Filled.RepeatOne else Icons.Filled.Repeat,
                        contentDescription = "Lặp lại câu này",
                        tint = if (isLoopTarget) VoxelGrassGreen else Color(0xFF94A3B8),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Individually tappable Finnish words for instant base-form / grammar / Anki lookup
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                tokens.forEach { rawToken ->
                    val cleaned = rawToken.trim { !it.isLetterOrDigit() && it != '-' }.lowercase()
                    val isUnclear = rawToken.contains("[không", ignoreCase = true) || rawToken.contains("rõ]", ignoreCase = true)
                    val isSaved = cleaned.isNotEmpty() && cleaned in savedFinnishSet
                    Surface(
                        onClick = { if (!isUnclear && cleaned.isNotEmpty()) onWordTap(rawToken) },
                        shape = RoundedCornerShape(6.dp),
                        color = when {
                            isSaved -> VoxelGrassDark.copy(alpha = 0.65f)
                            isActive -> Color(0xFF153857)
                            else -> SuomiSurfaceInput
                        },
                        border = if (isSaved) BorderStroke(1.dp, VoxelGrassGreen) else null
                    ) {
                        Text(
                            text = rawToken,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Text(
                text = segment.vietnamese,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFE2E8F0)
            )
        }
    }
}
