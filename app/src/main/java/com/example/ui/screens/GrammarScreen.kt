package com.example.ui.screens

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.AiUiState
import com.example.model.CefrLevel
import com.example.model.GrammarAnalysisResult
import com.example.model.WordGrammarRow
import com.example.ui.components.PhotoInputControls

@Composable
fun GrammarScreen(
    level: CefrLevel,
    grammarState: AiUiState<GrammarAnalysisResult>,
    savedFinnishSet: Set<String>,
    onAnalyze: (String, Bitmap?, Boolean) -> Unit,
    onSaveWord: (WordGrammarRow, String, String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    var sentenceInput by remember { mutableStateOf("") }
    var attachedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var deepThinking by remember { mutableStateOf(false) }
    var tableViewMode by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Phân tích ngữ pháp tiếng Phần Lan",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Dán câu tiếng Phần Lan hoặc chụp ảnh văn bản để xem nghĩa tự nhiên và bảng phân tích từng từ (mức ${level.code}).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = sentenceInput,
                            onValueChange = { sentenceInput = it },
                            placeholder = { Text("Ví dụ: ${level.sampleSentenceFi}") },
                            minLines = 2,
                            maxLines = 5,
                            shape = RoundedCornerShape(14.dp),
                            trailingIcon = {
                                if (sentenceInput.isNotEmpty()) {
                                    IconButton(
                                        onClick = { sentenceInput = "" },
                                        modifier = Modifier.testTag("grammar_clear_input_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Clear,
                                            contentDescription = "Xoá câu đã nhập"
                                        )
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("grammar_sentence_input")
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        PhotoInputControls(
                            selectedBitmap = attachedBitmap,
                            onBitmapSelected = { attachedBitmap = it },
                            onPermissionMessage = onShowMessage,
                            testTagPrefix = "grammar"
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AssistChip(
                                onClick = { sentenceInput = level.sampleSentenceFi },
                                label = { Text("Dùng câu mẫu ${level.code}") },
                                modifier = Modifier.testTag("grammar_sample_chip")
                            )
                            FilterChip(
                                selected = deepThinking,
                                onClick = { deepThinking = !deepThinking },
                                label = { Text("Suy luận sâu") },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.Psychology,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                modifier = Modifier.testTag("grammar_deep_thinking_chip")
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = { onAnalyze(sentenceInput, attachedBitmap, deepThinking) },
                            enabled = grammarState !is AiUiState.Loading &&
                                (sentenceInput.isNotBlank() || attachedBitmap != null),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("grammar_analyze_button")
                        ) {
                            if (grammarState is AiUiState.Loading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.5.dp
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Đang phân tích ngữ pháp...")
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Phân tích câu", style = MaterialTheme.typography.titleSmall)
                            }
                        }
                    }
                }
            }

            when (grammarState) {
                is AiUiState.Idle -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Mẹo học hiệu quả",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "• Bảng phân tích hiển thị đủ 7 cột: từ trong câu, từ gốc (perusmuoto), loại từ, cách/dạng động từ, đuôi biến cách, biến đổi phụ âm k-p-t và lý do dùng.\n• Chạm biểu tượng Lưu trên bất kỳ từ nào để thêm ngay vào kho Flashcard của bạn.\n• Nếu câu có lỗi, SuomiViet sẽ sửa lại và giải thích rõ lý do.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                is AiUiState.Loading -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            tonalElevation = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    strokeWidth = 2.5.dp
                                )
                                Spacer(modifier = Modifier.width(14.dp))
                                Column {
                                    Text(
                                        text = if (deepThinking) "Đang phân tích chuyên sâu từng thành phần..." else "Đang tách từ và tra biến cách...",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "Kiểm tra perusmuoto, k-p-t và hài hòa nguyên âm.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                is AiUiState.Error -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = grammarState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }

                is AiUiState.Success -> {
                    val result = grammarState.data

                    if (result.hasError && result.correctedSentence.isNotBlank()) {
                        item {
                            CorrectionBannerCard(
                                correctedSentence = result.correctedSentence,
                                reasonVi = result.errorReasonVi
                            )
                        }
                    }

                    item {
                        NaturalMeaningCard(result = result)
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Phân tích từng từ (${result.words.size} từ)",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                FilterChip(
                                    selected = tableViewMode,
                                    onClick = { tableViewMode = true },
                                    label = { Text("Bảng") },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Outlined.TableChart,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    modifier = Modifier.testTag("grammar_table_mode_chip")
                                )
                                FilterChip(
                                    selected = !tableViewMode,
                                    onClick = { tableViewMode = false },
                                    label = { Text("Thẻ") },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Outlined.ViewAgenda,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    modifier = Modifier.testTag("grammar_card_mode_chip")
                                )
                            }
                        }
                    }

                    if (tableViewMode) {
                        item {
                            GrammarScrollableTable(
                                words = result.words,
                                savedFinnishSet = savedFinnishSet,
                                onSaveWord = { row ->
                                    onSaveWord(row, result.extractedText, result.naturalMeaningVi)
                                }
                            )
                        }
                    } else {
                        itemsIndexed(result.words) { index, row ->
                            val keyWord = (row.baseForm.takeIf { it.isNotBlank() && it != "Chưa chắc" }
                                ?: row.formInSentence).lowercase()
                            WordGrammarDetailCard(
                                index = index + 1,
                                row = row,
                                alreadySaved = keyWord in savedFinnishSet,
                                onSave = {
                                    onSaveWord(row, result.extractedText, result.naturalMeaningVi)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CorrectionBannerCard(
    correctedSentence: String,
    reasonVi: String
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("grammar_correction_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.WarningAmber,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Gợi ý sửa lỗi tiếng Phần Lan",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = correctedSentence,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            if (reasonVi.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Lý do: $reasonVi",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun NaturalMeaningCard(result: GrammarAnalysisResult) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("grammar_meaning_card")
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            if (result.extractedText.isNotBlank()) {
                Text(
                    text = "CÂU TIẾNG PHẦN LAN",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = result.extractedText,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.15f))
                Spacer(modifier = Modifier.height(12.dp))
            }
            Text(
                text = "NGHĨA TIẾNG VIỆT TỰ NHIÊN",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = result.naturalMeaningVi,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            if (result.levelNoteVi.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                ) {
                    Text(
                        text = "💡 ${result.levelNoteVi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GrammarScrollableTable(
    words: List<WordGrammarRow>,
    savedFinnishSet: Set<String>,
    onSaveWord: (WordGrammarRow) -> Unit
) {
    val hScroll = rememberScrollState()
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("grammar_analysis_table")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "← Vuốt ngang để xem đủ 7 cột phân tích →",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            )
            Column(modifier = Modifier.horizontalScroll(hScroll)) {
                Row(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(vertical = 10.dp, horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TableHeaderCell("Từ trong câu", 112.dp)
                    TableHeaderCell("Perusmuoto", 112.dp)
                    TableHeaderCell("Loại từ", 96.dp)
                    TableHeaderCell("Cách / Dạng ĐT", 136.dp)
                    TableHeaderCell("Đuôi", 76.dp)
                    TableHeaderCell("k-p-t", 92.dp)
                    TableHeaderCell("Lý do dùng ở đây", 230.dp)
                    TableHeaderCell("Lưu", 52.dp)
                }
                words.forEachIndexed { idx, row ->
                    val keyWord = (row.baseForm.takeIf { it.isNotBlank() && it != "Chưa chắc" }
                        ?: row.formInSentence).lowercase()
                    val saved = keyWord in savedFinnishSet
                    val rowBg = if (idx % 2 == 0) {
                        MaterialTheme.colorScheme.surface
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                    }
                    Row(
                        modifier = Modifier
                            .background(rowBg)
                            .padding(vertical = 10.dp, horizontal = 10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        TableBodyCell(row.formInSentence, 112.dp, bold = true)
                        TableBodyCell(row.baseForm, 112.dp, accent = true)
                        TableBodyCell(row.wordType, 96.dp)
                        TableBodyCell(row.caseOrVerbForm, 136.dp)
                        Box(modifier = Modifier.width(76.dp).padding(end = 6.dp)) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = row.ending.ifBlank { "Không" },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                )
                            }
                        }
                        TableBodyCell(row.consonantGradation.ifBlank { "Không" }, 92.dp)
                        TableBodyCell(row.whyUsedHere, 230.dp)
                        Box(
                            modifier = Modifier.width(52.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            IconButton(
                                onClick = { if (!saved) onSaveWord(row) },
                                enabled = !saved,
                                modifier = Modifier.testTag("grammar_save_word_$idx")
                            ) {
                                Icon(
                                    imageVector = if (saved) Icons.Filled.Check else Icons.Filled.BookmarkAdd,
                                    contentDescription = if (saved) "Đã lưu từ" else "Lưu từ vào Từ của tôi",
                                    tint = if (saved) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                    if (idx < words.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                    }
                }
            }
        }
    }
}

@Composable
private fun TableHeaderCell(text: String, width: Dp) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .width(width)
            .padding(end = 8.dp)
    )
}

@Composable
private fun TableBodyCell(
    text: String,
    width: Dp,
    bold: Boolean = false,
    accent: Boolean = false
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        fontWeight = if (bold || accent) FontWeight.SemiBold else FontWeight.Normal,
        color = when {
            accent -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.onSurface
        },
        modifier = Modifier
            .width(width)
            .padding(end = 8.dp)
    )
}

@Composable
private fun WordGrammarDetailCard(
    index: Int,
    row: WordGrammarRow,
    alreadySaved: Boolean,
    onSave: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "$index. ${row.formInSentence}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = row.ending.ifBlank { "Không" },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = "Perusmuoto: ${row.baseForm} • ${row.wordType}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = { if (!alreadySaved) onSave() },
                    enabled = !alreadySaved,
                    modifier = Modifier.testTag("grammar_card_save_$index")
                ) {
                    Icon(
                        imageVector = if (alreadySaved) Icons.Filled.Check else Icons.Filled.BookmarkAdd,
                        contentDescription = if (alreadySaved) "Đã lưu" else "Lưu từ",
                        tint = if (alreadySaved) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Cách / Dạng ĐT", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(row.caseOrVerbForm, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Biến đổi k-p-t", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(row.consonantGradation.ifBlank { "Không" }, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = row.whyUsedHere,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
