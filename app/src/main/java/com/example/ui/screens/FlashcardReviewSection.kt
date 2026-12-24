package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.DailyCardBucket
import com.example.model.DailySrsSummary
import com.example.model.FlashcardAiInsight
import com.example.model.SavedWord
import com.example.model.ScheduledFlashcard
import com.example.model.SrsRating
import com.example.model.SrsScheduler
import com.example.model.SrsWordRecord
import com.example.model.WeaknessOverview
import com.example.ui.components.VoxelAmethyst
import com.example.ui.components.VoxelBlockCard
import com.example.ui.components.VoxelDiamond
import com.example.ui.components.VoxelGold
import com.example.ui.components.VoxelGrassDark
import com.example.ui.components.VoxelGrassGreen
import com.example.ui.components.VoxelSegmentedXpBar
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiVioletAi

@Composable
fun FlashcardReviewSection(
    allWords: List<SavedWord>,
    dailySummary: DailySrsSummary,
    srsRecords: Map<String, SrsWordRecord>,
    flashcardInsights: Map<String, FlashcardAiInsight>,
    loadingInsightWordId: String?,
    insightError: String?,
    weaknessOverview: WeaknessOverview?,
    isLoadingWeakness: Boolean,
    weaknessError: String?,
    onRateCard: (SavedWord, SrsRating) -> Unit,
    onRequestAiHelp: (SavedWord) -> Unit,
    onRequestWeaknessOverview: () -> Unit,
    onSpeakFinnish: (String) -> Unit,
    onGoToComicStudio: () -> Unit
) {
    // Active study session queue (starts from deterministic daily queue; FORGOT cards re-enter this session!)
    var sessionQueue by remember { mutableStateOf<List<ScheduledFlashcard>>(emptyList()) }
    var sessionInitialized by remember { mutableStateOf(false) }
    var sessionIndex by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    var extraPracticeMode by remember { mutableStateOf(false) }
    var showWeaknessPanel by remember { mutableStateOf(false) }

    // Seed session queue from deterministic daily schedule when words/SRS finish loading
    LaunchedEffect(dailySummary.queue, allWords.size) {
        if (!sessionInitialized && allWords.isNotEmpty()) {
            sessionQueue = dailySummary.queue
            sessionIndex = 0
            flipped = false
            sessionInitialized = true
        }
    }

    val currentCard = sessionQueue.getOrNull(sessionIndex)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // --- Deterministic Daily SRS Status Strip ---
        VoxelBlockCard(accentColor = VoxelGrassGreen) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (extraPracticeMode) "✨ Chế độ luyện thêm tự do" else "📅 Lịch ôn hôm nay (tự tính trên máy)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = VoxelGrassGreen
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "⏰ Quá hạn: ${dailySummary.overdueCount} · ⚠️ Hay quên: ${dailySummary.forgottenCount} · 🆕 Mới: ${dailySummary.newStudiedTodayCount}/${dailySummary.dailyNewLimit}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE2E8F0)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                OutlinedButton(
                    onClick = {
                        showWeaknessPanel = !showWeaknessPanel
                        if (showWeaknessPanel && weaknessOverview == null && !isLoadingWeakness) {
                            onRequestWeaknessOverview()
                        }
                    },
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("flashcard_weakness_ai_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Psychology,
                        contentDescription = null,
                        tint = VoxelAmethyst,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Điểm yếu", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
            }

            if (showWeaknessPanel) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuomiSurfaceInput,
                    border = BorderStroke(1.dp, VoxelAmethyst.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        when {
                            isLoadingWeakness -> {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = VoxelAmethyst
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "AI đang tổng hợp điểm yếu từ lịch sử ôn...",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFCBD5E1)
                                    )
                                }
                            }

                            weaknessError != null -> {
                                Text(
                                    text = weaknessError,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                                Button(
                                    onClick = onRequestWeaknessOverview,
                                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(15.dp))
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text("Thử lại", color = Color.White)
                                }
                            }

                            weaknessOverview != null -> {
                                Text(
                                    text = "🔍 Gợi ý điểm yếu từ AI:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = VoxelAmethyst
                                )
                                Text(
                                    text = weaknessOverview.summaryVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                                weaknessOverview.focusPoints.forEach { tip ->
                                    Text(
                                        text = "• $tip",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = VoxelGold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- Completed Today's Queue View ---
        if (currentCard == null) {
            VoxelBlockCard(accentColor = VoxelGold) {
                Text(
                    text = "🏆 Đã xong lịch ôn hôm nay!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = VoxelGrassGreen,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Tất cả từ quá hạn, từ hay quên và tối đa ${dailySummary.dailyNewLimit} từ mới hôm nay đã được xếp lịch chuẩn (1 → 3 → 7 → 14 → 30 → 60 ngày).",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onGoToComicStudio,
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Tạo truyện tranh Mèo Lumi từ từ mới", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        extraPracticeMode = true
                        sessionQueue = allWords.shuffled().map { w ->
                            ScheduledFlashcard(w, DailyCardBucket.EXTRA_PRACTICE, srsRecords[w.id])
                        }
                        sessionIndex = 0
                        flipped = false
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("flashcard_extra_practice_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Luyện thêm tất cả ${allWords.size} thẻ")
                }
            }
            return
        }

        // --- Active Flashcard Progress Bar ---
        val liveRecord = srsRecords[currentCard.word.id] ?: currentCard.record
        val rotation by animateFloatAsState(
            targetValue = if (flipped) 180f else 0f,
            animationSpec = spring(stiffness = 380f),
            label = "flashcard_flip"
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🃏 Thẻ ${sessionIndex + 1} / ${sessionQueue.size}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = VoxelGrassGreen
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = when (currentCard.bucket) {
                        DailyCardBucket.OVERDUE -> Color(0xFF7C2D12)
                        DailyCardBucket.FREQUENTLY_FORGOTTEN, DailyCardBucket.SESSION_RETRY -> Color(0xFF7F1D1D)
                        DailyCardBucket.NEW_TODAY -> Color(0xFF0C4A6E)
                        DailyCardBucket.EXTRA_PRACTICE -> Color(0xFF3B0764)
                    }
                ) {
                    Text(
                        text = currentCard.bucket.labelVi,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                IconButton(onClick = { onSpeakFinnish(currentCard.word.finnish) }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Nghe từ ${currentCard.word.finnish}",
                        tint = VoxelDiamond
                    )
                }
            }
        }

        VoxelSegmentedXpBar(
            progress = (sessionIndex + 1).toFloat() / sessionQueue.size.coerceAtLeast(1).toFloat(),
            segments = 12,
            activeColor = VoxelGrassGreen
        )

        // --- 3D Tactile Voxel Flashcard ---
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (rotation <= 90f) MaterialTheme.colorScheme.surface else Color(0xFF102A3A),
            border = BorderStroke(
                2.dp,
                if (rotation <= 90f) VoxelDiamond else VoxelGrassGreen
            ),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 250.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clickable { flipped = !flipped }
                .testTag("flashcard_surface")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (liveRecord != null && liveRecord.lapseCount > 0) {
                            Text(
                                text = "⚠️ Đã quên ${liveRecord.lapseCount} lần · Đã ôn ${liveRecord.totalReviews} lần",
                                style = MaterialTheme.typography.labelSmall,
                                color = VoxelGold
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }
                        Text(
                            text = currentCard.word.finnish,
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        if (currentCard.word.wordType.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentCard.word.wordType,
                                style = MaterialTheme.typography.bodySmall,
                                color = VoxelDiamond
                            )
                        }
                        Spacer(modifier = Modifier.height(22.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Flip,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Chạm thẻ để lật xem nghĩa & ví dụ",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer { rotationY = 180f },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = currentCard.word.finnish,
                            style = MaterialTheme.typography.titleMedium,
                            color = VoxelDiamond
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = currentCard.word.vietnamese,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = VoxelGrassGreen,
                            textAlign = TextAlign.Center
                        )
                        if (currentCard.word.keyForms.isNotBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = SuomiSurfaceInput,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = currentCard.word.keyForms,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                        if (currentCard.word.exampleSentence.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = currentCard.word.exampleSentence,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFE2E8F0),
                                textAlign = TextAlign.Center
                            )
                        }
                        if (currentCard.word.notes.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentCard.word.notes,
                                style = MaterialTheme.typography.bodySmall,
                                color = VoxelGold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        // --- 4 Deterministic SRS Rating Buttons (2x2 clean grid — zero FAB overlap!) ---
        fun submitRating(rating: SrsRating) {
            onRateCard(currentCard.word, rating)
            val updatedQueue = sessionQueue.toMutableList()
            if (rating == SrsRating.FORGOT) {
                // Repeat again inside this same study session (3 cards later or at end)
                val insertAt = (sessionIndex + 3).coerceAtMost(updatedQueue.size)
                updatedQueue.add(
                    insertAt,
                    ScheduledFlashcard(
                        word = currentCard.word,
                        bucket = DailyCardBucket.SESSION_RETRY,
                        record = liveRecord
                    )
                )
            }
            sessionQueue = updatedQueue
            flipped = false
            sessionIndex += 1
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SrsRatingButton(
                    label = SrsRating.FORGOT.labelVi,
                    intervalHint = SrsScheduler.previewNextIntervalLabel(liveRecord, SrsRating.FORGOT),
                    containerColor = Color(0xFF991B1B),
                    contentColor = Color.White,
                    onClick = { submitRating(SrsRating.FORGOT) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("flashcard_forgot_button")
                )
                SrsRatingButton(
                    label = SrsRating.HARD.labelVi,
                    intervalHint = SrsScheduler.previewNextIntervalLabel(liveRecord, SrsRating.HARD),
                    containerColor = Color(0xFFB45309),
                    contentColor = Color.White,
                    onClick = { submitRating(SrsRating.HARD) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("flashcard_hard_button")
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SrsRatingButton(
                    label = SrsRating.GOOD.labelVi,
                    intervalHint = SrsScheduler.previewNextIntervalLabel(liveRecord, SrsRating.GOOD),
                    containerColor = Color(0xFF0E4D64),
                    contentColor = Color.White,
                    onClick = { submitRating(SrsRating.GOOD) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("flashcard_good_button")
                )
                SrsRatingButton(
                    label = SrsRating.MASTERED.labelVi,
                    intervalHint = SrsScheduler.previewNextIntervalLabel(liveRecord, SrsRating.MASTERED),
                    containerColor = VoxelGrassDark,
                    contentColor = Color.White,
                    onClick = { submitRating(SrsRating.MASTERED) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("flashcard_mastered_button")
                )
            }
        }

        // --- AI Examples & Weakness Tip Card (AI ONLY writes examples & tips!) ---
        val insight = flashcardInsights[currentCard.word.id]
        val isLoadingThisWord = loadingInsightWordId == currentCard.word.id
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = SuomiSurfaceElevated,
            border = BorderStroke(1.dp, SuomiBorder),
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
                        text = "💡 Ví dụ & Mẹo điểm yếu (AI)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = VoxelAmethyst
                    )
                    Button(
                        onClick = { onRequestAiHelp(currentCard.word) },
                        enabled = !isLoadingThisWord,
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                        modifier = Modifier.testTag("flashcard_ai_example_button")
                    ) {
                        if (isLoadingThisWord) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(15.dp),
                                strokeWidth = 2.dp,
                                color = Color.White
                            )
                        } else {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (insight == null) "Tạo ví dụ" else "Tạo lại",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                if (insightError != null && insight == null) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = insightError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        OutlinedButton(
                            onClick = { onRequestAiHelp(currentCard.word) },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text("Thử lại", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }

                if (insight != null) {
                    insight.examples.forEach { ex ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = SuomiSurfaceInput,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = ex.finnish,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "🇻🇳 ${ex.vietnamese}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFCBD5E1)
                                    )
                                }
                                IconButton(onClick = { onSpeakFinnish(ex.finnish) }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Nghe câu ví dụ",
                                        tint = VoxelDiamond
                                    )
                                }
                            }
                        }
                    }
                    if (insight.weaknessTipVi.isNotBlank()) {
                        Text(
                            text = "🎯 Mẹo nhớ: ${insight.weaknessTipVi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = VoxelGold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SrsRatingButton(
    label: String,
    intervalHint: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        modifier = modifier.height(56.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.ExtraBold,
                color = contentColor,
                maxLines = 1
            )
            Text(
                text = intervalHint,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor.copy(alpha = 0.85f),
                maxLines = 1
            )
        }
    }
}
