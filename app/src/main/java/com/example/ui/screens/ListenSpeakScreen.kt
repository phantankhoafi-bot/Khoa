package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.DialogueLine
import com.example.model.ListenTopic
import com.example.model.ListeningDialogueLesson
import com.example.model.ListeningQuestion
import com.example.model.SpeakingEvaluation
import com.example.ui.components.VoxelBlockCard
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiRoseContainer
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager
import java.io.File

private enum class ListenSpeakSubTab(val label: String, val tag: String) {
    DIALOGUE_SPEAK("🗣️ Hội thoại & Nói", "ls_subtab_dialogue"),
    YOUTUBE("📺 YouTube", "ls_subtab_youtube")
}

/**
 * Clean 2-sub-tab hub inside Nghe/Nói combining Phase 3 (A2-B2 Dialogues + Speaking Coach)
 * and Phase 2 (YouTube Bilingual Subtitle Studio).
 */
@Composable
fun ListenSpeakHubScreen(
    dialogueContent: @Composable () -> Unit,
    youtubeContent: @Composable () -> Unit
) {
    var activeSubTab by rememberSaveable { mutableStateOf(ListenSpeakSubTab.DIALOGUE_SPEAK) }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            color = SuomiSurfaceCard,
            border = BorderStroke(1.dp, SuomiBorder.copy(alpha = 0.6f)),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ListenSpeakSubTab.entries.forEach { tab ->
                    val selected = activeSubTab == tab
                    Surface(
                        onClick = { activeSubTab = tab },
                        shape = RoundedCornerShape(10.dp),
                        color = if (selected) SuomiCyanPrimary.copy(alpha = 0.22f) else Color.Transparent,
                        border = if (selected) BorderStroke(1.dp, SuomiTealBright) else null,
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag(tab.tag)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = if (selected) SuomiTealBright else Color(0xFFCBD5E1),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        when (activeSubTab) {
            ListenSpeakSubTab.DIALOGUE_SPEAK -> dialogueContent()
            ListenSpeakSubTab.YOUTUBE -> youtubeContent()
        }
    }
}

@Composable
fun ListenSpeakScreen(
    selectedLevelCode: String,
    selectedTopic: ListenTopic,
    customTopic: String,
    lessons: List<ListeningDialogueLesson>,
    activeLesson: ListeningDialogueLesson?,
    isGeneratingLesson: Boolean,
    lessonError: String?,
    selectedAnswers: Map<String, Int>,
    speakingTargetFi: String,
    speakingTargetVi: String,
    lastRecordedFile: File?,
    lastRecognizedText: String,
    isEvaluatingSpeech: Boolean,
    speakingEvaluation: SpeakingEvaluation?,
    speakingError: String?,
    onSelectLevel: (String) -> Unit,
    onSelectTopic: (ListenTopic) -> Unit,
    onCustomTopicChange: (String) -> Unit,
    onGenerateLesson: () -> Unit,
    onSelectLesson: (ListeningDialogueLesson) -> Unit,
    onDeleteLesson: (String) -> Unit,
    onSelectAnswer: (String, Int) -> Unit,
    onResetQuiz: () -> Unit,
    onSetSpeakingTarget: (String, String) -> Unit,
    onEvaluateAudioFile: (File) -> Unit,
    onLivePartialSpeech: (String) -> Unit,
    onEvaluateRecognizedSpeech: (String) -> Unit,
    onSpeechCaptureError: (String) -> Unit,
    onRetryEvaluation: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val tts = remember(context) { FinnishTtsManager(context) }

    var usePuhekieli by rememberSaveable { mutableStateOf(true) }
    var blindListenMode by rememberSaveable { mutableStateOf(false) }
    var slowPlayback by rememberSaveable { mutableStateOf(false) }
    var isPlayingAll by remember { mutableStateOf(false) }
    var playingLineIndex by remember { mutableIntStateOf(-1) }

    DisposableEffect(Unit) {
        onDispose { tts.shutdown() }
    }

    fun speakLine(text: String, slow: Boolean) {
        isPlayingAll = false
        playingLineIndex = -1
        if (!tts.speak(text, slow = slow)) {
            onShowMessage("Máy chưa có giọng đọc tiếng Phần Lan (fi-FI). Vào Cài đặt Android → Chuyển văn bản thành giọng nói để tải.")
        }
    }

    fun togglePlayAll(lesson: ListeningDialogueLesson) {
        if (isPlayingAll) {
            tts.stop()
            isPlayingAll = false
            playingLineIndex = -1
            return
        }
        val texts = lesson.lines.map { if (usePuhekieli) it.puhekieli else it.kirjakieli }
        val ok = tts.speakSequence(
            lines = texts,
            slow = slowPlayback,
            onLineStart = { idx -> playingLineIndex = idx },
            onFinished = {
                isPlayingAll = false
                playingLineIndex = -1
            }
        )
        if (ok) {
            isPlayingAll = true
        } else {
            onShowMessage("Máy chưa có gói giọng đọc tiếng Phần Lan (fi-FI).")
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Generator Card (Level A2-B2 + Everyday Topics + Custom Situation)
        item {
            VoxelBlockCard(accentColor = SuomiCyanPrimary) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🎧 Hội thoại đời sống A2–B2",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("A1", "A2", "B1", "B2").forEach { lvl ->
                            val selected = selectedLevelCode == lvl
                            Surface(
                                onClick = { onSelectLevel(lvl) },
                                shape = RoundedCornerShape(999.dp),
                                color = if (selected) SuomiEmerald else SuomiSurfaceElevated,
                                border = BorderStroke(
                                    1.dp,
                                    if (selected) SuomiEmerald else SuomiBorder
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("ls_level_$lvl")
                            ) {
                                Text(
                                    text = lvl,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (selected) Color(0xFF06251C) else Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(ListenTopic.entries) { topic ->
                        val selected = selectedTopic == topic && customTopic.isBlank()
                        FilterChip(
                            selected = selected,
                            onClick = {
                                onCustomTopicChange("")
                                onSelectTopic(topic)
                            },
                            label = {
                                Text(
                                    text = "${topic.emoji} ${topic.titleVi}",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SuomiCyanPrimary.copy(alpha = 0.25f),
                                selectedLabelColor = SuomiTealBright,
                                containerColor = SuomiSurfaceElevated,
                                labelColor = Color(0xFFCBD5E1)
                            ),
                            modifier = Modifier.testTag("ls_topic_${topic.id}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = customTopic,
                    onValueChange = onCustomTopicChange,
                    placeholder = {
                        Text(
                            text = "Hoặc nhập tình huống riêng (vd: Đổi lịch khám, Mua vé tàu VR...)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SuomiCyanPrimary,
                        unfocusedBorderColor = SuomiBorder,
                        focusedContainerColor = SuomiSurfaceInput,
                        unfocusedContainerColor = SuomiSurfaceInput,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ls_custom_topic_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        tts.stop()
                        isPlayingAll = false
                        playingLineIndex = -1
                        onGenerateLesson()
                    },
                    enabled = !isGeneratingLesson,
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ls_generate_button")
                ) {
                    if (isGeneratingLesson) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = Color(0xFF042430)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Đang tạo hội thoại $selectedLevelCode...",
                            color = Color(0xFF042430),
                            fontWeight = FontWeight.ExtraBold
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFF042430),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Tạo hội thoại $selectedLevelCode + Câu hỏi nghe hiểu",
                            color = Color(0xFF042430),
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                if (!lessonError.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SuomiRoseContainer,
                        border = BorderStroke(1.dp, SuomiRose.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = lessonError,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFFE4E6)
                            )
                            Button(
                                onClick = onGenerateLesson,
                                colors = ButtonDefaults.buttonColors(containerColor = SuomiRose),
                                modifier = Modifier.testTag("ls_retry_generate_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Thử lại", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Saved recent lessons strip
                if (lessons.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "📚 Bài đã tạo gần đây (lưu trên máy):",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(lessons, key = { it.id }) { item ->
                            val isCurrent = activeLesson?.id == item.id
                            Surface(
                                onClick = {
                                    tts.stop()
                                    isPlayingAll = false
                                    playingLineIndex = -1
                                    onSelectLesson(item)
                                },
                                shape = RoundedCornerShape(10.dp),
                                color = if (isCurrent) SuomiEmeraldContainer else SuomiSurfaceElevated,
                                border = BorderStroke(
                                    1.dp,
                                    if (isCurrent) SuomiEmerald else SuomiBorder
                                ),
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Row(
                                    modifier = Modifier.padding(start = 10.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "[${item.levelCode}] ${item.titleVi}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    IconButton(
                                        onClick = { onDeleteLesson(item.id) }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Delete,
                                            contentDescription = "Xóa bài ${item.titleVi}",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 2. Active Dialogue Card
        if (activeLesson != null) {
            item {
                VoxelBlockCard(accentColor = SuomiTealBright) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = activeLesson.titleFi,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Text(
                                text = activeLesson.titleVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = SuomiTealBright
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = SuomiEmeraldContainer,
                            border = BorderStroke(1.dp, SuomiEmerald)
                        ) {
                            Text(
                                text = activeLesson.levelCode,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = SuomiEmerald,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    if (activeLesson.contextVi.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = activeLesson.contextVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Playback & Display Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { togglePlayAll(activeLesson) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isPlayingAll) SuomiRose else SuomiEmerald
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("ls_play_all_button")
                        ) {
                            Icon(
                                imageVector = if (isPlayingAll) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                                contentDescription = null,
                                tint = if (isPlayingAll) Color.White else Color(0xFF06251C),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isPlayingAll) "Dừng" else "Phát cả bài",
                                color = if (isPlayingAll) Color.White else Color(0xFF06251C),
                                fontWeight = FontWeight.ExtraBold
                            )
                        }

                        FilterChip(
                            selected = slowPlayback,
                            onClick = { slowPlayback = !slowPlayback },
                            label = { Text("0.7x") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.SlowMotionVideo,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            modifier = Modifier.testTag("ls_slow_toggle")
                        )

                        FilterChip(
                            selected = blindListenMode,
                            onClick = { blindListenMode = !blindListenMode },
                            label = { Text(if (blindListenMode) "Hiện chữ" else "Ẩn chữ") },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (blindListenMode) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            modifier = Modifier.testTag("ls_blind_listen_toggle")
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Puhekieli vs Kirjakieli toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = usePuhekieli,
                            onClick = { usePuhekieli = true },
                            label = { Text("🗣️ Khẩu ngữ (Puhekieli)") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SuomiEmeraldContainer,
                                selectedLabelColor = SuomiEmerald
                            ),
                            modifier = Modifier.testTag("ls_mode_puhekieli")
                        )
                        FilterChip(
                            selected = !usePuhekieli,
                            onClick = { usePuhekieli = false },
                            label = { Text("📖 Văn viết (Kirjakieli)") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SuomiCyanPrimary.copy(alpha = 0.22f),
                                selectedLabelColor = SuomiCyanPrimary
                            ),
                            modifier = Modifier.testTag("ls_mode_kirjakieli")
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Dialogue turns
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        activeLesson.lines.forEachIndexed { idx, line ->
                            DialogueTurnCard(
                                index = idx,
                                line = line,
                                usePuhekieli = usePuhekieli,
                                blindListenMode = blindListenMode,
                                isHighlighted = playingLineIndex == idx,
                                onPlayNormal = {
                                    speakLine(if (usePuhekieli) line.puhekieli else line.kirjakieli, false)
                                },
                                onPlaySlow = {
                                    speakLine(if (usePuhekieli) line.puhekieli else line.kirjakieli, true)
                                },
                                onPracticeSpeak = {
                                    val fiText = if (usePuhekieli) line.puhekieli else line.kirjakieli
                                    onSetSpeakingTarget(fiText, line.vietnamese)
                                    onShowMessage("Đã chọn câu của ${line.speaker} để luyện phát âm bên dưới!")
                                }
                            )
                        }
                    }
                }
            }

            // 3. Listening Comprehension Questions
            if (activeLesson.questions.isNotEmpty()) {
                item {
                    ListeningQuizCard(
                        questions = activeLesson.questions,
                        selectedAnswers = selectedAnswers,
                        onSelectAnswer = onSelectAnswer,
                        onResetQuiz = onResetQuiz
                    )
                }
            }
        }

        // 4. Speaking & Pronunciation Coach (always accessible, even for free speaking!)
        item {
            SpeakingCoachSection(
                speakingTargetFi = speakingTargetFi,
                speakingTargetVi = speakingTargetVi,
                lastRecordedFile = lastRecordedFile,
                lastRecognizedText = lastRecognizedText,
                isEvaluatingSpeech = isEvaluatingSpeech,
                speakingEvaluation = speakingEvaluation,
                speakingError = speakingError,
                onSpeakTts = { text, slow -> speakLine(text, slow) },
                onStopTts = {
                    tts.stop()
                    isPlayingAll = false
                    playingLineIndex = -1
                },
                onEvaluateAudioFile = onEvaluateAudioFile,
                onLivePartialSpeech = onLivePartialSpeech,
                onEvaluateRecognizedSpeech = onEvaluateRecognizedSpeech,
                onSpeechCaptureError = onSpeechCaptureError,
                onRetryEvaluation = onRetryEvaluation,
                onShowMessage = onShowMessage
            )
        }
    }
}

@Composable
private fun DialogueTurnCard(
    index: Int,
    line: DialogueLine,
    usePuhekieli: Boolean,
    blindListenMode: Boolean,
    isHighlighted: Boolean,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    onPracticeSpeak: () -> Unit
) {
    val primaryFi = if (usePuhekieli) line.puhekieli else line.kirjakieli
    val secondaryFi = if (usePuhekieli) line.kirjakieli else line.puhekieli
    val secondaryLabel = if (usePuhekieli) "Văn viết" else "Puhekieli"

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isHighlighted) SuomiCyanPrimary.copy(alpha = 0.16f) else SuomiBgDeep,
        border = BorderStroke(
            width = if (isHighlighted) 1.8.dp else 1.dp,
            color = if (isHighlighted) SuomiCyanPrimary else SuomiBorder.copy(alpha = 0.7f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (index % 2 == 0) SuomiCyanPrimary.copy(alpha = 0.2f) else SuomiVioletAi.copy(alpha = 0.22f)
                ) {
                    Text(
                        text = line.speaker,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (index % 2 == 0) SuomiTealBright else Color(0xFFE0E7FF),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onPlayNormal) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Nghe câu của ${line.speaker}",
                            tint = SuomiCyanPrimary
                        )
                    }
                    IconButton(onClick = onPlaySlow) {
                        Icon(
                            imageVector = Icons.Filled.SlowMotionVideo,
                            contentDescription = "Nghe chậm câu của ${line.speaker}",
                            tint = SuomiTealBright
                        )
                    }
                    IconButton(onClick = onPracticeSpeak) {
                        Icon(
                            imageVector = Icons.Filled.RecordVoiceOver,
                            contentDescription = "Luyện nói theo câu của ${line.speaker}",
                            tint = SuomiVioletAi
                        )
                    }
                }
            }

            if (blindListenMode) {
                Text(
                    text = "🎧 Đang ẩn chữ để luyện nghe thuần — bấm loa để nghe hoặc tắt 'Ẩn chữ' để đối chiếu.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Text(
                    text = primaryFi,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                if (secondaryFi.isNotBlank() && !secondaryFi.equals(primaryFi, ignoreCase = true)) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "$secondaryLabel: $secondaryFi",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuomiTealBright
                    )
                }
                if (line.vietnamese.isNotBlank()) {
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = line.vietnamese,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1)
                    )
                }
            }
        }
    }
}

@Composable
private fun ListeningQuizCard(
    questions: List<ListeningQuestion>,
    selectedAnswers: Map<String, Int>,
    onSelectAnswer: (String, Int) -> Unit,
    onResetQuiz: () -> Unit
) {
    val answeredCount = questions.count { selectedAnswers.containsKey(it.id) }
    val correctCount = questions.count { selectedAnswers[it.id] == it.correctIndex }

    VoxelBlockCard(accentColor = SuomiAmber) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "📝 Câu hỏi nghe hiểu (${correctCount}/${questions.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
            if (answeredCount > 0) {
                OutlinedButton(
                    onClick = onResetQuiz,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.testTag("ls_reset_quiz_button")
                ) {
                    Text("Làm lại", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            questions.forEachIndexed { qIdx, q ->
                val chosen = selectedAnswers[q.id]
                val answered = chosen != null

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiBgDeep,
                    border = BorderStroke(1.dp, SuomiBorder.copy(alpha = 0.75f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Câu ${qIdx + 1}: ${q.questionFi}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        if (q.questionVi.isNotBlank()) {
                            Text(
                                text = q.questionVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )
                        }

                        q.options.forEachIndexed { optIdx, optText ->
                            val isSelected = chosen == optIdx
                            val isCorrect = optIdx == q.correctIndex
                            val bgColor = when {
                                answered && isCorrect -> SuomiEmeraldContainer
                                answered && isSelected && !isCorrect -> SuomiRoseContainer
                                else -> SuomiSurfaceElevated
                            }
                            val borderColor = when {
                                answered && isCorrect -> SuomiEmerald
                                answered && isSelected && !isCorrect -> SuomiRose
                                else -> SuomiBorder
                            }

                            Surface(
                                onClick = {
                                    if (!answered) onSelectAnswer(q.id, optIdx)
                                },
                                shape = RoundedCornerShape(10.dp),
                                color = bgColor,
                                border = BorderStroke(1.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("ls_quiz_q${qIdx}_opt$optIdx")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${('A' + optIdx)}. $optText",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = if (isSelected || (answered && isCorrect)) FontWeight.Bold else FontWeight.Normal,
                                        color = Color.White,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (answered && isCorrect) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Đáp án đúng",
                                            tint = SuomiEmerald,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    } else if (answered && isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Đáp án sai",
                                            tint = SuomiRose,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }

                        if (answered && q.explanationVi.isNotBlank()) {
                            Text(
                                text = "💡 ${q.explanationVi}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFDE68A),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
