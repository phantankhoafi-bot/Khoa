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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FactCheck
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Lightbulb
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
import com.example.model.SavedWritingRecord
import com.example.model.TranslationDrillItem
import com.example.model.TranslationDrillSet
import com.example.model.WriteTopic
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
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager

private enum class WriteTranslateSubTab(val label: String, val tag: String) {
    TRANSLATE_5("🔄 Dịch 5 câu (Dễ→Khó)", "wt_subtab_5sent"),
    WRITE_STUDIO("✉️ Tin nhắn / Email / Đoạn văn", "wt_subtab_writing")
}

@Composable
fun WriteTranslateScreen(
    selectedLevelCode: String,
    selectedTopic: WriteTopic,
    customTopic: String,
    savedDrillSets: List<TranslationDrillSet>,
    activeDrillSet: TranslationDrillSet?,
    isGeneratingDrill: Boolean,
    drillError: String?,
    isBatchGrading: Boolean,
    selectedFormat: WritingFormat,
    activePromptTask: WritingPromptTask?,
    isGeneratingPrompt: Boolean,
    promptError: String?,
    writingDraft: String,
    isGradingWriting: Boolean,
    writingGrade: WritingSubmissionGrade?,
    writingGradeError: String?,
    savedWritingRecords: List<SavedWritingRecord>,
    onSelectLevel: (String) -> Unit,
    onSelectTopic: (WriteTopic) -> Unit,
    onCustomTopicChange: (String) -> Unit,
    onSelectSavedDrillSet: (TranslationDrillSet) -> Unit,
    onGenerate5SentenceDrill: () -> Unit,
    onUpdateSentenceAnswer: (Int, String) -> Unit,
    onGradeSingleSentence: (Int) -> Unit,
    onGradeAllFilledSentences: () -> Unit,
    onSelectFormat: (WritingFormat) -> Unit,
    onGenerateWritingPrompt: () -> Unit,
    onClearPromptForFreeWrite: () -> Unit,
    onWritingDraftChange: (String) -> Unit,
    onGradeWritingSubmission: () -> Unit,
    onSelectSavedWritingRecord: (SavedWritingRecord) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val tts = remember(context) { FinnishTtsManager(context) }
    var activeSubTab by rememberSaveable { mutableStateOf(WriteTranslateSubTab.TRANSLATE_5) }

    DisposableEffect(Unit) {
        onDispose { tts.shutdown() }
    }

    fun speakFi(text: String) {
        if (!tts.speak(text, slow = false)) {
            onShowMessage("Máy chưa có gói giọng đọc tiếng Phần Lan (fi-FI).")
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Clean 2-sub-tab bar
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
                WriteTranslateSubTab.entries.forEach { tab ->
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
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelMedium,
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

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (activeSubTab) {
                WriteTranslateSubTab.TRANSLATE_5 -> {
                    item {
                        Translate5HeaderCard(
                            selectedLevelCode = selectedLevelCode,
                            selectedTopic = selectedTopic,
                            customTopic = customTopic,
                            savedDrillSets = savedDrillSets,
                            activeDrillSet = activeDrillSet,
                            isGeneratingDrill = isGeneratingDrill,
                            drillError = drillError,
                            onSelectLevel = onSelectLevel,
                            onSelectTopic = onSelectTopic,
                            onCustomTopicChange = onCustomTopicChange,
                            onSelectSavedDrillSet = onSelectSavedDrillSet,
                            onGenerate5SentenceDrill = onGenerate5SentenceDrill
                        )
                    }

                    if (activeDrillSet != null) {
                        val gradedItems = activeDrillSet.items.mapNotNull { it.grade }
                        val totalScore = gradedItems.sumOf { it.scoreOutOf10 }
                        val maxScore = activeDrillSet.items.size * 10

                        item {
                            VoxelBlockCard(accentColor = SuomiTealBright) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "📘 ${activeDrillSet.titleVi} (${activeDrillSet.levelCode})",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "Đã chấm ${gradedItems.size}/${activeDrillSet.items.size} câu · Điểm: $totalScore/$maxScore",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuomiTealBright
                                        )
                                    }
                                    Button(
                                        onClick = onGradeAllFilledSentences,
                                        enabled = !isBatchGrading,
                                        colors = ButtonDefaults.buttonColors(containerColor = SuomiEmerald),
                                        modifier = Modifier.testTag("wt_grade_all_5")
                                    ) {
                                        if (isBatchGrading) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(16.dp),
                                                strokeWidth = 2.dp,
                                                color = Color(0xFF06251C)
                                            )
                                        } else {
                                            Icon(
                                                imageVector = Icons.Filled.DoneAll,
                                                contentDescription = null,
                                                tint = Color(0xFF06251C),
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = if (isBatchGrading) "Đang chấm..." else "Chấm cả 5",
                                            color = Color(0xFF06251C),
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }
                        }

                        items(activeDrillSet.items, key = { "${activeDrillSet.id}_${it.index}" }) { item ->
                            TranslationSentenceCard(
                                item = item,
                                onAnswerChange = { onUpdateSentenceAnswer(item.index, it) },
                                onGradeSentence = { onGradeSingleSentence(item.index) },
                                onSpeakFinnish = ::speakFi
                            )
                        }
                    }
                }

                WriteTranslateSubTab.WRITE_STUDIO -> {
                    item {
                        WritingStudioSection(
                            selectedLevelCode = selectedLevelCode,
                            selectedTopic = selectedTopic,
                            customTopic = customTopic,
                            selectedFormat = selectedFormat,
                            activePromptTask = activePromptTask,
                            isGeneratingPrompt = isGeneratingPrompt,
                            promptError = promptError,
                            writingDraft = writingDraft,
                            isGradingWriting = isGradingWriting,
                            writingGrade = writingGrade,
                            writingGradeError = writingGradeError,
                            savedRecords = savedWritingRecords,
                            onSelectLevel = onSelectLevel,
                            onSelectTopic = onSelectTopic,
                            onCustomTopicChange = onCustomTopicChange,
                            onSelectFormat = onSelectFormat,
                            onGeneratePrompt = onGenerateWritingPrompt,
                            onClearPromptForFreeWrite = onClearPromptForFreeWrite,
                            onDraftChange = onWritingDraftChange,
                            onGradeWriting = onGradeWritingSubmission,
                            onSelectSavedRecord = onSelectSavedWritingRecord,
                            onSpeakFinnish = ::speakFi,
                            onShowMessage = onShowMessage
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Translate5HeaderCard(
    selectedLevelCode: String,
    selectedTopic: WriteTopic,
    customTopic: String,
    savedDrillSets: List<TranslationDrillSet>,
    activeDrillSet: TranslationDrillSet?,
    isGeneratingDrill: Boolean,
    drillError: String?,
    onSelectLevel: (String) -> Unit,
    onSelectTopic: (WriteTopic) -> Unit,
    onCustomTopicChange: (String) -> Unit,
    onSelectSavedDrillSet: (TranslationDrillSet) -> Unit,
    onGenerate5SentenceDrill: () -> Unit
) {
    VoxelBlockCard(accentColor = SuomiCyanPrimary) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🔄 Dịch 5 câu Việt → Phần Lan",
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
                            .testTag("wt_5_level_$lvl")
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

        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Độ khó tăng dần từ Câu 1 (Dễ) → Câu 5 (Khó). AI chấm điểm, đánh dấu từng lỗi Biến cách · K-P-T · Rektio · Trật tự từ và đưa câu đúng.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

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
                        selectedContainerColor = SuomiCyanPrimary.copy(alpha = 0.24f),
                        selectedLabelColor = SuomiTealBright,
                        containerColor = SuomiSurfaceElevated,
                        labelColor = Color(0xFFCBD5E1)
                    ),
                    modifier = Modifier.testTag("wt_topic_${topic.id}")
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = customTopic,
            onValueChange = onCustomTopicChange,
            placeholder = {
                Text(
                    text = "Hoặc nhập chủ đề riêng (vd: Đi khám bác sĩ, Thuê căn hộ...)",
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
                .testTag("wt_custom_topic_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onGenerate5SentenceDrill,
            enabled = !isGeneratingDrill,
            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("wt_generate_5_button")
        ) {
            if (isGeneratingDrill) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp,
                    color = Color(0xFF042430)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Đang tạo bộ 5 câu $selectedLevelCode...", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
            } else {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color(0xFF042430), modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Tạo bộ 5 câu dịch mới ($selectedLevelCode)", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
            }
        }

        if (!drillError.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            InlineErrorRetryBanner(
                message = drillError,
                onRetry = onGenerate5SentenceDrill,
                retryTag = "wt_retry_drill_button"
            )
        }

        if (savedDrillSets.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "📚 Bộ 5 câu đã tạo (lưu trên máy):",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(savedDrillSets, key = { it.id }) { set ->
                    val isCurrent = activeDrillSet?.id == set.id
                    Surface(
                        onClick = { onSelectSavedDrillSet(set) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isCurrent) SuomiEmeraldContainer else SuomiSurfaceElevated,
                        border = BorderStroke(1.dp, if (isCurrent) SuomiEmerald else SuomiBorder),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text(
                            text = "[${set.levelCode}] ${set.titleVi}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TranslationSentenceCard(
    item: TranslationDrillItem,
    onAnswerChange: (String) -> Unit,
    onGradeSentence: () -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    var showHint by rememberSaveable(item.index, item.vietnameseSentence) { mutableStateOf(false) }

    val difficultyColor = when (item.index) {
        1 -> SuomiEmerald
        2 -> SuomiTealBright
        3 -> SuomiCyanPrimary
        4 -> SuomiAmber
        else -> SuomiRose
    }

    VoxelBlockCard(accentColor = difficultyColor) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = difficultyColor.copy(alpha = 0.22f),
                    border = BorderStroke(1.dp, difficultyColor)
                ) {
                    Text(
                        text = "Câu ${item.index}/5 · ${item.difficultyLabelVi}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = difficultyColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                if (item.focusGrammarVi.isNotBlank()) {
                    Text(
                        text = item.focusGrammarVi,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFCBD5E1),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            if (item.grade != null) {
                val sc = item.grade.scoreOutOf10
                val scColor = when {
                    sc >= 8 -> SuomiEmerald
                    sc >= 5 -> SuomiAmber
                    else -> SuomiRose
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = scColor.copy(alpha = 0.2f),
                    border = BorderStroke(1.dp, scColor)
                ) {
                    Text(
                        text = "$sc/10",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = scColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = item.vietnameseSentence,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        if (item.hintVi.isNotBlank()) {
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedButton(
                onClick = { showHint = !showHint },
                border = BorderStroke(1.dp, SuomiBorder),
                modifier = Modifier.testTag("wt_hint_btn_${item.index}")
            ) {
                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = SuomiAmber, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (showHint) "Ẩn gợi ý" else "Xem gợi ý từ gốc",
                    style = MaterialTheme.typography.labelSmall,
                    color = SuomiAmber
                )
            }
            if (showHint) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "💡 ${item.hintVi}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFFDE68A)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = item.userInput,
            onValueChange = onAnswerChange,
            placeholder = {
                Text(
                    text = "Nhập bản dịch tiếng Phần Lan của bạn...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            minLines = 2,
            maxLines = 4,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = difficultyColor,
                unfocusedBorderColor = SuomiBorder,
                focusedContainerColor = SuomiSurfaceInput,
                unfocusedContainerColor = SuomiSurfaceInput,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("wt_sent_input_${item.index}")
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onGradeSentence,
            enabled = !item.isGrading,
            colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("wt_grade_sent_${item.index}")
        ) {
            if (item.isGrading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Đang chấm câu ${item.index}...", color = Color.White, fontWeight = FontWeight.Bold)
            } else {
                Icon(Icons.AutoMirrored.Filled.FactCheck, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (item.grade == null) "Chấm câu ${item.index}" else "Chấm lại câu ${item.index}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (!item.gradeError.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            InlineErrorRetryBanner(
                message = item.gradeError,
                onRetry = onGradeSentence,
                retryTag = "wt_retry_sent_${item.index}"
            )
        }

        val grade = item.grade
        if (grade != null) {
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiBgDeep,
                border = BorderStroke(1.dp, SuomiBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (grade.errors.isNotEmpty()) {
                        Text(
                            text = "🔍 Bài của bạn (đã đánh dấu lỗi):",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        val annotated = remember(grade.userFinnish, grade.errors) {
                            buildHighlightedErrorText(grade.userFinnish, grade.errors)
                        }
                        Text(
                            text = annotated,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White
                        )
                    }

                    ErrorBreakdownList(errors = grade.errors)

                    // Corrected standard Finnish
                    if (grade.correctedFinnish.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SuomiEmeraldContainer.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.65f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "✅ Câu đúng (Văn viết):",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = SuomiEmerald
                                    )
                                    Text(
                                        text = grade.correctedFinnish,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                                IconButton(onClick = { onSpeakFinnish(grade.correctedFinnish) }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Nghe câu đúng",
                                        tint = SuomiEmerald
                                    )
                                }
                            }
                        }
                    }

                    // Natural Puhekieli if distinct
                    if (grade.naturalPuhekieli.isNotBlank() &&
                        !grade.naturalPuhekieli.equals(grade.correctedFinnish, ignoreCase = true)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SuomiSurfaceElevated,
                            border = BorderStroke(1.dp, SuomiCyanPrimary.copy(alpha = 0.45f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "🗣️ Khẩu ngữ (Puhekieli):",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = SuomiCyanPrimary
                                    )
                                    Text(
                                        text = grade.naturalPuhekieli,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White
                                    )
                                }
                                IconButton(onClick = { onSpeakFinnish(grade.naturalPuhekieli) }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Nghe khẩu ngữ Puhekieli",
                                        tint = SuomiCyanPrimary
                                    )
                                }
                            }
                        }
                    }

                    if (grade.summaryVi.isNotBlank()) {
                        Text(
                            text = "💬 ${grade.summaryVi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                    }
                }
            }
        }
    }
}
