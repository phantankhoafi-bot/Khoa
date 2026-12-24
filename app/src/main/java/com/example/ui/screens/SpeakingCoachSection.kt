package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.model.SpeakingEvaluation
import com.example.ui.components.VoxelBlockCard
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiAmberContainer
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiRoseContainer
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishAudioRecorder
import com.example.util.FinnishSpeechRecognizer
import kotlinx.coroutines.delay
import java.io.File

private enum class PendingMicAction { RECORD_AUDIO, SPEECH_RECOGNIZE }

@Composable
fun SpeakingCoachSection(
    speakingTargetFi: String,
    speakingTargetVi: String,
    lastRecordedFile: File?,
    lastRecognizedText: String,
    isEvaluatingSpeech: Boolean,
    speakingEvaluation: SpeakingEvaluation?,
    speakingError: String?,
    onSpeakTts: (String, Boolean) -> Unit,
    onStopTts: () -> Unit,
    onEvaluateAudioFile: (File) -> Unit,
    onLivePartialSpeech: (String) -> Unit,
    onEvaluateRecognizedSpeech: (String) -> Unit,
    onSpeechCaptureError: (String) -> Unit,
    onRetryEvaluation: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val audioRecorder = remember(context) { FinnishAudioRecorder(context) }
    val speechRecognizer = remember(context) { FinnishSpeechRecognizer(context) }

    var isRecording by remember { mutableStateOf(false) }
    var recordSeconds by remember { mutableIntStateOf(0) }
    var isRecognizing by remember { mutableStateOf(false) }
    var isPlayingBack by remember { mutableStateOf(false) }
    var pendingAction by remember { mutableStateOf<PendingMicAction?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            audioRecorder.release()
            speechRecognizer.stop()
        }
    }

    LaunchedEffect(isRecording) {
        if (isRecording) {
            recordSeconds = 0
            while (isRecording && recordSeconds < 45) {
                delay(1000L)
                recordSeconds += 1
            }
            if (isRecording) {
                isRecording = false
                val file = audioRecorder.stopRecording()
                if (file != null) {
                    onEvaluateAudioFile(file)
                } else {
                    onSpeechCaptureError("Không lưu được bản ghi âm. Hãy thử ghi lại.")
                }
            }
        }
    }

    fun startAudioRecordingNow() {
        onStopTts()
        speechRecognizer.stop()
        isRecognizing = false
        val started = audioRecorder.startRecording()
        if (started.isSuccess) {
            isRecording = true
        } else {
            onSpeechCaptureError("Không mở được micro để ghi âm. Kiểm tra quyền Micro rồi thử lại.")
        }
    }

    fun startSpeechRecognizerNow() {
        onStopTts()
        if (isRecording) {
            audioRecorder.stopRecording()
            isRecording = false
        }
        isRecognizing = true
        onLivePartialSpeech("")
        speechRecognizer.startListening(
            onPartial = { partial -> onLivePartialSpeech(partial) },
            onFinalResult = { finalText ->
                isRecognizing = false
                onEvaluateRecognizedSpeech(finalText)
            },
            onError = { msg ->
                isRecognizing = false
                onSpeechCaptureError(msg)
            }
        )
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val action = pendingAction
        pendingAction = null
        if (granted) {
            when (action) {
                PendingMicAction.RECORD_AUDIO -> startAudioRecordingNow()
                PendingMicAction.SPEECH_RECOGNIZE -> startSpeechRecognizerNow()
                null -> Unit
            }
        } else {
            onSpeechCaptureError("Bạn cần cấp quyền Micro để ghi âm và luyện phát âm tiếng Phần Lan.")
        }
    }

    fun ensureMicPermissionAndRun(action: PendingMicAction) {
        val hasPerm = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasPerm) {
            when (action) {
                PendingMicAction.RECORD_AUDIO -> startAudioRecordingNow()
                PendingMicAction.SPEECH_RECOGNIZE -> startSpeechRecognizerNow()
            }
        } else {
            pendingAction = action
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    VoxelBlockCard(accentColor = SuomiVioletAi) {
        Text(
            text = "🎙️ Luyện nói & Chấm phát âm AI",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Ghi âm giọng thật để AI nghe chỉ ra từ phát âm sai, hoặc dùng nhận giọng fi-FI nhanh. AI luôn gợi ý cả Văn viết & Puhekieli tự nhiên.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (speakingTargetFi.isNotBlank() || speakingTargetVi.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiBgDeep,
                border = BorderStroke(1.dp, SuomiCyanPrimary.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🎯 Câu / tình huống luyện nói",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = SuomiTealBright
                        )
                        if (speakingTargetFi.isNotBlank()) {
                            IconButton(
                                onClick = { onSpeakTts(speakingTargetFi, false) },
                                modifier = Modifier.testTag("ls_play_target_prompt")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Nghe mẫu câu luyện nói",
                                    tint = SuomiCyanPrimary
                                )
                            }
                        }
                    }
                    if (speakingTargetFi.isNotBlank()) {
                        Text(
                            text = speakingTargetFi,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    if (speakingTargetVi.isNotBlank()) {
                        Text(
                            text = speakingTargetVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                    }
                }
            }
        } else {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "💡 Bạn có thể bấm Ghi âm AI nói tự do bất kỳ câu tiếng Phần Lan nào, hoặc tạo hội thoại ở trên rồi bấm biểu tượng nói ở từng câu để luyện theo.",
                style = MaterialTheme.typography.bodySmall,
                color = SuomiTealBright
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Button 1: Real audio recording -> Gemini multimodal audio pronunciation check
            Button(
                onClick = {
                    if (isRecording) {
                        isRecording = false
                        val file = audioRecorder.stopRecording()
                        if (file != null) {
                            onEvaluateAudioFile(file)
                        } else {
                            onSpeechCaptureError("Đoạn ghi âm quá ngắn. Bấm Ghi âm rồi nói rõ 1–2 giây nhé.")
                        }
                    } else {
                        ensureMicPermissionAndRun(PendingMicAction.RECORD_AUDIO)
                    }
                },
                enabled = !isEvaluatingSpeech && !isRecognizing,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isRecording) SuomiRose else SuomiVioletAi
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("ls_record_audio_button")
            ) {
                Icon(
                    imageVector = if (isRecording) Icons.Filled.Stop else Icons.Filled.Mic,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isRecording) "Dừng (${recordSeconds}s)" else "Ghi âm AI",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            // Button 2: Android SpeechRecognizer (fi-FI)
            OutlinedButton(
                onClick = {
                    if (isRecognizing) {
                        speechRecognizer.stop()
                        isRecognizing = false
                    } else {
                        ensureMicPermissionAndRun(PendingMicAction.SPEECH_RECOGNIZE)
                    }
                },
                enabled = !isEvaluatingSpeech && !isRecording,
                border = BorderStroke(
                    1.5.dp,
                    if (isRecognizing) SuomiRose else SuomiTealBright
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("ls_speech_rec_button")
            ) {
                Icon(
                    imageVector = if (isRecognizing) Icons.Filled.Stop else Icons.Filled.GraphicEq,
                    contentDescription = null,
                    tint = if (isRecognizing) SuomiRose else SuomiTealBright,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isRecognizing) "Đang nghe..." else "Nhận giọng fi",
                    color = if (isRecognizing) SuomiRose else SuomiTealBright,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Playback self recording + live recognized preview
        if (lastRecordedFile != null && lastRecordedFile.exists() && !isRecording) {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = {
                    if (isPlayingBack) {
                        audioRecorder.stopPlayback()
                        isPlayingBack = false
                    } else {
                        isPlayingBack = true
                        audioRecorder.playFile(lastRecordedFile) {
                            isPlayingBack = false
                        }
                    }
                },
                border = BorderStroke(1.dp, SuomiBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ls_playback_self_button")
            ) {
                Icon(
                    imageVector = if (isPlayingBack) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = SuomiCyanPrimary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isPlayingBack) "Dừng nghe lại giọng mình" else "Nghe lại bản ghi âm vừa nói",
                    color = Color.White
                )
            }
        }

        if (isRecognizing && lastRecognizedText.isNotBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Đang nhận giọng: \"$lastRecognizedText\"",
                style = MaterialTheme.typography.bodySmall,
                color = SuomiTealBright
            )
        }

        if (isEvaluatingSpeech) {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.5.dp,
                    color = SuomiVioletAi
                )
                Text(
                    text = "AI đang phân tích phát âm tiếng Phần Lan và gợi ý câu tự nhiên...",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
            }
        }

        if (!speakingError.isNullOrBlank()) {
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
                        text = speakingError,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFFE4E6)
                    )
                    Button(
                        onClick = onRetryEvaluation,
                        colors = ButtonDefaults.buttonColors(containerColor = SuomiRose),
                        modifier = Modifier.testTag("ls_retry_eval_button")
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

        if (speakingEvaluation != null) {
            Spacer(modifier = Modifier.height(12.dp))
            SpeakingEvaluationCard(
                evaluation = speakingEvaluation,
                onSpeakTts = { text, slow ->
                    onSpeakTts(text, slow)
                },
                onShowMessage = onShowMessage
            )
        }
    }
}

@Composable
private fun SpeakingEvaluationCard(
    evaluation: SpeakingEvaluation,
    onSpeakTts: (String, Boolean) -> Unit,
    onShowMessage: (String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiBgDeep,
        border = BorderStroke(1.dp, SuomiTealBright.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Scores Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ScorePill(
                    label = "Phát âm",
                    score = evaluation.pronunciationScore,
                    modifier = Modifier.weight(1f)
                )
                ScorePill(
                    label = "Tự nhiên",
                    score = evaluation.naturalnessScore,
                    modifier = Modifier.weight(1f)
                )
            }

            // What AI heard
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SuomiSurfaceElevated,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "🎧 AI nghe / nhận diện được:",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = evaluation.recognizedFinnish,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Mispronounced words
            if (evaluation.mispronouncedWords.isNotEmpty()) {
                Text(
                    text = "⚠️ Từ phát âm sai / cần chỉnh:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = SuomiAmber
                )
                evaluation.mispronouncedWords.forEach { issue ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SuomiAmberContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Warning,
                                contentDescription = null,
                                tint = SuomiAmber,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = issue.word,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                if (issue.issueVi.isNotBlank()) {
                                    Text(
                                        text = "Lỗi: ${issue.issueVi}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFFDE68A)
                                    )
                                }
                                if (issue.howToFixVi.isNotBlank()) {
                                    Text(
                                        text = "Cách sửa: ${issue.howToFixVi}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White
                                    )
                                }
                            }
                            IconButton(onClick = { onSpeakTts(issue.word, true) }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Nghe chậm từ ${issue.word}",
                                    tint = SuomiCyanPrimary
                                )
                            }
                        }
                    }
                }
            } else if (evaluation.pronunciationScore >= 75) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuomiEmeraldContainer,
                    border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = SuomiEmerald,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Phát âm rõ ràng, không phát hiện lỗi nổi bật!",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFD1FAE5)
                        )
                    }
                }
            }

            // Natural Kirjakieli & Puhekieli suggestions
            Text(
                text = "✨ Gợi ý nói tự nhiên hơn (Văn viết & Puhekieli):",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = SuomiTealBright
            )

            NaturalSentenceRow(
                badge = "📖 Văn viết (Kirjakieli)",
                badgeColor = SuomiCyanPrimary,
                sentenceFi = evaluation.naturalKirjakieli,
                onPlay = { onSpeakTts(evaluation.naturalKirjakieli, false) }
            )

            NaturalSentenceRow(
                badge = "🗣️ Khẩu ngữ (Puhekieli)",
                badgeColor = SuomiEmerald,
                sentenceFi = evaluation.naturalPuhekieli,
                onPlay = { onSpeakTts(evaluation.naturalPuhekieli, false) }
            )

            if (evaluation.vietnameseMeaning.isNotBlank()) {
                Text(
                    text = "🇻🇳 Nghĩa: ${evaluation.vietnameseMeaning}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFCBD5E1)
                )
            }

            if (evaluation.coachSummaryVi.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuomiSurfaceElevated,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "💬 ${evaluation.coachSummaryVi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ScorePill(
    label: String,
    score: Int,
    modifier: Modifier = Modifier
) {
    val color = when {
        score >= 80 -> SuomiEmerald
        score >= 55 -> SuomiAmber
        else -> SuomiRose
    }
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = color.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.65f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFCBD5E1)
            )
            Text(
                text = "$score/100",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = color
            )
        }
    }
}

@Composable
private fun NaturalSentenceRow(
    badge: String,
    badgeColor: Color,
    sentenceFi: String,
    onPlay: () -> Unit
) {
    if (sentenceFi.isBlank()) return
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = SuomiSurfaceElevated,
        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(start = 10.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = sentenceFi,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
            IconButton(onClick = onPlay) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = "Nghe câu $badge",
                    tint = badgeColor
                )
            }
        }
    }
}
