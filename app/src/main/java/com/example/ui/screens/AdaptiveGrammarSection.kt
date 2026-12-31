package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.GrammarFormula
import com.example.data.GrammarFormulaBank
import com.example.model.AdaptiveGrammarEngine
import com.example.model.AdaptiveGrammarQuestion
import com.example.model.AdaptiveGrammarSession
import com.example.model.AdaptiveQuestionBucket
import com.example.model.AdaptiveSessionMode
import com.example.model.QuestionKind
import com.example.ui.components.VoxelBlockCard
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiRoseContainer
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.viewmodel.AdaptiveGrammarUiState

@Composable
internal fun AdaptiveGrammarDashboardCard(
    uiState: AdaptiveGrammarUiState,
    activeAiLabel: String,
    onOpenModelPicker: () -> Unit,
    onOpenDailySet: () -> Unit,
    onGenerateExtraSet: () -> Unit,
    onRetakePlacement: () -> Unit
) {
    val profile = uiState.profile
    val masteredCount = remember(profile.formulaMastery) {
        AdaptiveGrammarEngine.masteredFormulaCount(profile)
    }
    val avgScore = remember(profile.formulaMastery) {
        AdaptiveGrammarEngine.averageMasteryScore(profile)
    }
    val dueCount = uiState.dailySummary.dueReviewCount
    val activeMode = uiState.activeSession?.mode

    VoxelBlockCard(accentColor = SuomiVioletAi) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "✨ Ngữ pháp AI thích ứng",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "128 công thức · Kirjakieli chuẩn · Kiểm định AI 2 lượt",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF94A3B8)
                )
            }
            // Reuse existing "Đổi AI" picker!
            Surface(
                onClick = onOpenModelPicker,
                shape = RoundedCornerShape(999.dp),
                color = SuomiVioletAi.copy(alpha = 0.2f),
                border = BorderStroke(1.dp, SuomiVioletAi.copy(alpha = 0.7f)),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("ag_switch_ai_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Tune,
                        contentDescription = "Đổi AI",
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = "Đổi AI",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        // Compact AI engine + Adaptive level status strip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SuomiEmerald.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.55f))
            ) {
                Text(
                    text = "Trình độ: ${profile.currentLevelCode}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = SuomiEmerald,
                    modifier = Modifier
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                        .testTag("ag_level_badge")
                )
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SuomiSurfaceElevated,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "🤖 $activeAiLabel",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFCBD5E1),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }

        // 128-Formula Mastery summary bar
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Thành thạo: $masteredCount/128 công thức (TB $avgScore/100)",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFE2E8F0)
                )
                if (dueCount > 0) {
                    Text(
                        text = "🔁 $dueCount đến lịch ôn",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = SuomiAmber
                    )
                } else if (profile.consecutiveHighScores > 0) {
                    Text(
                        text = "🔥 ${profile.consecutiveHighScores}/2 bộ ≥80%",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = SuomiEmerald
                    )
                }
            }
            LinearProgressIndicator(
                progress = { (avgScore / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 6.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = SuomiTealBright,
                trackColor = SuomiSurfaceElevated
            )
        }

        if (profile.placementCompleted) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val dailySelected = activeMode == AdaptiveSessionMode.DAILY
                Surface(
                    onClick = onOpenDailySet,
                    shape = RoundedCornerShape(10.dp),
                    color = if (dailySelected) SuomiCyanPrimary.copy(alpha = 0.22f) else SuomiSurfaceElevated,
                    border = BorderStroke(
                        1.dp,
                        if (dailySelected) SuomiTealBright else SuomiBorder.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("ag_daily_set_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (uiState.dailySummary.isCompleted) {
                                "✅ Bài hôm nay"
                            } else {
                                "📅 Bài hôm nay (${uiState.dailySummary.answeredCount}/${uiState.dailySummary.totalCount})"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (dailySelected) SuomiTealBright else Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                OutlinedButton(
                    onClick = onGenerateExtraSet,
                    enabled = !uiState.isGenerating,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, SuomiVioletAi.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("ag_extra_set_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null,
                        tint = SuomiVioletAi,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Làm thêm", color = Color.White, fontWeight = FontWeight.Bold)
                }

                IconButton(
                    onClick = onRetakePlacement,
                    enabled = !uiState.isGenerating,
                    modifier = Modifier.testTag("ag_retake_placement_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = "Làm lại bài xếp trình độ 12 câu",
                        tint = Color(0xFF94A3B8)
                    )
                }
            }
        }
    }
}

@Composable
internal fun AdaptivePlacementIntroCard(
    currentLevelCode: String,
    isGenerating: Boolean,
    onStartPlacement: () -> Unit,
    onSkipWithCurrentLevel: () -> Unit
) {
    VoxelBlockCard(accentColor = SuomiTealBright) {
        Text(
            text = "🎯 Bước đầu: Xác định trình độ tiếng Phần Lan",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "Làm nhanh 12 câu ngữ pháp từ dễ đến khó (A1 → B2) để AI đo độ thành thạo trên 128 công thức và tự thiết kế bộ 10 câu mỗi ngày sát điểm yếu của bạn.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFFCBD5E1)
        )
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("• 6 câu trắc nghiệm + 6 câu điền từ chuẩn kirjakieli", style = MaterialTheme.typography.bodySmall, color = SuomiTealBright)
            Text("• Chấm thông minh: phân biệt a/ä, o/ö, chấp nhận mọi đáp án đúng", style = MaterialTheme.typography.bodySmall, color = SuomiTealBright)
            Text("• Giải thích ngắn gọn tiếng Việt + mở nhanh công thức liên quan", style = MaterialTheme.typography.bodySmall, color = SuomiTealBright)
        }
        Button(
            onClick = onStartPlacement,
            enabled = !isGenerating,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("ag_start_placement_button")
        ) {
            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Bắt đầu test đầu vào (12 câu · +30 XP)", fontWeight = FontWeight.Bold)
        }
        OutlinedButton(
            onClick = onSkipWithCurrentLevel,
            enabled = !isGenerating,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, SuomiBorder),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("ag_skip_placement_button")
        ) {
            Text(
                text = "Vào thẳng bài hôm nay ở trình độ $currentLevelCode",
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
internal fun AdaptiveGeneratingCard(
    stageMessage: String,
    activeAiLabel: String,
    onCancel: () -> Unit
) {
    VoxelBlockCard(accentColor = SuomiVioletAi) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(28.dp),
                strokeWidth = 3.dp,
                color = SuomiTealBright
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = stageMessage.ifBlank { "✨ Đang soạn và kiểm định bộ ngữ pháp..." },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Đang dùng $activeAiLabel · Hệ thống tự kiểm tra 2 lượt để loại câu sai/mơ hồ.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF94A3B8)
                )
            }
        }
        OutlinedButton(
            onClick = onCancel,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, SuomiBorder),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("ag_cancel_gen_button")
        ) {
            Text("Hủy chờ", color = Color(0xFFCBD5E1))
        }
    }
}

@Composable
internal fun AdaptiveErrorCard(
    errorMessage: String,
    onRetry: () -> Unit,
    onOpenModelPicker: () -> Unit
) {
    VoxelBlockCard(accentColor = SuomiRose) {
        Text(
            text = "⚠️ Chưa tải được bộ ngữ pháp AI",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = SuomiRose
        )
        Text(
            text = errorMessage,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFFECDD3)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onRetry,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("ag_retry_button")
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Thử lại", fontWeight = FontWeight.Bold)
            }
            OutlinedButton(
                onClick = onOpenModelPicker,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, SuomiVioletAi),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
            ) {
                Text("🤖 Đổi AI", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
internal fun AdaptiveSessionActiveCard(
    session: AdaptiveGrammarSession,
    currentIndex: Int,
    fillDrafts: Map<String, String>,
    isGenerating: Boolean,
    onSelectIndex: (Int) -> Unit,
    onUpdateFillDraft: (String, String) -> Unit,
    onAppendChar: (String, String) -> Unit,
    onSubmitAnswer: (String, String) -> Unit,
    onReportFaultyQuestion: (String) -> Unit,
    onOpenFormula: (GrammarFormula) -> Unit,
    onSpeakFi: (String) -> Unit,
    onStartDailyAfterPlacement: () -> Unit,
    onGenerateExtraSet: () -> Unit
) {
    val activeQuestions = session.activeQuestions
    val safeIndex = currentIndex.coerceIn(0, (activeQuestions.size - 1).coerceAtLeast(0))
    val currentQuestion = activeQuestions.getOrNull(safeIndex)

    VoxelBlockCard(accentColor = SuomiCyanPrimary) {
        // Session header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = session.mode.labelVi,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Đã làm ${session.answeredActiveCount}/${activeQuestions.size} · Đúng ${session.correctActiveCount}" +
                        if (session.reportedQuestionIds.isNotEmpty()) " · Đã loại ${session.reportedQuestionIds.size} câu lỗi" else "",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF94A3B8)
                )
            }
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = SuomiEmerald.copy(alpha = 0.16f)
            ) {
                Text(
                    text = "${(session.accuracyFraction * 100f).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = SuomiEmerald,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        // Question navigator chips
        if (activeQuestions.isNotEmpty()) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                itemsIndexed(activeQuestions, key = { _, q -> q.id }) { idx, q ->
                    val ans = session.answers[q.id]
                    val isCurrent = idx == safeIndex
                    val bg = when {
                        ans?.isCorrect == true -> SuomiEmeraldContainer
                        ans != null && !ans.isCorrect -> SuomiRoseContainer
                        isCurrent -> SuomiCyanPrimary.copy(alpha = 0.25f)
                        else -> SuomiSurfaceElevated
                    }
                    val border = when {
                        isCurrent -> SuomiTealBright
                        ans?.isCorrect == true -> SuomiEmerald
                        ans != null && !ans.isCorrect -> SuomiRose
                        else -> SuomiBorder
                    }
                    Surface(
                        onClick = { onSelectIndex(idx) },
                        shape = RoundedCornerShape(10.dp),
                        color = bg,
                        border = BorderStroke(if (isCurrent) 2.dp else 1.dp, border),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("ag_q_chip_${idx + 1}")
                    ) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Completion summary banner (shown once all active questions are answered)
        if (session.completed || session.isAllActiveAnswered) {
            val pct = (session.accuracyFraction * 100f).toInt()
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (pct >= 80) SuomiEmeraldContainer else SuomiSurfaceElevated,
                border = BorderStroke(
                    1.5.dp,
                    if (pct >= 80) SuomiEmerald else SuomiTealBright
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ag_session_summary_card")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (session.mode == AdaptiveSessionMode.PLACEMENT) {
                            "🎉 Hoàn thành bài kiểm tra đầu vào: ${session.correctActiveCount}/${activeQuestions.size} ($pct%)"
                        } else {
                            "🏁 Hoàn thành bộ ngữ pháp: ${session.correctActiveCount}/${activeQuestions.size} ($pct%)"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    if (!session.difficultyShiftNoteVi.isNullOrBlank()) {
                        Text(
                            text = session.difficultyShiftNoteVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFE2E8F0)
                        )
                    }
                    Text(
                        text = "Đã cộng XP & cập nhật chuỗi ngày học. Công thức làm sai đã vào lịch ôn sau 1, 3, 7 ngày.",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuomiTealBright
                    )
                    Button(
                        onClick = {
                            if (session.mode == AdaptiveSessionMode.PLACEMENT) {
                                onStartDailyAfterPlacement()
                            } else {
                                onGenerateExtraSet()
                            }
                        },
                        enabled = !isGenerating,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("ag_summary_next_action")
                    ) {
                        Text(
                            text = if (session.mode == AdaptiveSessionMode.PLACEMENT) {
                                "📅 Tạo bài ngữ pháp hôm nay (10 câu)"
                            } else {
                                "➕ Làm thêm bộ 10 câu mới"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Active question body
        if (currentQuestion != null) {
            AdaptiveQuestionBody(
                question = currentQuestion,
                indexNumber = safeIndex + 1,
                totalCount = activeQuestions.size,
                answerRecord = session.answers[currentQuestion.id],
                draft = fillDrafts[currentQuestion.id].orEmpty(),
                hasNext = safeIndex < activeQuestions.lastIndex,
                onUpdateDraft = { onUpdateFillDraft(currentQuestion.id, it) },
                onAppendChar = { onAppendChar(currentQuestion.id, it) },
                onSubmit = { onSubmitAnswer(currentQuestion.id, it) },
                onNext = { onSelectIndex((safeIndex + 1).coerceAtMost(activeQuestions.lastIndex)) },
                onReportFaulty = { onReportFaultyQuestion(currentQuestion.id) },
                onOpenFormula = onOpenFormula,
                onSpeakFi = onSpeakFi
            )
        } else {
            Text(
                text = "Tất cả câu trong bộ này đã được đánh dấu loại bỏ. Bấm \"Làm thêm\" để tạo bộ mới nhé!",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
private fun AdaptiveQuestionBody(
    question: AdaptiveGrammarQuestion,
    indexNumber: Int,
    totalCount: Int,
    answerRecord: com.example.model.AdaptiveAnswerRecord?,
    draft: String,
    hasNext: Boolean,
    onUpdateDraft: (String) -> Unit,
    onAppendChar: (String) -> Unit,
    onSubmit: (String) -> Unit,
    onNext: () -> Unit,
    onReportFaulty: () -> Unit,
    onOpenFormula: (GrammarFormula) -> Unit,
    onSpeakFi: (String) -> Unit
) {
    val answered = answerRecord != null
    val bucketColor = when (question.bucket) {
        AdaptiveQuestionBucket.DUE_REVIEW -> SuomiAmber
        AdaptiveQuestionBucket.WEAKNESS -> SuomiRose
        AdaptiveQuestionBucket.NEW_FORMULA -> SuomiVioletAi
        AdaptiveQuestionBucket.PLACEMENT -> SuomiCyanPrimary
        AdaptiveQuestionBucket.CURRENT_LEVEL -> SuomiTealBright
    }
    val linkedFormula = remember(question.formulaId, question.formulaTitleVi) {
        GrammarFormulaBank.findByIdOrKeyword(question.formulaId)
            ?: GrammarFormulaBank.findByIdOrKeyword(question.formulaTitleVi)
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiBgDeep.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, SuomiBorder.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top tags row + TTS button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = bucketColor.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = "Câu $indexNumber/$totalCount · ${question.bucket.badgeVi}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = bucketColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = SuomiSurfaceElevated
                    ) {
                        Text(
                            text = "${question.levelCode} · ${if (question.kind == QuestionKind.MCQ) "Trắc nghiệm" else "Điền từ"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFCBD5E1),
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    if (question.verifiedByAi) {
                        Icon(
                            imageVector = Icons.Filled.Verified,
                            contentDescription = "Đã kiểm định AI 2 lượt",
                            tint = SuomiEmerald,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                IconButton(
                    onClick = {
                        val fullSentence = question.promptFi.replace("____", question.correctAnswer)
                        onSpeakFi(if (answered) fullSentence else question.promptFi.replace("____", "..."))
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Nghe câu tiếng Phần Lan",
                        tint = SuomiTealBright
                    )
                }
            }

            // Finnish sentence with blank
            Text(
                text = question.promptFi,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.testTag("ag_question_prompt")
            )

            // Base word cue for FILL_BLANK (e.g. (Tampere))
            if (question.kind == QuestionKind.FILL_BLANK && question.baseCue.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = SuomiAmber.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.55f))
                ) {
                    Text(
                        text = "🔤 Từ gốc: ${question.baseCue}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = SuomiAmber,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // Vietnamese meaning hint
            if (question.promptViHint.isNotBlank()) {
                Text(
                    text = "🇻🇳 ${question.promptViHint}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF94A3B8)
                )
            }

            // Interactive answer input
            if (question.kind == QuestionKind.MCQ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    question.options.forEachIndexed { idx, opt ->
                        val isChosen = answerRecord?.userAnswer == opt
                        val isRightOpt = AdaptiveGrammarEngine.isAnswerCorrect(question, opt)
                        val optBg = when {
                            !answered -> SuomiSurfaceElevated
                            isRightOpt -> SuomiEmeraldContainer
                            isChosen -> SuomiRoseContainer
                            else -> SuomiSurfaceElevated.copy(alpha = 0.5f)
                        }
                        val optBorder = when {
                            !answered -> SuomiBorder
                            isRightOpt -> SuomiEmerald
                            isChosen -> SuomiRose
                            else -> SuomiBorder.copy(alpha = 0.4f)
                        }
                        Surface(
                            onClick = { if (!answered) onSubmit(opt) },
                            shape = RoundedCornerShape(12.dp),
                            color = optBg,
                            border = BorderStroke(1.2.dp, optBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("ag_mcq_opt_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "${'A' + idx}.",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SuomiTealBright
                                )
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White,
                                    modifier = Modifier.weight(1f)
                                )
                                if (answered && isRightOpt) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "Đúng", tint = SuomiEmerald, modifier = Modifier.size(18.dp))
                                } else if (answered && isChosen) {
                                    Icon(Icons.Filled.Close, contentDescription = "Sai", tint = SuomiRose, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            } else {
                OutlinedTextField(
                    value = if (answered) answerRecord?.userAnswer.orEmpty() else draft,
                    onValueChange = { if (!answered) onUpdateDraft(it) },
                    enabled = !answered,
                    placeholder = { Text("Gõ dạng đúng (phân biệt a/ä, o/ö)...") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SuomiSurfaceInput,
                        unfocusedContainerColor = SuomiSurfaceInput,
                        focusedBorderColor = SuomiTealBright,
                        unfocusedBorderColor = SuomiBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        disabledTextColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ag_fill_input")
                )

                if (!answered) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf("ä", "ö", "y").forEach { ch ->
                            Surface(
                                onClick = { onAppendChar(ch) },
                                shape = RoundedCornerShape(10.dp),
                                color = SuomiSurfaceElevated,
                                border = BorderStroke(1.dp, SuomiTealBright.copy(alpha = 0.6f)),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("ag_char_$ch")
                            ) {
                                Text(
                                    text = ch,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiTealBright,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                )
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        Button(
                            onClick = { onSubmit(draft) },
                            enabled = draft.isNotBlank(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("ag_submit_fill_button")
                        ) {
                            Text("Kiểm tra", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Immediate feedback + Vietnamese explanation + Related Formula link
            if (answered && answerRecord != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (answerRecord.isCorrect) SuomiEmeraldContainer else SuomiRoseContainer,
                    border = BorderStroke(1.dp, if (answerRecord.isCorrect) SuomiEmerald else SuomiRose),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ag_feedback_box")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (answerRecord.isCorrect) {
                                "✅ Chính xác! Đáp án: ${question.correctAnswer}"
                            } else {
                                "❌ Chưa đúng · Đáp án chuẩn: ${question.correctAnswer}"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        val extraValid = question.acceptedAnswers.filterNot {
                            it.equals(question.correctAnswer, ignoreCase = true)
                        }
                        if (extraValid.isNotEmpty()) {
                            Text(
                                text = "Cũng chấp nhận: ${extraValid.joinToString(", ")}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFE2E8F0)
                            )
                        }
                        Text(
                            text = "💡 ${question.explanationVi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF8FAFC)
                        )
                        if (linkedFormula != null) {
                            Surface(
                                onClick = { onOpenFormula(linkedFormula) },
                                shape = RoundedCornerShape(10.dp),
                                color = SuomiBgDeep.copy(alpha = 0.65f),
                                border = BorderStroke(1.dp, SuomiTealBright.copy(alpha = 0.7f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("ag_open_formula_link")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                        contentDescription = null,
                                        tint = SuomiTealBright,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "Xem công thức: ${question.formulaTitleVi}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = SuomiTealBright,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "Mở công thức",
                                        tint = SuomiTealBright,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bottom action bar: "Câu này bị lỗi" + "Câu tiếp theo"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onReportFaulty,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, SuomiRose.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("ag_report_faulty_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Flag,
                        contentDescription = null,
                        tint = SuomiRose,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Câu này bị lỗi", color = Color(0xFFFECDD3), style = MaterialTheme.typography.labelMedium)
                }

                Spacer(Modifier.weight(1f))

                if (answered && hasNext) {
                    Button(
                        onClick = onNext,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuomiTealBright),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("ag_next_question_button")
                    ) {
                        Text("Câu tiếp", color = SuomiBgDeep, fontWeight = FontWeight.ExtraBold)
                        Spacer(Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = SuomiBgDeep,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
