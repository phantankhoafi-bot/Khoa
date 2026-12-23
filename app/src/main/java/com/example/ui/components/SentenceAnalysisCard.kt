package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MenuBook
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
import com.example.data.GrammarFormulaBank
import com.example.model.DeepSentenceAnalysis
import com.example.model.DeepWordAnalysis
import com.example.model.SentenceAnalysisSlot
import com.example.model.SentenceAnalysisStatus
import com.example.model.WordLinkGroup
import com.example.ui.theme.LinkGroupColors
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
    var activeGroupId by remember(slot.index) { mutableStateOf<Int?>(null) }
    var expandedWordIndex by remember(slot.index) { mutableStateOf<Int?>(0) }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, SuomiBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sentence_card_${slot.index}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // --- Top Sentence Control Row (matching Screenshot 2) ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "CÂU ${slot.index + 1}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (slot.analysis != null) {
                        Surface(
                            onClick = { showBreakdown = !showBreakdown },
                            shape = RoundedCornerShape(10.dp),
                            color = SuomiSurfaceElevated,
                            border = BorderStroke(1.dp, SuomiBorder),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("toggle_breakdown_${slot.index}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Science,
                                    contentDescription = null,
                                    tint = SuomiTealBright,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (showBreakdown) "Ẩn mổ xẻ" else "Mở mổ xẻ",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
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
                            tint = SuomiCyanPrimary
                        )
                    }
                    IconButton(
                        onClick = { onSpeakSlow(slot.originalSentence) },
                        modifier = Modifier.testTag("tts_slow_${slot.index}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SlowMotionVideo,
                            contentDescription = "Nghe tốc độ chậm",
                            tint = SuomiEmerald
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val analysis = slot.analysis
            if (analysis == null) {
                // Pending / Analyzing / Error state before analysis completes
                Text(
                    text = slot.originalSentence,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(10.dp))
                when (slot.status) {
                    SentenceAnalysisStatus.PENDING -> {
                        Text(
                            text = "⏳ Đang chờ đến lượt mổ xẻ...",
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
                                color = SuomiVioletAi
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = if (slot.status == SentenceAnalysisStatus.VERIFYING_PASS_2) {
                                    "🛡️ Bước 2/2: AI đang kiểm duyệt chéo ngữ pháp & K-P-T..."
                                } else {
                                    "🔬 Bước 1/2: Đang mổ xẻ cấu trúc, liên kết từ & từng đuôi..."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = SuomiTealBright
                            )
                        }
                    }

                    SentenceAnalysisStatus.ERROR -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = slot.errorMessage ?: "Phân tích câu này thất bại.",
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
                return@Column
            }

            // --- Interactive Colour-Coded Word Pills (Tap to highlight link group & open word) ---
            val activeGroup = analysis.wordLinks.firstOrNull { it.groupId == activeGroupId }
            val highlightedIndices = activeGroup?.wordIndices?.toSet().orEmpty()

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                analysis.words.forEach { word ->
                    val owningGroup = analysis.wordLinks.firstOrNull { word.index in it.wordIndices }
                    val groupColor = owningGroup?.let {
                        LinkGroupColors[it.groupId.mod(LinkGroupColors.size)]
                    } ?: SuomiBorder
                    val isHighlighted = word.index in highlightedIndices
                    val isSelectedWord = expandedWordIndex == word.index

                    Surface(
                        onClick = {
                            expandedWordIndex = word.index
                            activeGroupId = if (owningGroup != null && activeGroupId != owningGroup.groupId) {
                                owningGroup.groupId
                            } else if (owningGroup != null) {
                                owningGroup.groupId
                            } else {
                                null
                            }
                            showBreakdown = true
                        },
                        shape = RoundedCornerShape(10.dp),
                        color = when {
                            isHighlighted -> groupColor.copy(alpha = 0.28f)
                            isSelectedWord -> SuomiCyanPrimary.copy(alpha = 0.20f)
                            else -> SuomiSurfaceElevated
                        },
                        border = BorderStroke(
                            width = if (isHighlighted || isSelectedWord) 2.dp else 1.dp,
                            color = if (owningGroup != null) groupColor.copy(alpha = if (isHighlighted) 1f else 0.65f) else SuomiBorder
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("word_pill_${slot.index}_${word.index}")
                    ) {
                        Text(
                            text = word.wordInSentence,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = if (isHighlighted || isSelectedWord) FontWeight.Bold else FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Show active Word Link callout immediately below word pills when a linked word is tapped
            AnimatedVisibility(visible = activeGroup != null) {
                activeGroup?.let { group ->
                    val gColor = LinkGroupColors[group.groupId.mod(LinkGroupColors.size)]
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = gColor.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, gColor.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "🔗 ${group.labelVi}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = gColor
                                )
                                Text(
                                    text = "Bỏ chọn",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier
                                        .clickable { activeGroupId = null }
                                        .padding(4.dp)
                                )
                            }
                            if (group.headWord.isNotBlank()) {
                                Text(
                                    text = "Từ trung tâm / chi phối: ${group.headWord}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White
                                )
                            }
                            Text(
                                text = group.relationVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- 1. Natural Translation + Literal Chunk-by-Chunk Translation ---
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = SuomiSurfaceInput,
                border = BorderStroke(1.dp, SuomiBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "🇻🇳 Dịch tự nhiên",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuomiTealBright
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = analysis.naturalTranslationVi,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )

                    if (analysis.literalChunks.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider(color = SuomiBorder)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "🧩 Dịch sát từng cụm (theo đúng trật tự tiếng Phần Lan)",
                            style = MaterialTheme.typography.labelSmall,
                            color = SuomiAmber
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            analysis.literalChunks.forEach { chunk ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = SuomiSurfaceElevated,
                                    border = BorderStroke(1.dp, SuomiBorder)
                                ) {
                                    Column(modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)) {
                                        Text(
                                            text = chunk.finnishChunk,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                        Text(
                                            text = chunk.vietnameseGloss,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SuomiTealBright
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = showBreakdown) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // --- Verification & Retry Banner (matching Screenshot 2) ---
                    VerificationBanner(
                        slotIndex = slot.index,
                        analysis = analysis,
                        isBusy = slot.status == SentenceAnalysisStatus.ANALYZING_PASS_1 ||
                            slot.status == SentenceAnalysisStatus.VERIFYING_PASS_2,
                        onRetry = { onRetrySentence(slot.index) }
                    )

                    // --- 2. Sentence Structure ---
                    StructureSectionCard(analysis)

                    // --- 3. Colour-Coded Word Links Section ---
                    if (analysis.wordLinks.isNotEmpty()) {
                        WordLinksSection(
                            links = analysis.wordLinks,
                            words = analysis.words,
                            activeGroupId = activeGroupId,
                            onSelectGroup = { gid ->
                                activeGroupId = if (activeGroupId == gid) null else gid
                            }
                        )
                    }

                    // --- 4. EVERY WORD Deep Breakdown ---
                    EveryWordBreakdownSection(
                        slotIndex = slot.index,
                        analysis = analysis,
                        expandedWordIndex = expandedWordIndex,
                        savedFinnishSet = savedFinnishSet,
                        onToggleExpand = { idx ->
                            expandedWordIndex = if (expandedWordIndex == idx) null else idx
                        },
                        onSaveWord = { w ->
                            onSaveWord(w, analysis.originalSentence, analysis.naturalTranslationVi)
                        }
                    )

                    // --- 5. Grammar Points Linked to Công thức ---
                    if (analysis.grammarPoints.isNotEmpty()) {
                        GrammarPointsSection(
                            analysis = analysis,
                            onOpenFormula = onOpenFormula
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VerificationBanner(
    slotIndex: Int,
    analysis: DeepSentenceAnalysis,
    isBusy: Boolean,
    onRetry: () -> Unit
) {
    val bgColor = if (analysis.hasDoubt) SuomiAmberContainer else SuomiEmeraldContainer
    val borderColor = if (analysis.hasDoubt) SuomiAmber else SuomiEmerald
    val textColor = if (analysis.hasDoubt) SuomiOnAmberContainer else SuomiOnEmeraldContainer

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🔬 PHÂN TÍCH CHUYÊN SÂU (2 LỚP AI)",
                style = MaterialTheme.typography.labelLarge,
                color = SuomiTealBright
            )
            Surface(
                onClick = { if (!isBusy) onRetry() },
                shape = RoundedCornerShape(999.dp),
                color = SuomiVioletAi,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("reanalyze_sentence_$slotIndex")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "AI mổ xẻ lại",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White
                    )
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = bgColor,
            border = BorderStroke(1.dp, borderColor.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(11.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (analysis.hasDoubt) Icons.Filled.WarningAmber else Icons.Filled.VerifiedUser,
                        contentDescription = null,
                        tint = borderColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = buildString {
                            append(if (analysis.verifiedBySecondPass) "Đã kiểm duyệt 2 lớp · " else "Lớp 1 · ")
                            append(analysis.modelUsedLabel)
                            if (analysis.hasDoubt) append(" · Có mục Chưa chắc")
                        },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                }
                if (analysis.verificationNoteVi.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = analysis.verificationNoteVi,
                        style = MaterialTheme.typography.bodySmall,
                        color = textColor.copy(alpha = 0.92f)
                    )
                }
                if (analysis.correctionsFromSecondPass.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    analysis.correctionsFromSecondPass.forEach { fix ->
                        Text(
                            text = "• Đã tự sửa ở bước kiểm duyệt: $fix",
                            style = MaterialTheme.typography.bodySmall,
                            color = SuomiOnAmberContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StructureSectionCard(analysis: DeepSentenceAnalysis) {
    val st = analysis.structure
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiSurfaceInput,
        border = BorderStroke(1.dp, SuomiBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "🏗️ 2. CẤU TRÚC CÂU",
                style = MaterialTheme.typography.labelLarge,
                color = SuomiCyanPrimary
            )
            if (st.sentenceType.isNotBlank()) {
                StructureRow("Loại câu", st.sentenceType)
            }
            if (st.clauses.isNotEmpty()) {
                StructureRow("Mệnh đề / Cụm", st.clauses.joinToString(" | "))
            }
            if (st.subject.isNotBlank()) {
                StructureRow("Chủ ngữ (Subjekti)", st.subject)
            }
            if (st.verbChain.isNotBlank()) {
                StructureRow("Chuỗi động từ", st.verbChain)
            }
            if (st.obj.isNotBlank()) {
                StructureRow("Tân ngữ (Objekti)", st.obj)
            }
            if (st.adverbials.isNotBlank()) {
                StructureRow("Trạng ngữ", st.adverbials)
            }
        }
    }
}

@Composable
private fun StructureRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = SuomiAmber
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun WordLinksSection(
    links: List<WordLinkGroup>,
    words: List<DeepWordAnalysis>,
    activeGroupId: Int?,
    onSelectGroup: (Int) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiSurfaceInput,
        border = BorderStroke(1.dp, SuomiBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Link,
                    contentDescription = null,
                    tint = SuomiTealBright,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "3. LIÊN KẾT TỪ (Chạm nhóm để tô sáng câu trên)",
                    style = MaterialTheme.typography.labelLarge,
                    color = SuomiTealBright
                )
            }
            links.forEach { link ->
                val color = LinkGroupColors[link.groupId.mod(LinkGroupColors.size)]
                val selected = activeGroupId == link.groupId
                val linkedText = link.wordIndices.mapNotNull { idx ->
                    words.firstOrNull { it.index == idx }?.wordInSentence
                }.joinToString(" + ")

                Surface(
                    onClick = { onSelectGroup(link.groupId) },
                    shape = RoundedCornerShape(12.dp),
                    color = if (selected) color.copy(alpha = 0.22f) else SuomiSurfaceElevated,
                    border = BorderStroke(if (selected) 2.dp else 1.dp, color.copy(alpha = if (selected) 1f else 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("word_link_group_${link.groupId}")
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = link.labelVi,
                                style = MaterialTheme.typography.titleSmall,
                                color = color
                            )
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = color.copy(alpha = 0.18f)
                            ) {
                                Text(
                                    text = linkedText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = link.relationVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EveryWordBreakdownSection(
    slotIndex: Int,
    analysis: DeepSentenceAnalysis,
    expandedWordIndex: Int?,
    savedFinnishSet: Set<String>,
    onToggleExpand: (Int) -> Unit,
    onSaveWord: (DeepWordAnalysis) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiSurfaceInput,
        border = BorderStroke(1.dp, SuomiBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "🧬 4. MỔ XẺ TỪNG TỪ (${analysis.words.size}/${analysis.words.size} từ · chạm để mở chi tiết / lưu Ôn)",
                style = MaterialTheme.typography.labelLarge,
                color = SuomiTealBright
            )
            Spacer(modifier = Modifier.height(8.dp))

            analysis.words.forEachIndexed { idx, word ->
                val isExpanded = expandedWordIndex == word.index
                val baseLookup = word.baseForm.takeIf { it.isNotBlank() && !it.equals("Chưa chắc", ignoreCase = true) }
                    ?: word.wordInSentence
                val alreadySaved = baseLookup.trim().lowercase() in savedFinnishSet

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleExpand(word.index) }
                        .padding(vertical = 8.dp)
                        .testTag("word_row_${slotIndex}_${word.index}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = word.wordInSentence,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = " → gốc: ${word.baseForm}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SuomiTealBright
                                )
                            }
                            if (word.vietnameseGloss.isNotBlank()) {
                                Text(
                                    text = word.vietnameseGloss,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.88f)
                                )
                            }
                            Text(
                                text = "📌 ${word.wordType} | ${word.grammarForm}",
                                style = MaterialTheme.typography.bodySmall,
                                color = SuomiAmber
                            )
                            if (word.uncertain) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = SuomiAmberContainer,
                                    border = BorderStroke(1.dp, SuomiAmber)
                                ) {
                                    Text(
                                        text = "⚠️ Chưa chắc — cần kiểm tra lại",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SuomiOnAmberContainer,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        IconButton(
                            onClick = { if (!alreadySaved) onSaveWord(word) },
                            enabled = !alreadySaved,
                            modifier = Modifier.testTag("save_deep_word_${slotIndex}_${word.index}")
                        ) {
                            Icon(
                                imageVector = if (alreadySaved) Icons.Filled.Check else Icons.Filled.BookmarkAdd,
                                contentDescription = if (alreadySaved) "Đã lưu vào Ôn" else "Lưu từ vào Ôn",
                                tint = if (alreadySaved) SuomiEmerald else SuomiCyanPrimary
                            )
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = if (isExpanded) "Thu gọn" else "Mở rộng chi tiết",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp)
                                .background(SuomiSurfaceElevated, RoundedCornerShape(12.dp))
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            // Stem + Separate Endings Pills
                            Text(
                                text = "Tách thân & từng đuôi:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = SuomiCyanPrimary.copy(alpha = 0.22f),
                                    border = BorderStroke(1.dp, SuomiCyanPrimary)
                                ) {
                                    Text(
                                        text = "Thân: ${word.stem.ifBlank { word.baseForm }}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                if (word.endings.isEmpty()) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = SuomiSurfaceInput
                                    ) {
                                        Text(
                                            text = "Không đuôi (từ gốc)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                } else {
                                    word.endings.forEach { end ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = SuomiVioletAi.copy(alpha = 0.28f),
                                            border = BorderStroke(1.dp, SuomiVioletAi)
                                        ) {
                                            Text(
                                                text = "+ $end",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            DetailLine("Biến âm K-P-T", word.consonantGradation.ifBlank { "Không" })
                            DetailLine("Từ gây ra dạng này", word.causedByWord.ifBlank { "Vai trò ngữ pháp trực tiếp" })
                            DetailLine("Tại sao dùng ở đây", word.whyUsedHere)
                            if (word.contrastiveMeaning.isNotBlank()) {
                                DetailLine("Nếu dùng dạng khác", word.contrastiveMeaning)
                            }
                            if (word.similarExample.isNotBlank()) {
                                DetailLine("Ví dụ tương tự", word.similarExample)
                            }
                        }
                    }
                }
                if (idx < analysis.words.lastIndex) {
                    HorizontalDivider(color = SuomiBorder.copy(alpha = 0.65f))
                }
            }
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.labelSmall,
            color = SuomiTealBright,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GrammarPointsSection(
    analysis: DeepSentenceAnalysis,
    onOpenFormula: (GrammarFormula) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiSurfaceInput,
        border = BorderStroke(1.dp, SuomiBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.MenuBook,
                    contentDescription = null,
                    tint = SuomiVioletAi,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "📐 5. ĐIỂM NGỮ PHÁP (Gắn kho Công thức)",
                    style = MaterialTheme.typography.labelLarge,
                    color = SuomiVioletAi
                )
            }
            analysis.grammarPoints.forEachIndexed { idx, gp ->
                val matched = GrammarFormulaBank.findByIdOrKeyword(gp.formulaId.ifBlank { gp.titleVi })
                Surface(
                    onClick = {
                        val target = matched ?: GrammarFormula(
                            id = "custom_$idx",
                            level = "B1",
                            category = "Ngữ pháp báo chí",
                            titleVi = gp.titleVi,
                            rulePattern = "Xem cách dùng trực tiếp trong câu",
                            memoryTipVi = gp.explanationInSentenceVi,
                            examples = listOf(analysis.originalSentence to analysis.naturalTranslationVi)
                        )
                        onOpenFormula(target)
                    },
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiSurfaceElevated,
                    border = BorderStroke(1.dp, SuomiVioletAi.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("grammar_point_chip_$idx")
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = gp.titleVi,
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = if (matched != null) "Mở Công thức →" else "Xem chi tiết →",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuomiTealBright
                            )
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = gp.explanationInSentenceVi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
