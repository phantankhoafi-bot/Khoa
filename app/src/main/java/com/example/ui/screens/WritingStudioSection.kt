package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FactCheck
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.GrammarErrorType
import com.example.model.SavedWritingRecord
import com.example.model.WriteTopic
import com.example.model.WritingErrorItem
import com.example.model.WritingFormat
import com.example.model.WritingPromptTask
import com.example.model.WritingSubmissionGrade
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

fun errorCategoryColor(category: GrammarErrorType): Color = when (category) {
    GrammarErrorType.CASE -> SuomiAmber
    GrammarErrorType.KPT -> SuomiRose
    GrammarErrorType.REKTIO -> SuomiVioletAi
    GrammarErrorType.WORD_ORDER -> SuomiCyanPrimary
    GrammarErrorType.VERB_TENSE -> SuomiEmerald
    GrammarErrorType.VOCAB_SPELLING -> Color(0xFFFB923C)
}

/**
 * Builds an AnnotatedString that highlights every exact wrongFragment inline inside userText
 * using its Finnish grammar error category color (Biến cách, K-P-T, Rektio, Trật tự từ...).
 */
fun buildHighlightedErrorText(
    userText: String,
    errors: List<WritingErrorItem>
): AnnotatedString = buildAnnotatedString {
    append(userText)
    if (userText.isBlank() || errors.isEmpty()) return@buildAnnotatedString

    val lowerSource = userText.lowercase()
    val usedRanges = mutableListOf<IntRange>()

    errors.forEach { err ->
        val frag = err.wrongFragment.trim()
        if (frag.isEmpty()) return@forEach
        val lowerFrag = frag.lowercase()
        var searchStart = 0
        var matchedStart = -1
        while (searchStart < lowerSource.length) {
            val idx = lowerSource.indexOf(lowerFrag, searchStart)
            if (idx < 0) break
            val candidate = idx until (idx + frag.length)
            val overlaps = usedRanges.any { it.first <= candidate.last && candidate.first <= it.last }
            if (!overlaps) {
                matchedStart = idx
                usedRanges.add(candidate)
                break
            }
            searchStart = idx + 1
        }
        if (matchedStart >= 0) {
            val color = errorCategoryColor(err.category)
            addStyle(
                style = SpanStyle(
                    background = color.copy(alpha = 0.28f),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    textDecoration = TextDecoration.Underline
                ),
                start = matchedStart,
                end = (matchedStart + frag.length).coerceAtMost(userText.length)
            )
        }
    }
}

@Composable
fun ErrorBreakdownList(
    errors: List<WritingErrorItem>,
    emptySuccessMessage: String = "Chính xác! Không phát hiện lỗi biến cách, K-P-T, rektio hay trật tự từ."
) {
    if (errors.isEmpty()) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = SuomiEmeraldContainer,
            border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.65f)),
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
                    text = emptySuccessMessage,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFD1FAE5)
                )
            }
        }
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        errors.forEachIndexed { idx, err ->
            val catColor = errorCategoryColor(err.category)
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SuomiSurfaceElevated,
                border = BorderStroke(1.dp, catColor.copy(alpha = 0.65f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = catColor.copy(alpha = 0.22f),
                            border = BorderStroke(1.dp, catColor.copy(alpha = 0.7f))
                        ) {
                            Text(
                                text = "${idx + 1}. ${err.category.labelVi}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = catColor,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                        if (err.wrongFragment.isNotBlank()) {
                            Text(
                                text = err.wrongFragment,
                                style = MaterialTheme.typography.bodySmall,
                                color = SuomiRose,
                                textDecoration = TextDecoration.LineThrough,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (err.correction.isNotBlank()) {
                            Text(
                                text = "→ ${err.correction}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = SuomiEmerald,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    if (err.explanationVi.isNotBlank()) {
                        Text(
                            text = err.explanationVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFE2E8F0)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WritingStudioSection(
    selectedLevelCode: String,
    selectedTopic: WriteTopic,
    customTopic: String,
    selectedFormat: WritingFormat,
    activePromptTask: WritingPromptTask?,
    isGeneratingPrompt: Boolean,
    promptError: String?,
    writingDraft: String,
    isGradingWriting: Boolean,
    writingGrade: WritingSubmissionGrade?,
    writingGradeError: String?,
    savedRecords: List<SavedWritingRecord>,
    onSelectLevel: (String) -> Unit,
    onSelectTopic: (WriteTopic) -> Unit,
    onCustomTopicChange: (String) -> Unit,
    onSelectFormat: (WritingFormat) -> Unit,
    onGeneratePrompt: () -> Unit,
    onClearPromptForFreeWrite: () -> Unit,
    onDraftChange: (String) -> Unit,
    onGradeWriting: () -> Unit,
    onSelectSavedRecord: (SavedWritingRecord) -> Unit,
    onSpeakFinnish: (String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var showStarterPhrases by rememberSaveable { mutableStateOf(false) }

    val wordCount = remember(writingDraft) {
        writingDraft.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // 1. Format + Level + Topic + Generate Prompt Card
        VoxelBlockCard(accentColor = SuomiVioletAi) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "✉️ Viết Tin nhắn / Email / Đoạn văn",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    listOf("A1", "A2", "B1", "B2").forEach { lvl ->
                        val selected = selectedLevelCode == lvl
                        Surface(
                            onClick = { onSelectLevel(lvl) },
                            shape = RoundedCornerShape(999.dp),
                            color = if (selected) SuomiEmerald else SuomiSurfaceElevated,
                            border = BorderStroke(1.dp, if (selected) SuomiEmerald else SuomiBorder),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("wt_write_level_$lvl")
                        ) {
                            Text(
                                text = lvl,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (selected) Color(0xFF06251C) else Color.White,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 3 Format selector buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                WritingFormat.entries.forEach { fmt ->
                    val selected = selectedFormat == fmt
                    Surface(
                        onClick = { onSelectFormat(fmt) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (selected) SuomiVioletAi.copy(alpha = 0.25f) else SuomiSurfaceElevated,
                        border = BorderStroke(
                            if (selected) 1.5.dp else 1.dp,
                            if (selected) SuomiVioletAi else SuomiBorder
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("wt_format_${fmt.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${fmt.emoji} ${fmt.labelVi}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = Color.White,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(WriteTopic.entries) { topic ->
                    val selected = selectedTopic == topic && customTopic.isBlank()
                    FilterChip(
                        selected = selected,
                        onClick = {
                            onCustomTopicChange("")
                            onSelectTopic(topic)
                        },
                        label = { Text("${topic.emoji} ${topic.titleVi}") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SuomiCyanPrimary.copy(alpha = 0.22f),
                            selectedLabelColor = SuomiTealBright,
                            containerColor = SuomiSurfaceElevated,
                            labelColor = Color(0xFFCBD5E1)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onGeneratePrompt,
                    enabled = !isGeneratingPrompt,
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("wt_generate_prompt_button")
                ) {
                    if (isGeneratingPrompt) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Đang tạo đề...", color = Color.White, fontWeight = FontWeight.Bold)
                    } else {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Tạo đề ${selectedFormat.labelVi}", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                if (activePromptTask != null) {
                    OutlinedButton(
                        onClick = onClearPromptForFreeWrite,
                        border = BorderStroke(1.dp, SuomiBorder)
                    ) {
                        Text("Tự viết", color = Color.White)
                    }
                }
            }

            if (!promptError.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                InlineErrorRetryBanner(
                    message = promptError,
                    onRetry = onGeneratePrompt,
                    retryTag = "wt_retry_prompt_button"
                )
            }

            if (activePromptTask != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiBgDeep,
                    border = BorderStroke(1.dp, SuomiCyanPrimary.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "📋 Đề bài (${activePromptTask.levelCode}): ${activePromptTask.titleVi}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = SuomiTealBright
                        )
                        Text(
                            text = activePromptTask.instructionVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White
                        )
                        activePromptTask.requiredPointsVi.forEachIndexed { i, point ->
                            Text(
                                text = "• Ý ${i + 1}: $point",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )
                        }
                        if (activePromptTask.usefulPhrasesFi.isNotEmpty()) {
                            OutlinedButton(
                                onClick = { showStarterPhrases = !showStarterPhrases },
                                border = BorderStroke(1.dp, SuomiBorder)
                            ) {
                                Text(
                                    text = if (showStarterPhrases) "Ẩn cụm từ gợi ý" else "💡 Xem cụm mở đầu tiếng Phần Lan",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SuomiAmber
                                )
                            }
                            if (showStarterPhrases) {
                                activePromptTask.usefulPhrasesFi.forEach { phrase ->
                                    Text(
                                        text = "→ $phrase",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFFDE68A)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 2. Editor Card
        VoxelBlockCard(accentColor = SuomiCyanPrimary) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "✍️ Bài viết tiếng Phần Lan của bạn",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "$wordCount từ",
                    style = MaterialTheme.typography.labelSmall,
                    color = SuomiTealBright,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = writingDraft,
                onValueChange = onDraftChange,
                placeholder = {
                    Text(
                        text = when (selectedFormat) {
                            WritingFormat.MESSAGE -> "Hei! Voitko tulla huomenna kahville?..."
                            WritingFormat.EMAIL -> "Hei,\n\nKirjoitan sinulle asunnosta..."
                            WritingFormat.PARAGRAPH -> "Mielestäni Suomessa asuminen on..."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                minLines = 5,
                maxLines = 12,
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
                    .testTag("wt_writing_editor")
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onGradeWriting,
                enabled = !isGradingWriting,
                colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("wt_grade_writing_button")
            ) {
                if (isGradingWriting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = Color(0xFF042430)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("AI đang chấm điểm & soi từng lỗi...", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
                } else {
                    Icon(Icons.AutoMirrored.Filled.FactCheck, contentDescription = null, tint = Color(0xFF042430), modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Chấm điểm & Đánh dấu lỗi", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
                }
            }

            if (!writingGradeError.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                InlineErrorRetryBanner(
                    message = writingGradeError,
                    onRetry = onGradeWriting,
                    retryTag = "wt_retry_writing_grade"
                )
            }
        }

        // 3. Full Graded Report with Inline Error Highlights
        if (writingGrade != null) {
            VoxelBlockCard(accentColor = SuomiEmerald) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📊 Kết quả chấm bài",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    val scoreColor = when {
                        writingGrade.overallScore >= 80 -> SuomiEmerald
                        writingGrade.overallScore >= 55 -> SuomiAmber
                        else -> SuomiRose
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = scoreColor.copy(alpha = 0.2f),
                        border = BorderStroke(1.5.dp, scoreColor)
                    ) {
                        Text(
                            text = "${writingGrade.overallScore}/100",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = scoreColor,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 4 Criterion Pills
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    CriterionScoreChip("Biến cách", writingGrade.caseGrammarScore, SuomiAmber)
                    CriterionScoreChip("K-P-T & Chính tả", writingGrade.kptSpellingScore, SuomiRose)
                    CriterionScoreChip("Rektio & Từ vựng", writingGrade.rektioVocabScore, SuomiVioletAi)
                    CriterionScoreChip("Trật tự từ", writingGrade.wordOrderFlowScore, SuomiCyanPrimary)
                }

                // Inline Highlighted User Text
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "🔍 Đánh dấu lỗi trực tiếp trên bài làm:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = SuomiTealBright
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuomiBgDeep,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val annotated = remember(writingGrade.userText, writingGrade.errors) {
                        buildHighlightedErrorText(writingGrade.userText, writingGrade.errors)
                    }
                    Text(
                        text = annotated,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                // Detailed Errors List
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "⚠️ Chi tiết từng lỗi (${writingGrade.errors.size}):",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = SuomiAmber
                )
                Spacer(modifier = Modifier.height(6.dp))
                ErrorBreakdownList(errors = writingGrade.errors)

                // Corrected Full Finnish Text
                if (writingGrade.correctedTextFi.isNotBlank()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SuomiEmeraldContainer.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "✅ Bài sửa chuẩn tiếng Phần Lan",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SuomiEmerald
                                )
                                Row {
                                    IconButton(onClick = { onSpeakFinnish(writingGrade.correctedTextFi) }) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = "Nghe bài sửa chuẩn",
                                            tint = SuomiEmerald
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            cm.setPrimaryClip(ClipData.newPlainText("SUOMI PRO", writingGrade.correctedTextFi))
                                            onShowMessage("Đã sao chép bài sửa chuẩn!")
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.ContentCopy,
                                            contentDescription = "Sao chép bài sửa",
                                            tint = Color.White
                                        )
                                    }
                                }
                            }
                            Text(
                                text = writingGrade.correctedTextFi,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White
                            )
                        }
                    }
                }

                if (writingGrade.naturalAlternativeFi.isNotBlank() &&
                    !writingGrade.naturalAlternativeFi.equals(writingGrade.correctedTextFi, ignoreCase = true)
                ) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SuomiBgDeep,
                        border = BorderStroke(1.dp, SuomiCyanPrimary.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "✨ Cách diễn đạt tự nhiên / khẩu ngữ hơn:",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiCyanPrimary
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = writingGrade.naturalAlternativeFi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                            IconButton(onClick = { onSpeakFinnish(writingGrade.naturalAlternativeFi) }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Nghe cách diễn đạt tự nhiên hơn",
                                    tint = SuomiCyanPrimary
                                )
                            }
                        }
                    }
                }

                if (writingGrade.coachFeedbackVi.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "💬 ${writingGrade.coachFeedbackVi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE2E8F0)
                    )
                }
            }
        }

        // 4. Saved Recent Graded Writings
        if (savedRecords.isNotEmpty()) {
            VoxelBlockCard(accentColor = SuomiBorder) {
                Text(
                    text = "📚 Bài viết đã chấm gần đây (lưu trên máy):",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(savedRecords, key = { it.id }) { rec ->
                        Surface(
                            onClick = { onSelectSavedRecord(rec) },
                            shape = RoundedCornerShape(10.dp),
                            color = SuomiSurfaceElevated,
                            border = BorderStroke(1.dp, SuomiBorder),
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                                Text(
                                    text = "[${rec.levelCode}] ${rec.titleVi}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "Điểm ${rec.grade.overallScore}/100 · ${rec.grade.errors.size} lỗi",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SuomiTealBright
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CriterionScoreChip(label: String, score: Int, color: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.6f))
    ) {
        Text(
            text = "$label: $score",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun InlineErrorRetryBanner(
    message: String,
    onRetry: () -> Unit,
    retryTag: String
) {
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
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFFFE4E6)
            )
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = SuomiRose),
                modifier = Modifier.testTag(retryTag)
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Thử lại", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
