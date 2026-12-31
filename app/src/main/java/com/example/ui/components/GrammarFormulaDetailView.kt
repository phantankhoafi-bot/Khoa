package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.GrammarFormulaDetail
import com.example.data.GrammarInflectionTable
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi

/**
 * Renders rich 9-section collapsible accordion view for a GrammarFormulaDetail.
 * Works seamlessly inside both TodayScreen (GrammarFormulaCard) and SuomiVietApp's ModalBottomSheet.
 * Every table uses proportional weights + soft wrap so it fits narrow phone screens cleanly.
 */
@Composable
fun GrammarFormulaDetailSections(
    detail: GrammarFormulaDetail,
    onSpeakFinnish: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Track which accordion section keys are currently expanded (Section 1 open by default)
    val sectionKeys = remember(detail.formulaId) {
        buildList {
            if (detail.meaningAndUsageVi.isNotBlank()) add("meaning")
            if (detail.formationSteps.isNotEmpty()) add("formation")
            if (detail.tables.isNotEmpty()) add("tables")
            if (detail.exceptionsVi.isNotEmpty()) add("exceptions")
            if (detail.richExamples.isNotEmpty()) add("examples")
            if (detail.commonMistakes.isNotEmpty()) add("mistakes")
            if (detail.comparisons.isNotEmpty()) add("comparisons")
            if (detail.registerComparisonVi.isNotBlank() || detail.registerPairs.isNotEmpty()) add("register")
            if (detail.memoryTipDetailedVi.isNotBlank() || detail.selfCheckQuestions.isNotEmpty()) add("quiz")
        }
    }
    val expandedState = remember(detail.formulaId) {
        mutableStateMapOf<String, Boolean>().apply {
            sectionKeys.forEachIndexed { idx, key -> put(key, idx == 0) }
        }
    }
    val revealedAnswers = remember(detail.formulaId) {
        mutableStateMapOf<Int, Boolean>()
    }

    val allExpanded = sectionKeys.isNotEmpty() && sectionKeys.all { expandedState[it] == true }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Quick expand/collapse all bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Chi tiết chuẩn (${sectionKeys.size} mục · bấm từng mục để mở)",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            OutlinedButton(
                onClick = {
                    val target = !allExpanded
                    sectionKeys.forEach { expandedState[it] = target }
                },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("grammar_detail_toggle_all_${detail.formulaId}")
            ) {
                Text(
                    text = if (allExpanded) "Thu gọn hết" else "Mở tất cả",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // 1. Nghĩa và khi nào dùng
        if (detail.meaningAndUsageVi.isNotBlank()) {
            GrammarAccordionSection(
                title = "1. Nghĩa & khi nào dùng",
                accent = SuomiCyanPrimary,
                expanded = expandedState["meaning"] == true,
                onToggle = { expandedState["meaning"] = !(expandedState["meaning"] == true) },
                testTag = "sec_meaning_${detail.formulaId}"
            ) {
                Text(
                    text = parseInlineBold(detail.meaningAndUsageVi, MaterialTheme.colorScheme.onSurface),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 19.sp
                )
            }
        }

        // 2. Cách tạo từng bước
        if (detail.formationSteps.isNotEmpty()) {
            GrammarAccordionSection(
                title = "2. Cách tạo từng bước",
                accent = SuomiTealBright,
                expanded = expandedState["formation"] == true,
                onToggle = { expandedState["formation"] = !(expandedState["formation"] == true) },
                testTag = "sec_formation_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    detail.formationSteps.forEach { step ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = step.titleVi,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiTealBright
                                )
                                Text(
                                    text = parseInlineBold(step.detailVi, MaterialTheme.colorScheme.onSurface),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. Bảng biến đổi (vừa màn hình điện thoại)
        if (detail.tables.isNotEmpty()) {
            GrammarAccordionSection(
                title = "3. Bảng biến đổi (${detail.tables.size} bảng)",
                accent = SuomiVioletAi,
                expanded = expandedState["tables"] == true,
                onToggle = { expandedState["tables"] = !(expandedState["tables"] == true) },
                testTag = "sec_tables_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    detail.tables.forEach { table ->
                        PhoneFriendlyGrammarTable(table = table)
                    }
                }
            }
        }

        // 4. Ngoại lệ, bất quy tắc
        if (detail.exceptionsVi.isNotEmpty()) {
            GrammarAccordionSection(
                title = "4. Ngoại lệ & bất quy tắc (${detail.exceptionsVi.size})",
                accent = SuomiAmber,
                expanded = expandedState["exceptions"] == true,
                onToggle = { expandedState["exceptions"] = !(expandedState["exceptions"] == true) },
                testTag = "sec_exceptions_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    detail.exceptionsVi.forEach { item ->
                        Text(
                            text = parseInlineBold("• $item", SuomiAmber),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        // 5. 6 ví dụ từ dễ đến khó (tô đậm + nút nghe)
        if (detail.richExamples.isNotEmpty()) {
            GrammarAccordionSection(
                title = "5. Ví dụ từ dễ đến khó (${detail.richExamples.size} câu)",
                accent = SuomiEmerald,
                expanded = expandedState["examples"] == true,
                onToggle = { expandedState["examples"] = !(expandedState["examples"] == true) },
                testTag = "sec_examples_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    detail.richExamples.forEachIndexed { idx, ex ->
                        val diffColor = when {
                            ex.difficultyVi.contains("Dễ", ignoreCase = true) -> SuomiEmerald
                            ex.difficultyVi.contains("Trung", ignoreCase = true) -> SuomiAmber
                            else -> SuomiVioletAi
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 10.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = diffColor.copy(alpha = 0.16f)
                                    ) {
                                        Text(
                                            text = "Ví dụ ${idx + 1} · ${ex.difficultyVi}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = diffColor,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Text(
                                        text = parseInlineBold(ex.finnishMarked, SuomiTealBright),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = ex.vietnamese,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (ex.noteVi.isNotBlank()) {
                                        Text(
                                            text = "→ ${ex.noteVi}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuomiCyanPrimary
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = { onSpeakFinnish(ex.plainFinnish) },
                                    modifier = Modifier.testTag("ex_tts_${detail.formulaId}_$idx")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Nghe ví dụ ${idx + 1}",
                                        tint = SuomiCyanPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 6. Lỗi người Việt hay gặp
        if (detail.commonMistakes.isNotEmpty()) {
            GrammarAccordionSection(
                title = "6. Lỗi người Việt hay gặp (${detail.commonMistakes.size})",
                accent = SuomiRose,
                expanded = expandedState["mistakes"] == true,
                onToggle = { expandedState["mistakes"] = !(expandedState["mistakes"] == true) },
                testTag = "sec_mistakes_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    detail.commonMistakes.forEach { m ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SuomiRose.copy(alpha = 0.08f),
                            border = BorderStroke(1.dp, SuomiRose.copy(alpha = 0.28f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "❌ ${m.wrongFi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SuomiRose
                                )
                                Text(
                                    text = "✅ ${m.rightFi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiEmerald
                                )
                                Text(
                                    text = m.reasonVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        // 7. Phân biệt với cấu trúc dễ nhầm
        if (detail.comparisons.isNotEmpty()) {
            GrammarAccordionSection(
                title = "7. Phân biệt với cấu trúc dễ nhầm",
                accent = SuomiCyanPrimary,
                expanded = expandedState["comparisons"] == true,
                onToggle = { expandedState["comparisons"] = !(expandedState["comparisons"] == true) },
                testTag = "sec_comparisons_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    detail.comparisons.forEach { c ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = c.otherStructureVi,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiCyanPrimary
                                )
                                Text(
                                    text = c.differenceVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (c.exampleFi.isNotBlank()) {
                                    Text(
                                        text = parseInlineBold(c.exampleFi, SuomiTealBright),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                if (c.exampleVi.isNotBlank()) {
                                    Text(
                                        text = c.exampleVi,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 8. Văn viết (kirjakieli) vs văn nói (puhekieli)
        if (detail.registerComparisonVi.isNotBlank() || detail.registerPairs.isNotEmpty()) {
            GrammarAccordionSection(
                title = "8. Văn viết (kirjakieli) vs. Văn nói (puhekieli)",
                accent = SuomiVioletAi,
                expanded = expandedState["register"] == true,
                onToggle = { expandedState["register"] = !(expandedState["register"] == true) },
                testTag = "sec_register_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (detail.registerComparisonVi.isNotBlank()) {
                        Text(
                            text = parseInlineBold(detail.registerComparisonVi, MaterialTheme.colorScheme.onSurface),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 18.sp
                        )
                    }
                    if (detail.registerPairs.isNotEmpty()) {
                        PhoneFriendlyGrammarTable(
                            table = GrammarInflectionTable(
                                titleVi = "So sánh nhanh Kirjakieli ↔ Puhekieli",
                                headers = listOf("Văn viết (Kirjakieli)", "Văn nói (Puhekieli)"),
                                rows = detail.registerPairs.map { (k, p) -> listOf(k, p) }
                            )
                        )
                    }
                }
            }
        }

        // 9. Mẹo nhớ + 3 câu tự kiểm tra có đáp án
        if (detail.memoryTipDetailedVi.isNotBlank() || detail.selfCheckQuestions.isNotEmpty()) {
            GrammarAccordionSection(
                title = "9. Mẹo nhớ & Tự kiểm tra (${detail.selfCheckQuestions.size} câu)",
                accent = SuomiEmerald,
                expanded = expandedState["quiz"] == true,
                onToggle = { expandedState["quiz"] = !(expandedState["quiz"] == true) },
                testTag = "sec_quiz_${detail.formulaId}"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (detail.memoryTipDetailedVi.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SuomiAmber.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = parseInlineBold(detail.memoryTipDetailedVi, SuomiAmber),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 18.sp,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    detail.selfCheckQuestions.forEachIndexed { idx, q ->
                        val isRevealed = revealedAnswers[idx] == true
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = q.promptVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                OutlinedButton(
                                    onClick = { revealedAnswers[idx] = !isRevealed },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("self_check_toggle_${detail.formulaId}_$idx")
                                ) {
                                    Icon(
                                        imageVector = if (isRevealed) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = if (isRevealed) "Ẩn đáp án" else "Xem đáp án",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                AnimatedVisibility(visible = isRevealed) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = SuomiEmerald.copy(alpha = 0.14f),
                                        border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.4f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(3.dp)
                                        ) {
                                            Text(
                                                text = "✅ Đáp án: ${q.answerFi}",
                                                style = MaterialTheme.typography.bodySmall,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = SuomiEmerald
                                            )
                                            Text(
                                                text = q.explanationVi,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GrammarAccordionSection(
    title: String,
    accent: Color,
    expanded: Boolean,
    onToggle: () -> Unit,
    testTag: String,
    content: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            width = 1.dp,
            color = if (expanded) accent.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Surface(
                onClick = onToggle,
                color = if (expanded) accent.copy(alpha = 0.12f) else Color.Transparent,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag(testTag)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (expanded) accent else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "Thu gọn $title" else "Mở $title",
                        tint = if (expanded) accent else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 12.dp)
                ) {
                    content()
                }
            }
        }
    }
}

@Composable
private fun PhoneFriendlyGrammarTable(
    table: GrammarInflectionTable
) {
    val colCount = table.headers.size.coerceAtLeast(1)
    // Assign balanced weights so narrow 1st column (e.g. "Ngôi") doesn't waste space on phones
    val weights = when (colCount) {
        2 -> listOf(1f, 1f)
        3 -> listOf(0.85f, 1.05f, 1.1f)
        4 -> listOf(0.8f, 1f, 1f, 1f)
        else -> List(colCount) { 1f }
    }

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            if (table.titleVi.isNotBlank()) {
                Text(
                    text = table.titleVi,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = SuomiVioletAi,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                )
            }
            // Header row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SuomiVioletAi.copy(alpha = 0.14f))
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                table.headers.forEachIndexed { idx, h ->
                    Text(
                        text = h,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .weight(weights.getOrElse(idx) { 1f })
                            .padding(end = 4.dp)
                    )
                }
            }
            // Data rows
            table.rows.forEachIndexed { rIdx, row ->
                if (rIdx > 0) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                }
                val rowBg = if (rIdx % 2 == 1) {
                    MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.7f)
                } else {
                    Color.Transparent
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(rowBg)
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    for (cIdx in 0 until colCount) {
                        val cell = row.getOrNull(cIdx).orEmpty()
                        Text(
                            text = cell,
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 12.sp,
                            fontWeight = if (cIdx == 0) FontWeight.SemiBold else FontWeight.Medium,
                            color = if (cIdx == 0) {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            },
                            modifier = Modifier
                                .weight(weights.getOrElse(cIdx) { 1f })
                                .padding(end = 4.dp)
                        )
                    }
                }
            }
            if (table.footnoteVi.isNotBlank()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                Text(
                    text = table.footnoteVi,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

/**
 * Parses **bold** spans into styled AnnotatedString so applied Finnish forms stand out cleanly.
 */
internal fun parseInlineBold(raw: String, highlightColor: Color): AnnotatedString {
    val parts = raw.split("**")
    return buildAnnotatedString {
        parts.forEachIndexed { index, segment ->
            if (index % 2 == 1) {
                withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = highlightColor)) {
                    append(segment)
                }
            } else {
                append(segment)
            }
        }
    }
}
