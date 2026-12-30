package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GrammarFormula
import com.example.model.DeepWordAnalysis
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiAmberContainer
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiOnAmberContainer
import com.example.ui.theme.SuomiOnEmeraldContainer
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SentenceAnalysisCard(
    slot: SentenceAnalysisSlot,
    savedFinnishSet: Set<String>,
    onSpeakNormal: (String) -> Unit,
    onSpeakSlow: (String) -> Unit,
    onRetrySentence: (Int) -> Unit,
    onSaveWord: (DeepWordAnalysis, String, String) -> Unit,
    onOpenFormula: (GrammarFormula) -> Unit
) {
    var showBreakdown by remember(slot.index) { mutableStateOf(true) }
    var expandedWordIndex by remember(slot.index) { mutableStateOf<Int?>(null) }

    val blockAccent = when (slot.status) {
        SentenceAnalysisStatus.DONE -> VoxelGrassGreen
        SentenceAnalysisStatus.ERROR -> MaterialTheme.colorScheme.error
        SentenceAnalysisStatus.ANALYZING_PASS_1,
        SentenceAnalysisStatus.VERIFYING_PASS_2 -> VoxelDiamond
        SentenceAnalysisStatus.PENDING -> SuomiBorder
    }

    VoxelBlockCard(
        accentColor = blockAccent,
        modifier = Modifier.testTag("sentence_card_${slot.index}")
    ) {
        // --- Header Row ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = if (slot.status == SentenceAnalysisStatus.DONE) VoxelGrassDark.copy(alpha = 0.85f) else SuomiSurfaceElevated,
                border = BorderStroke(1.dp, blockAccent.copy(alpha = 0.7f))
            ) {
                Text(
                    text = "🧱 KHỐI CÂU ${slot.index + 1}",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                if (slot.analysis != null) {
                    Surface(
                        onClick = { showBreakdown = !showBreakdown },
                        shape = RoundedCornerShape(8.dp),
                        color = SuomiSurfaceElevated,
                        border = BorderStroke(1.dp, SuomiBorder),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_breakdown_${slot.index}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Science,
                                contentDescription = null,
                                tint = SuomiTealBright,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (showBreakdown) "Thu gọn" else "Mở mổ xẻ",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }
                IconButton(
                    onClick = { onSpeakNormal(slot.originalSentence) },
                    modifier = Modifier.testTag("tts_normal_${slot.index}")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Nghe tốc độ chuẩn",
                        tint = VoxelDiamond
                    )
                }
                IconButton(
                    onClick = { onSpeakSlow(slot.originalSentence) },
                    modifier = Modifier.testTag("tts_slow_${slot.index}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.SlowMotionVideo,
                        contentDescription = "Nghe tốc độ chậm",
                        tint = VoxelGrassGreen
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        val analysis = slot.analysis
        if (analysis == null) {
            Text(
                text = slot.originalSentence,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(10.dp))
            when (slot.status) {
                SentenceAnalysisStatus.PENDING -> {
                    Text(
                        text = "⏳ Đang xếp hàng mổ xẻ đồng loạt...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                SentenceAnalysisStatus.ANALYZING_PASS_1,
                SentenceAnalysisStatus.VERIFYING_PASS_2 -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = VoxelDiamond
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = slot.stageMessage.ifBlank {
                                if (slot.status == SentenceAnalysisStatus.VERIFYING_PASS_2) {
                                    "🛡️ Bước 2/2: AI kiểm duyệt nhanh từ gốc & K-P-T..."
                                } else {
                                    "⛏️ Đang đào cấu trúc & phân tích từng từ..."
                                }
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = VoxelDiamond
                        )
                    }
                }

                SentenceAnalysisStatus.ERROR -> {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = slot.errorMessage ?: "Phân tích câu này gặp trục trặc.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = { onRetrySentence(slot.index) },
                                colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                modifier = Modifier.testTag("retry_sentence_${slot.index}")
                            ) {
                                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Thử mổ xẻ lại câu này")
                            }
                        }
                    }
                }

                SentenceAnalysisStatus.DONE -> Unit
            }
            return@VoxelBlockCard
        }

        // --- Tap-friendly Voxel Word Blocks (Tap any word to open its Mục 4 detail) ---
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            analysis.words.forEach { word ->
                val isSelected = expandedWordIndex == word.index
                val chipBorder = when {
                    word.uncertain -> SuomiAmber
                    isSelected -> VoxelGold
                    else -> VoxelDiamond.copy(alpha = 0.55f)
                }
                val chipBg = when {
                    isSelected -> VoxelGold.copy(alpha = 0.18f)
                    else -> SuomiSurfaceInput
                }
                Surface(
                    onClick = {
                        expandedWordIndex = if (expandedWordIndex == word.index) null else word.index
                        showBreakdown = true
                    },
                    shape = RoundedCornerShape(8.dp),
                    color = chipBg,
                    border = BorderStroke(if (isSelected) 2.dp else 1.dp, chipBorder),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(
                        text = word.wordInSentence,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) VoxelGold else Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Natural Vietnamese Translation (Compact) ---
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFF0A1624),
            border = BorderStroke(1.dp, VoxelDiamond.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "🇻🇳 ${analysis.naturalTranslationVi}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = Color.White,
                modifier = Modifier.padding(12.dp)
            )
        }

        AnimatedVisibility(visible = showBreakdown) {
            Column(
                modifier = Modifier.padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // --- Compact Verification Badge + Re-run button ---
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (analysis.hasDoubt) SuomiAmberContainer else SuomiEmeraldContainer,
                        border = BorderStroke(
                            1.dp,
                            if (analysis.hasDoubt) SuomiAmber else VoxelGrassGreen.copy(alpha = 0.7f)
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (analysis.hasDoubt) Icons.Filled.WarningAmber else Icons.Filled.VerifiedUser,
                                contentDescription = null,
                                tint = if (analysis.hasDoubt) SuomiAmber else VoxelGrassGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (analysis.verifiedBySecondPass) {
                                    "Đã kiểm 2 lớp · ${analysis.modelUsedLabel}"
                                } else {
                                    analysis.modelUsedLabel
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (analysis.hasDoubt) SuomiOnAmberContainer else SuomiOnEmeraldContainer
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        onClick = { onRetrySentence(slot.index) },
                        shape = RoundedCornerShape(8.dp),
                        color = SuomiVioletAi,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("rerun_sentence_${slot.index}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Mổ lại", style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // ======================================================
                // MỤC 2: CẤU TRÚC CÂU (Gọn gàng, dễ quét)
                // ======================================================
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiSurfaceInput,
                    border = BorderStroke(1.5.dp, VoxelDiamond.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = "🧱 2. CẤU TRÚC CÂU",
                            style = MaterialTheme.typography.labelLarge,
                            color = VoxelDiamond,
                            fontWeight = FontWeight.ExtraBold
                        )
                        if (analysis.structure.sentenceType.isNotBlank()) {
                            StructureRow("Loại câu", analysis.structure.sentenceType)
                        }
                        if (analysis.structure.subject.isNotBlank()) {
                            StructureRow("Chủ ngữ", analysis.structure.subject)
                        }
                        if (analysis.structure.verbChain.isNotBlank()) {
                            StructureRow("Động từ", analysis.structure.verbChain)
                        }
                        if (analysis.structure.obj.isNotBlank()) {
                            StructureRow("Tân ngữ", analysis.structure.obj)
                        }
                        if (analysis.structure.adverbials.isNotBlank()) {
                            StructureRow("Trạng ngữ", analysis.structure.adverbials)
                        }
                    }
                }

                // ======================================================
                // MỤC 4: PHÂN TÍCH TỪNG TỪ (Súc tích · Chạm để mở & Lưu Rương từ)
                // ======================================================
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiSurfaceInput,
                    border = BorderStroke(1.5.dp, VoxelGrassGreen.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "⛏️ 4. PHÂN TÍCH TỪNG TỪ (${analysis.words.size} từ)",
                                style = MaterialTheme.typography.labelLarge,
                                color = VoxelGrassGreen,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "Chạm từ để xem · 💎 lưu Anki",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        analysis.words.forEachIndexed { idx, word ->
                            val finnishKey = word.baseForm
                                .takeIf { it.isNotBlank() && !it.equals("Chưa chắc", ignoreCase = true) }
                                ?: word.wordInSentence
                            val isSaved = finnishKey.lowercase() in savedFinnishSet ||
                                word.wordInSentence.lowercase() in savedFinnishSet
                            val isExpanded = expandedWordIndex == word.index

                            ConciseWordRow(
                                word = word,
                                isSaved = isSaved,
                                isExpanded = isExpanded,
                                onToggleExpand = {
                                    expandedWordIndex = if (isExpanded) null else word.index
                                },
                                onSaveClick = {
                                    onSaveWord(word, analysis.originalSentence, analysis.naturalTranslationVi)
                                }
                            )
                            if (idx < analysis.words.lastIndex) {
                                HorizontalDivider(color = SuomiBorder.copy(alpha = 0.45f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StructureRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = VoxelGold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White,
            modifier = Modifier.weight(1f)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConciseWordRow(
    word: DeepWordAnalysis,
    isSaved: Boolean,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    onSaveClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = word.wordInSentence,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    if (word.baseForm.isNotBlank()) {
                        Text(
                            text = "→ ${word.baseForm}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (word.uncertain) SuomiAmber else VoxelGrassGreen
                        )
                    }
                }
                if (word.vietnameseGloss.isNotBlank()) {
                    Text(
                        text = word.vietnameseGloss,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1)
                    )
                }
                Text(
                    text = "📌 ${word.wordType}${if (word.grammarForm.isNotBlank()) " · ${word.grammarForm}" else ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = VoxelGold
                )
            }

            IconButton(
                onClick = onSaveClick,
                modifier = Modifier.testTag("save_deep_word_${word.index}")
            ) {
                Icon(
                    imageVector = if (isSaved) Icons.Filled.Check else Icons.Filled.BookmarkAdd,
                    contentDescription = if (isSaved) "Đã lưu vào Rương từ" else "Lưu từ vào Rương từ Anki",
                    tint = if (isSaved) VoxelGrassGreen else VoxelDiamond
                )
            }
            Icon(
                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = if (isExpanded) "Thu gọn" else "Xem chi tiết",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }

        AnimatedVisibility(visible = isExpanded) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SuomiSurfaceElevated,
                border = BorderStroke(1.dp, SuomiBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Stem + Separate Endings as tactile voxel blocks
                    if (word.stem.isNotBlank() || word.endings.isNotEmpty()) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (word.stem.isNotBlank()) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = SuomiCyanPrimary.copy(alpha = 0.22f),
                                    border = BorderStroke(1.dp, VoxelDiamond)
                                ) {
                                    Text(
                                        text = "Thân: ${word.stem}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            word.endings.forEach { ending ->
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = SuomiVioletAi.copy(alpha = 0.28f),
                                    border = BorderStroke(1.dp, VoxelAmethyst)
                                ) {
                                    Text(
                                        text = "+ $ending",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (word.consonantGradation.isNotBlank() && !word.consonantGradation.equals("Không", ignoreCase = true)) {
                        CompactDetailLine("K-P-T", word.consonantGradation, VoxelGold)
                    }
                    if (word.causedByWord.isNotBlank()) {
                        CompactDetailLine("Do từ", word.causedByWord, VoxelDiamond)
                    }
                    if (word.whyUsedHere.isNotBlank()) {
                        CompactDetailLine("Lý do", word.whyUsedHere, VoxelGrassGreen)
                    }
                    if (word.similarExample.isNotBlank()) {
                        CompactDetailLine("Ví dụ", word.similarExample, Color(0xFF93C5FD))
                    }
                }
            }
        }
    }
}

@Composable
private fun CompactDetailLine(label: String, value: String, labelColor: Color) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = labelColor
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White,
            modifier = Modifier.weight(1f)
        )
    }
}
