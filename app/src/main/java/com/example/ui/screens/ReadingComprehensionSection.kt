package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.PracticeCategory
import com.example.model.ReadingPassageLesson
import com.example.model.ReadingTopic
import com.example.model.ReadingVocabItem
import com.example.model.WeaknessItem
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
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi

@Composable
fun ReadingComprehensionSection(
    selectedLevelCode: String,
    selectedTopic: ReadingTopic,
    customTopic: String,
    readingLessons: List<ReadingPassageLesson>,
    activeReading: ReadingPassageLesson?,
    readingAnswers: Map<String, Int>,
    isGeneratingReading: Boolean,
    readingError: String?,
    savedFinnishSet: Set<String>,
    onSelectLevel: (String) -> Unit,
    onSelectTopic: (ReadingTopic) -> Unit,
    onCustomTopicChange: (String) -> Unit,
    onGenerateReading: () -> Unit,
    onSelectReading: (ReadingPassageLesson) -> Unit,
    onDeleteReading: (String) -> Unit,
    onAnswerQuestion: (String, Int) -> Unit,
    onResetAnswers: () -> Unit,
    onSaveVocabToAnki: (ReadingVocabItem) -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    var showSummary by rememberSaveable(activeReading?.id) { mutableStateOf(false) }
    var showVocab by rememberSaveable(activeReading?.id) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Generator Card
        VoxelBlockCard(accentColor = SuomiTealBright) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📖 Đọc hiểu A2–B2",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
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
                                .testTag("pr_read_level_$lvl")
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

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(ReadingTopic.entries) { topic ->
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
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = customTopic,
                onValueChange = onCustomTopicChange,
                placeholder = {
                    Text(
                        text = "Hoặc nhập chủ đề bài đọc (vd: Mùa đông Lapland, Thẻ thư viện...)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SuomiTealBright,
                    unfocusedBorderColor = SuomiBorder,
                    focusedContainerColor = SuomiSurfaceInput,
                    unfocusedContainerColor = SuomiSurfaceInput,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pr_read_custom_topic")
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onGenerateReading,
                enabled = !isGeneratingReading,
                colors = ButtonDefaults.buttonColors(containerColor = SuomiTealBright),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("pr_generate_reading_btn")
            ) {
                if (isGeneratingReading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = Color(0xFF06251C)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Đang tạo bài đọc hiểu $selectedLevelCode...", color = Color(0xFF06251C), fontWeight = FontWeight.ExtraBold)
                } else {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color(0xFF06251C), modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Tạo bài đọc hiểu mới ($selectedLevelCode)", color = Color(0xFF06251C), fontWeight = FontWeight.ExtraBold)
                }
            }

            if (!readingError.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                InlineErrorRetryBanner(
                    message = readingError,
                    onRetry = onGenerateReading,
                    retryTag = "pr_retry_reading_btn"
                )
            }

            if (readingLessons.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "📚 Bài đọc đã lưu trên máy:",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(readingLessons, key = { it.id }) { item ->
                        val isCurrent = activeReading?.id == item.id
                        Surface(
                            onClick = { onSelectReading(item) },
                            shape = RoundedCornerShape(10.dp),
                            color = if (isCurrent) SuomiEmeraldContainer else SuomiSurfaceElevated,
                            border = BorderStroke(1.dp, if (isCurrent) SuomiEmerald else SuomiBorder),
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "[${item.levelCode}] ${item.titleVi}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                IconButton(onClick = { onDeleteReading(item.id) }) {
                                    Icon(
                                        imageVector = Icons.Filled.Delete,
                                        contentDescription = "Xóa bài đọc ${item.titleVi}",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Active Reading Passage
        if (activeReading != null) {
            VoxelBlockCard(accentColor = SuomiCyanPrimary) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeReading.titleFi,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "${activeReading.levelCode} · ${activeReading.titleVi}",
                            style = MaterialTheme.typography.labelSmall,
                            color = SuomiTealBright
                        )
                    }
                    IconButton(onClick = { onSpeakFinnish(activeReading.passageFi) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Nghe đọc cả đoạn văn",
                            tint = SuomiCyanPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiBgDeep,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = activeReading.passageFi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFF8FAFC),
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (activeReading.summaryVi.isNotBlank()) {
                        OutlinedButton(
                            onClick = { showSummary = !showSummary },
                            border = BorderStroke(1.dp, SuomiBorder)
                        ) {
                            Text(
                                text = if (showSummary) "Ẩn tóm tắt" else "💡 Tóm tắt Việt",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuomiAmber
                            )
                        }
                    }
                    if (activeReading.keyVocab.isNotEmpty()) {
                        OutlinedButton(
                            onClick = { showVocab = !showVocab },
                            border = BorderStroke(1.dp, SuomiBorder)
                        ) {
                            Text(
                                text = if (showVocab) "Ẩn từ vựng" else "💎 Từ vựng (${activeReading.keyVocab.size})",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuomiTealBright
                            )
                        }
                    }
                }

                if (showSummary && activeReading.summaryVi.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "📝 ${activeReading.summaryVi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFDE68A)
                    )
                }

                if (showVocab && activeReading.keyVocab.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        activeReading.keyVocab.forEach { v ->
                            val isSaved = savedFinnishSet.contains(v.finnishBase.trim().lowercase())
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = SuomiSurfaceElevated,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(start = 10.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${v.finnishBase} — ${v.vietnamese}",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                        if (v.noteVi.isNotBlank()) {
                                            Text(
                                                text = v.noteVi,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFFCBD5E1)
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = { if (!isSaved) onSaveVocabToAnki(v) }
                                    ) {
                                        Icon(
                                            imageVector = if (isSaved) Icons.Filled.Check else Icons.Filled.Add,
                                            contentDescription = if (isSaved) "Đã lưu Anki" else "Lưu ${v.finnishBase} vào Anki",
                                            tint = if (isSaved) SuomiEmerald else SuomiCyanPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Reading Comprehension Questions
            val correctCount = activeReading.questions.count { readingAnswers[it.id] == it.correctIndex }
            VoxelBlockCard(accentColor = SuomiAmber) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📝 Câu hỏi đọc hiểu ($correctCount/${activeReading.questions.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    if (readingAnswers.isNotEmpty()) {
                        OutlinedButton(
                            onClick = onResetAnswers,
                            border = BorderStroke(1.dp, SuomiBorder)
                        ) {
                            Text("Làm lại", style = MaterialTheme.typography.labelSmall, color = Color.White)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    activeReading.questions.forEachIndexed { qIdx, q ->
                        val chosen = readingAnswers[q.id]
                        val answered = chosen != null
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SuomiBgDeep,
                            border = BorderStroke(1.dp, SuomiBorder.copy(alpha = 0.75f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Câu ${qIdx + 1}: ${q.questionFi}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                if (q.questionVi.isNotBlank()) {
                                    Text(
                                        text = q.questionVi,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFCBD5E1)
                                    )
                                }

                                q.options.forEachIndexed { optIdx, optText ->
                                    val isSelected = chosen == optIdx
                                    val isCorrect = optIdx == q.correctIndex
                                    val bgColor = when {
                                        answered && isCorrect -> SuomiEmeraldContainer
                                        answered && isSelected && !isCorrect -> SuomiRoseContainer
                                        else -> SuomiSurfaceElevated
                                    }
                                    val borderColor = when {
                                        answered && isCorrect -> SuomiEmerald
                                        answered && isSelected && !isCorrect -> SuomiRose
                                        else -> SuomiBorder
                                    }
                                    Surface(
                                        onClick = { if (!answered) onAnswerQuestion(q.id, optIdx) },
                                        shape = RoundedCornerShape(10.dp),
                                        color = bgColor,
                                        border = BorderStroke(1.dp, borderColor),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .minimumInteractiveComponentSize()
                                            .testTag("pr_read_q${qIdx}_opt$optIdx")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${('A' + optIdx)}. $optText",
                                                style = MaterialTheme.typography.bodySmall,
                                                fontWeight = if (isSelected || (answered && isCorrect)) FontWeight.Bold else FontWeight.Normal,
                                                color = Color.White,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (answered && isCorrect) {
                                                Icon(Icons.Filled.CheckCircle, contentDescription = "Đúng", tint = SuomiEmerald, modifier = Modifier.size(18.dp))
                                            } else if (answered && isSelected) {
                                                Icon(Icons.Filled.Close, contentDescription = "Sai", tint = SuomiRose, modifier = Modifier.size(18.dp))
                                            }
                                        }
                                    }
                                }

                                if (answered) {
                                    if (q.evidenceQuoteFi.isNotBlank()) {
                                        Text(
                                            text = "🔎 Dẫn chứng: \"${q.evidenceQuoteFi}\"",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuomiTealBright
                                        )
                                    }
                                    if (q.explanationVi.isNotBlank()) {
                                        Text(
                                            text = "💡 ${q.explanationVi}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFFDE68A)
                                        )
                                    }
                                    if (chosen != q.correctIndex) {
                                        Text(
                                            text = "📌 Đã tự lưu câu sai này vào danh sách Điểm yếu.",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuomiRose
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WeaknessListSection(
    weaknesses: List<WeaknessItem>,
    writingMistakeCounts: Map<String, Int>,
    onStartWeaknessDrill: () -> Unit,
    onMarkMastered: (String) -> Unit
) {
    var selectedFilter by rememberSaveable { mutableStateOf("ALL") }

    val filtered = if (selectedFilter == "ALL") {
        weaknesses
    } else {
        weaknesses.filter { it.category.code == selectedFilter }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        VoxelBlockCard(accentColor = SuomiRose) {
            Text(
                text = "🎯 Danh sách điểm yếu tự động (${weaknesses.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Mọi câu sai khi làm Trắc nghiệm, Điền từ, Đọc hiểu sẽ tự động vào đây để bạn ôn đúng chỗ hổng.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (writingMistakeCounts.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "✍️ Thống kê lỗi hay mắc ở tab Viết/Dịch:",
                    style = MaterialTheme.typography.labelSmall,
                    color = SuomiAmber
                )
                Spacer(modifier = Modifier.height(4.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    writingMistakeCounts.entries.sortedByDescending { it.value }.forEach { (code, count) ->
                        val label = when (code) {
                            "CASE" -> "Biến cách"
                            "KPT" -> "K-P-T"
                            "REKTIO" -> "Rektio"
                            "WORD_ORDER" -> "Trật tự từ"
                            "VERB_TENSE" -> "Động từ/Thì"
                            else -> "Từ vựng/Chính tả"
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = SuomiAmberContainer,
                            border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = "$label: $count lỗi",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFDE68A),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            if (weaknesses.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onStartWeaknessDrill,
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiRose),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pr_train_weakness_now_btn")
                ) {
                    Icon(Icons.Filled.Bolt, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Tạo bài luyện riêng theo điểm yếu", color = Color.White, fontWeight = FontWeight.ExtraBold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = selectedFilter == "ALL",
                            onClick = { selectedFilter = "ALL" },
                            label = { Text("Tất cả (${weaknesses.size})") }
                        )
                    }
                    items(
                        listOf(
                            PracticeCategory.REKTIO,
                            PracticeCategory.KPT,
                            PracticeCategory.PARTICIPLES,
                            PracticeCategory.PASSIVE,
                            PracticeCategory.READING
                        )
                    ) { cat ->
                        val cnt = weaknesses.count { it.category == cat }
                        if (cnt > 0) {
                            FilterChip(
                                selected = selectedFilter == cat.code,
                                onClick = { selectedFilter = cat.code },
                                label = { Text("${cat.emoji} ${cat.labelVi} ($cnt)") }
                            )
                        }
                    }
                }
            }
        }

        if (filtered.isEmpty()) {
            VoxelBlockCard(accentColor = SuomiEmerald) {
                Text(
                    text = if (weaknesses.isEmpty()) {
                        "🎉 Chưa có lỗi sai nào! Hãy làm một bài Trắc nghiệm/Điền từ hoặc Đọc hiểu — câu sai sẽ tự động xuất hiện ở đây."
                    } else {
                        "Không có lỗi nào trong chuyên đề đang lọc."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFD1FAE5)
                )
            }
        } else {
            filtered.forEach { item ->
                VoxelBlockCard(accentColor = SuomiBorder) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = SuomiVioletAi.copy(alpha = 0.22f)
                            ) {
                                Text(
                                    text = "${item.category.emoji} ${item.category.labelVi}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFE0E7FF),
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = SuomiRoseContainer
                            ) {
                                Text(
                                    text = "Sai ${item.wrongCount} lần",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiRose,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                        OutlinedButton(
                            onClick = { onMarkMastered(item.id) },
                            border = BorderStroke(1.dp, SuomiEmerald),
                            modifier = Modifier.testTag("pr_master_weakness_${item.id}")
                        ) {
                            Icon(Icons.Filled.Done, contentDescription = null, tint = SuomiEmerald, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Đã vững", style = MaterialTheme.typography.labelSmall, color = SuomiEmerald)
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.promptFi,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (item.userWrongAnswer.isNotBlank()) {
                            Text(
                                text = "Bạn chọn: ${item.userWrongAnswer}",
                                style = MaterialTheme.typography.bodySmall,
                                color = SuomiRose,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                        Text(
                            text = "Đúng: ${item.correctAnswer}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = SuomiEmerald
                        )
                    }
                    if (item.explanationVi.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "💡 ${item.explanationVi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFDE68A)
                        )
                    }
                }
            }
        }
    }
}
