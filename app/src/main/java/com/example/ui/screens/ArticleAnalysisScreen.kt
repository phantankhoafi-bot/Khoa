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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GrammarFormula
import com.example.model.ArticleAnalysisProgress
import com.example.model.BUILT_IN_SAMPLE_ARTICLES
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.ui.components.SentenceAnalysisCard
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager

private enum class ReadingSubTab { ARTICLE_ANALYSIS, READING_TEST }

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ArticleAnalysisScreen(
    selectedModel: GeminiModelOption,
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
    onAnalyzeArticle: () -> Unit,
    onCancelAnalysis: () -> Unit,
    onRetrySentence: (Int) -> Unit,
    onRetryAllFailed: () -> Unit,
    onSaveWord: (DeepWordAnalysis, String, String) -> Unit,
    onOpenFormula: (GrammarFormula) -> Unit,
    onOpenModelPicker: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val ttsManager = remember(context) { FinnishTtsManager(context) }
    DisposableEffect(ttsManager) {
        onDispose { ttsManager.shutdown() }
    }

    var subTab by remember { mutableStateOf(ReadingSubTab.ARTICLE_ANALYSIS) }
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
            // --- Sub-tabs matching Screenshot 3: Đọc báo & Mổ xẻ | Kiểm tra Đọc hiểu ---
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
                            label = "📰 Đọc báo & Mổ xẻ",
                            selected = subTab == ReadingSubTab.ARTICLE_ANALYSIS,
                            onClick = { subTab = ReadingSubTab.ARTICLE_ANALYSIS },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("subtab_article_analysis")
                        )
                        SubTabButton(
                            label = "📖 Kiểm tra Đọc hiểu",
                            selected = subTab == ReadingSubTab.READING_TEST,
                            onClick = { subTab = ReadingSubTab.READING_TEST },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("subtab_reading_test")
                        )
                    }
                }
            }

            if (subTab == ReadingSubTab.READING_TEST) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, SuomiBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "📖 Kiểm tra Đọc hiểu (YKI B1)",
                                style = MaterialTheme.typography.titleMedium,
                                color = SuomiTealBright
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Bước 1 đang tập trung hoàn thiện khung ứng dụng SUOMI PRO và tính năng Đọc báo & Mổ xẻ 2 lớp AI. Bạn hãy test kỹ phần Mổ xẻ bài báo trước, rồi nhắn \"tiếp\" để mình xây tiếp Kiểm tra Đọc hiểu và các tab còn lại nhé!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                return@LazyColumn
            }

            // --- Paste & URL Fetch Card (matching Screenshot 3) ---
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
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
                                                text = "Quét tự động từ Link bài báo (Yle, Selkouutiset, Iltalehti, IS...)",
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
                                                onClick = onFetchUrl,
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
                                                color = MaterialTheme.colorScheme.errorContainer
                                            ) {
                                                Text(
                                                    text = urlFetchError,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                                    modifier = Modifier.padding(10.dp)
                                                )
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

                                // Active Model Row + Primary Analyze Action
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Mô hình: ${selectedModel.displayNameVi}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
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

                                Button(
                                    onClick = onAnalyzeArticle,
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
                                            text = "Tách câu, Dịch & AI Mổ xẻ 2 lớp",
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

            // --- Batch Progress Bar & Retry Failed Banner ---
            if (progress.totalSentences > 0) {
                val failedCount = sentenceSlots.count { it.status == SentenceAnalysisStatus.ERROR }
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, SuomiBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("article_progress_card")
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Tiến độ: ${progress.completedSentences}/${progress.totalSentences} câu",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SuomiTealBright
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
                                        Text("Thử lại $failedCount câu lỗi")
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { progress.fraction },
                                color = SuomiCyanPrimary,
                                trackColor = SuomiSurfaceElevated,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(999.dp))
                            )
                            if (progress.currentStageVi.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = progress.currentStageVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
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
        modifier = modifier.height(48.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}
