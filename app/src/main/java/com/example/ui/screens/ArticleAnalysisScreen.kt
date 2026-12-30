package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GrammarFormula
import com.example.model.ArticleAnalysisProgress
import com.example.model.BUILT_IN_SAMPLE_ARTICLES
import com.example.model.BatchAnalysisMode
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.ui.components.SentenceAnalysisCard
import com.example.ui.components.VoxelBlockCard
import com.example.ui.components.VoxelDiamond
import com.example.ui.components.VoxelGrassGreen
import com.example.ui.components.VoxelSegmentedXpBar
import com.example.ui.components.VoxelWorldHeroBanner
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ArticleAnalysisScreen(
    levelCode: String,
    totalWordsCount: Int,
    sessionXp: Int,
    selectedModel: GeminiModelOption,
    activeEngineLabel: String = selectedModel.displayNameVi,
    batchMode: BatchAnalysisMode = BatchAnalysisMode.STABLE_2,
    articleUrl: String,
    fetchingUrl: Boolean,
    urlFetchError: String?,
    articleTitle: String,
    articleText: String,
    sentenceSlots: List<SentenceAnalysisSlot>,
    progress: ArticleAnalysisProgress,
    savedFinnishSet: Set<String>,
    onUrlChange: (String) -> Unit,
    onFetchUrl: () -> Unit,
    onTextChange: (String) -> Unit,
    onLoadSample: (String, String) -> Unit,
    onClearInput: () -> Unit,
    onSelectBatchMode: (BatchAnalysisMode) -> Unit = {},
    onAnalyzeArticle: () -> Unit,
    onCancelAnalysis: () -> Unit,
    onRetrySentence: (Int) -> Unit,
    onRetryAllFailed: () -> Unit,
    onSaveWord: (DeepWordAnalysis, String, String) -> Unit,
    onOpenFormula: (GrammarFormula) -> Unit,
    onOpenModelPicker: () -> Unit,
    onOpenReadingPractice: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val ttsManager = remember(context) { FinnishTtsManager(context) }
    DisposableEffect(ttsManager) {
        onDispose { ttsManager.shutdown() }
    }

    var showPastePanel by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // --- Nordic Aurora Hero Banner ---
            item {
                VoxelWorldHeroBanner(
                    levelCode = levelCode,
                    totalWords = totalWordsCount,
                    sessionXp = sessionXp,
                    subtitle = "Mổ xẻ bài đọc Phần Lan · Nhận XP & Lưu từ vựng"
                )
            }

            // --- Quick Mode Bar: Article Analysis (active) | Jump to Reading Comprehension ---
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SubTabButton(
                            label = "Phân tích bài đọc",
                            selected = true,
                            onClick = {},
                            modifier = Modifier
                                .weight(1f)
                                .testTag("subtab_article_analysis")
                        )
                        SubTabButton(
                            label = "Luyện Đọc hiểu →",
                            selected = false,
                            onClick = onOpenReadingPractice,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("subtab_reading_test")
                        )
                    }
                }
            }

            // --- Paste & URL Fetch Voxel Card ---
            item {
                VoxelBlockCard(
                    accentColor = VoxelDiamond
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "📰 DÁN BÀI BÁO TIẾNG PHẦN LAN",
                                style = MaterialTheme.typography.labelLarge,
                                color = SuomiTealBright,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                onClick = { showPastePanel = !showPastePanel },
                                shape = RoundedCornerShape(10.dp),
                                color = SuomiSurfaceElevated,
                                border = BorderStroke(1.dp, SuomiBorder),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("toggle_paste_panel_button")
                            ) {
                                Text(
                                    text = if (showPastePanel) "Ẩn ô dán" else "Hiện ô dán",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                )
                            }
                        }

                        AnimatedVisibility(visible = showPastePanel) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                // URL Fetch Box
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = SuomiSurfaceInput,
                                    border = BorderStroke(1.dp, SuomiBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Filled.Link,
                                                contentDescription = null,
                                                tint = SuomiCyanPrimary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "Tải đoạn văn từ link công khai để tự học cá nhân (không lưu hay phát tán lại báo chí có bản quyền)",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = SuomiCyanPrimary
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            OutlinedTextField(
                                                value = articleUrl,
                                                onValueChange = onUrlChange,
                                                placeholder = { Text("Dán link bài báo (https://yle.fi/...)") },
                                                singleLine = true,
                                                shape = RoundedCornerShape(12.dp),
                                                colors = OutlinedTextFieldDefaults.colors(
                                                    focusedBorderColor = SuomiCyanPrimary,
                                                    unfocusedBorderColor = SuomiBorder
                                                ),
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .testTag("article_url_input")
                                            )
                                            Button(
                                                onClick = {
                                                    focusManager.clearFocus()
                                                    keyboardController?.hide()
                                                    onFetchUrl()
                                                },
                                                enabled = !fetchingUrl && articleUrl.isNotBlank(),
                                                shape = RoundedCornerShape(12.dp),
                                                colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp),
                                                modifier = Modifier.testTag("fetch_url_button")
                                            ) {
                                                if (fetchingUrl) {
                                                    CircularProgressIndicator(
                                                        modifier = Modifier.size(18.dp),
                                                        strokeWidth = 2.dp,
                                                        color = Color.White
                                                    )
                                                } else {
                                                    Icon(
                                                        imageVector = Icons.Filled.AutoAwesome,
                                                        contentDescription = null,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text("Quét bài")
                                                }
                                            }
                                        }

                                        if (urlFetchError != null) {
                                            Spacer(modifier = Modifier.height(8.dp))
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
                                                        text = urlFetchError,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                                        modifier = Modifier.weight(1f)
                                                    )
                                                    Spacer(modifier = Modifier.width(8.dp))
                                                    Button(
                                                        onClick = onFetchUrl,
                                                        colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                                    ) {
                                                        Text("Thử lại", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                // Built-in Samples (Test Yle + Mẫu 1..4 from Screenshot 3) + Xóa
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    BUILT_IN_SAMPLE_ARTICLES.forEach { sample ->
                                        Surface(
                                            onClick = { onLoadSample(sample.title, sample.text) },
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (sample.id == "test_yle") SuomiVioletAi.copy(alpha = 0.2f)
                                            else SuomiSurfaceElevated,
                                            border = BorderStroke(
                                                1.dp,
                                                if (sample.id == "test_yle") SuomiVioletAi else SuomiBorder
                                            ),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("sample_${sample.id}")
                                        ) {
                                            Text(
                                                text = "${sample.title} (${sample.levelTag})",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = Color.White,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                            )
                                        }
                                    }
                                    Surface(
                                        onClick = onClearInput,
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("clear_article_button")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.DeleteOutline,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onErrorContainer,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "Xóa",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onErrorContainer
                                            )
                                        }
                                    }
                                }

                                if (articleTitle.isNotBlank()) {
                                    Text(
                                        text = "📌 $articleTitle",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = SuomiTealBright
                                    )
                                }

                                // Article Paste TextArea
                                OutlinedTextField(
                                    value = articleText,
                                    onValueChange = onTextChange,
                                    placeholder = { Text("Dán đoạn văn hoặc bài báo tiếng Phần Lan vào đây...") },
                                    minLines = 3,
                                    maxLines = 8,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = SuomiCyanPrimary,
                                        unfocusedBorderColor = SuomiBorder
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("article_text_input")
                                )

                                // Active Model Row + Batch Stability Mode + Primary Analyze Action
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "AI mổ xẻ: $activeEngineLabel",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SuomiTealBright,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Surface(
                                        onClick = onOpenModelPicker,
                                        shape = RoundedCornerShape(8.dp),
                                        color = SuomiVioletAi.copy(alpha = 0.2f),
                                        border = BorderStroke(1.dp, SuomiVioletAi),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("inline_model_picker_button")
                                    ) {
                                        Text(
                                            text = "Đổi AI",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }

                                // Batch Speed / Stability Selector (1-stream sequential vs 2-stream paced vs 3-stream fast)
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "Tốc độ chạy (câu rớt sẽ tự cứu 1 luồng cuối vòng):",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        BatchAnalysisMode.entries.forEach { modeOption ->
                                            val isSelected = modeOption == batchMode
                                            Surface(
                                                onClick = { onSelectBatchMode(modeOption) },
                                                shape = RoundedCornerShape(10.dp),
                                                color = if (isSelected) SuomiCyanPrimary.copy(alpha = 0.22f) else SuomiSurfaceElevated,
                                                border = BorderStroke(
                                                    width = if (isSelected) 1.5.dp else 1.dp,
                                                    color = if (isSelected) SuomiCyanPrimary else SuomiBorder
                                                ),
                                                modifier = Modifier
                                                    .minimumInteractiveComponentSize()
                                                    .testTag("batch_mode_${modeOption.name.lowercase()}")
                                            ) {
                                                Text(
                                                    text = modeOption.shortLabelVi,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                    color = if (isSelected) SuomiCyanPrimary else Color.White,
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                Button(
                                    onClick = {
                                        focusManager.clearFocus()
                                        keyboardController?.hide()
                                        showPastePanel = false
                                        onAnalyzeArticle()
                                    },
                                    enabled = !progress.isRunning && articleText.isNotBlank(),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("analyze_article_button")
                                ) {
                                    if (progress.isRunning) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(20.dp),
                                            strokeWidth = 2.5.dp,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = "Đang mổ xẻ câu ${progress.currentSentenceNumber}/${progress.totalSentences}...",
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Filled.Public,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "⚡ Dịch & Mổ xẻ (${batchMode.concurrency} luồng + Tự cứu lỗi)",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // --- Batch Progress Voxel Bar & Retry Failed Banner ---
            if (progress.totalSentences > 0) {
                val failedCount = sentenceSlots.count { it.status == SentenceAnalysisStatus.ERROR }
                item {
                    VoxelBlockCard(
                        accentColor = if (failedCount > 0) MaterialTheme.colorScheme.error else VoxelGrassGreen,
                        modifier = Modifier.testTag("article_progress_card")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "⚡ Tiến độ: ${progress.completedSentences}/${progress.totalSentences} câu",
                                style = MaterialTheme.typography.labelLarge,
                                color = VoxelGrassGreen,
                                fontWeight = FontWeight.Bold
                            )
                            if (progress.isRunning) {
                                OutlinedButton(
                                    onClick = onCancelAnalysis,
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    modifier = Modifier.testTag("cancel_analysis_button")
                                ) {
                                    Icon(Icons.Filled.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Dừng")
                                }
                            } else if (failedCount > 0) {
                                Button(
                                    onClick = onRetryAllFailed,
                                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                    modifier = Modifier.testTag("retry_all_failed_button")
                                ) {
                                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Thử lại tuần tự $failedCount câu lỗi")
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        VoxelSegmentedXpBar(
                            progress = progress.fraction,
                            segments = 14,
                            activeColor = VoxelGrassGreen
                        )
                        if (progress.currentStageVi.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = progress.currentStageVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )
                        }
                    }
                }
            }

            // --- Analyzed Sentence Cards ---
            items(sentenceSlots, key = { "${it.index}_${it.originalSentence.hashCode()}" }) { slot ->
                SentenceAnalysisCard(
                    slot = slot,
                    savedFinnishSet = savedFinnishSet,
                    onSpeakNormal = { text ->
                        if (!ttsManager.speak(text, slow = false)) {
                            onShowMessage("Thiết bị chưa tải gói giọng đọc tiếng Phần Lan (fi-FI).")
                        }
                    },
                    onSpeakSlow = { text ->
                        if (!ttsManager.speak(text, slow = true)) {
                            onShowMessage("Thiết bị chưa tải gói giọng đọc tiếng Phần Lan (fi-FI).")
                        }
                    },
                    onRetrySentence = onRetrySentence,
                    onSaveWord = onSaveWord,
                    onOpenFormula = onOpenFormula
                )
            }
        }
    }
}

@Composable
private fun SubTabButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) SuomiCyanPrimary else Color.Transparent,
        modifier = modifier.heightIn(min = 48.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}
