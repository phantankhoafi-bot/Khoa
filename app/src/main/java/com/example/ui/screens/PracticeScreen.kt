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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Timer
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
import com.example.data.GrammarFormula
import com.example.model.PracticeCategory
import com.example.model.PracticeDrillSession
import com.example.model.PracticeQuestion
import com.example.model.PracticeQuestionMode
import com.example.model.QuestionAnswerRecord
import com.example.model.QuestionKind
import com.example.model.ReadingPassageLesson
import com.example.model.ReadingTopic
import com.example.model.ReadingVocabItem
import com.example.model.TimerOption
import com.example.model.WeaknessItem
import com.example.ui.components.VoxelBlockCard
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiRoseContainer
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager
import com.example.viewmodel.AdaptiveGrammarUiState

private enum class PracticeSubTab(val tag: String) {
    TIMED_DRILL("pr_subtab_drill"),
    READING("pr_subtab_reading"),
    WEAKNESSES("pr_subtab_weakness")
}

private enum class GrammarSubMode {
    ADAPTIVE_AI,
    TIMED_TOPIC
}

private fun formatCountdown(seconds: Int): String {
    val s = seconds.coerceAtLeast(0)
    val mins = s / 60
    val rem = s % 60
    return "%02d:%02d".format(mins, rem)
}

@Composable
fun PracticeScreen(
    selectedLevelCode: String,
    selectedCategory: PracticeCategory,
    selectedMode: PracticeQuestionMode,
    selectedTimer: TimerOption,
    activeDrill: PracticeDrillSession?,
    currentQuestionIndex: Int,
    drillAnswers: Map<String, QuestionAnswerRecord>,
    fillDrafts: Map<String, String>,
    remainingSeconds: Int,
    isDrillFinished: Boolean,
    timedOut: Boolean,
    isGeneratingDrill: Boolean,
    drillError: String?,
    selectedReadingTopic: ReadingTopic,
    customReadingTopic: String,
    readingLessons: List<ReadingPassageLesson>,
    activeReading: ReadingPassageLesson?,
    readingAnswers: Map<String, Int>,
    isGeneratingReading: Boolean,
    readingError: String?,
    weaknesses: List<WeaknessItem>,
    writingMistakeCounts: Map<String, Int>,
    savedFinnishSet: Set<String>,
    onSelectLevel: (String) -> Unit,
    onSelectCategory: (PracticeCategory) -> Unit,
    onSelectMode: (PracticeQuestionMode) -> Unit,
    onSelectTimer: (TimerOption) -> Unit,
    onGenerateTimedDrill: (Boolean) -> Unit,
    onSelectQuestionIndex: (Int) -> Unit,
    onUpdateFillDraft: (String, String) -> Unit,
    onAppendCharToFillDraft: (String, String) -> Unit,
    onSubmitDrillAnswer: (String, String) -> Unit,
    onFinishDrillEarly: () -> Unit,
    onSelectReadingTopic: (ReadingTopic) -> Unit,
    onCustomReadingTopicChange: (String) -> Unit,
    onGenerateReading: () -> Unit,
    onSelectReading: (ReadingPassageLesson) -> Unit,
    onDeleteReading: (String) -> Unit,
    onAnswerReadingQuestion: (String, Int) -> Unit,
    onResetReadingAnswers: () -> Unit,
    onSaveVocabToAnki: (ReadingVocabItem) -> Unit,
    onMarkWeaknessMastered: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    adaptiveUiState: AdaptiveGrammarUiState = AdaptiveGrammarUiState(),
    activeAiLabel: String = "Gemini AI",
    onOpenModelPicker: () -> Unit = {},
    onOpenFormula: (GrammarFormula) -> Unit = {},
    onStartPlacementTest: () -> Unit = {},
    onSkipPlacementWithLevel: (String) -> Unit = {},
    onOpenOrGenerateDailySet: () -> Unit = {},
    onGenerateExtraSet: () -> Unit = {},
    onCancelAdaptiveGen: () -> Unit = {},
    onRetryAdaptiveGen: () -> Unit = {},
    onSelectAdaptiveQuestionIndex: (Int) -> Unit = {},
    onUpdateAdaptiveFillDraft: (String, String) -> Unit = { _, _ -> },
    onAppendAdaptiveChar: (String, String) -> Unit = { _, _ -> },
    onSubmitAdaptiveAnswer: (String, String) -> Unit = { _, _ -> },
    onReportFaultyAdaptiveQuestion: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val tts = remember(context) { FinnishTtsManager(context) }
    var activeSubTab by rememberSaveable { mutableStateOf(PracticeSubTab.TIMED_DRILL) }
    var grammarSubMode by rememberSaveable { mutableStateOf(GrammarSubMode.ADAPTIVE_AI) }

    DisposableEffect(Unit) {
        onDispose { tts.shutdown() }
    }

    fun speakFi(text: String) {
        if (!tts.speak(text, slow = false)) {
            onShowMessage("Máy chưa có gói giọng đọc tiếng Phần Lan (fi-FI).")
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // 3-sub-tab bar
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
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val labels = listOf(
                    PracticeSubTab.TIMED_DRILL to "✨ Ngữ pháp AI",
                    PracticeSubTab.READING to "📖 Đọc hiểu",
                    PracticeSubTab.WEAKNESSES to "🎯 Điểm yếu (${weaknesses.size})"
                )
                labels.forEach { (tab, label) ->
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
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = label,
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
                PracticeSubTab.TIMED_DRILL -> {
                    // Unified mode switch inside Ngữ pháp AI (merges daily AI grammar + existing 8-question timed quiz)
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(
                                GrammarSubMode.ADAPTIVE_AI to "✨ Ngữ pháp AI",
                                GrammarSubMode.TIMED_TOPIC to "⏱️ Chuyên đề (8 câu)"
                            ).forEach { (mode, label) ->
                                val selected = grammarSubMode == mode
                                Surface(
                                    onClick = { grammarSubMode = mode },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (selected) SuomiVioletAi.copy(alpha = 0.24f) else SuomiSurfaceCard,
                                    border = BorderStroke(
                                        1.dp,
                                        if (selected) SuomiVioletAi else SuomiBorder.copy(alpha = 0.6f)
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("pr_mode_${mode.name.lowercase()}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                            color = if (selected) Color.White else Color(0xFF94A3B8),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (grammarSubMode == GrammarSubMode.ADAPTIVE_AI) {
                        item {
                            AdaptiveGrammarDashboardCard(
                                uiState = adaptiveUiState,
                                activeAiLabel = activeAiLabel,
                                onOpenModelPicker = onOpenModelPicker,
                                onOpenDailySet = onOpenOrGenerateDailySet,
                                onGenerateExtraSet = onGenerateExtraSet,
                                onRetakePlacement = onStartPlacementTest
                            )
                        }

                        if (adaptiveUiState.isGenerating) {
                            item {
                                AdaptiveGeneratingCard(
                                    stageMessage = adaptiveUiState.loadingStageVi,
                                    activeAiLabel = activeAiLabel,
                                    onCancel = onCancelAdaptiveGen
                                )
                            }
                        } else if (!adaptiveUiState.errorVi.isNullOrBlank()) {
                            item {
                                AdaptiveErrorCard(
                                    errorMessage = adaptiveUiState.errorVi,
                                    onRetry = onRetryAdaptiveGen,
                                    onOpenModelPicker = onOpenModelPicker
                                )
                            }
                        }

                        val activeAdaptiveSession = adaptiveUiState.activeSession
                        if (!adaptiveUiState.isGenerating) {
                            if (!adaptiveUiState.profile.placementCompleted && activeAdaptiveSession == null) {
                                item {
                                    AdaptivePlacementIntroCard(
                                        currentLevelCode = adaptiveUiState.profile.currentLevelCode,
                                        isGenerating = adaptiveUiState.isGenerating,
                                        onStartPlacement = onStartPlacementTest,
                                        onSkipWithCurrentLevel = {
                                            onSkipPlacementWithLevel(selectedLevelCode)
                                        }
                                    )
                                }
                            } else if (activeAdaptiveSession != null) {
                                item {
                                    AdaptiveSessionActiveCard(
                                        session = activeAdaptiveSession,
                                        currentIndex = adaptiveUiState.currentQuestionIndex,
                                        fillDrafts = adaptiveUiState.fillDrafts,
                                        isGenerating = adaptiveUiState.isGenerating,
                                        onSelectIndex = onSelectAdaptiveQuestionIndex,
                                        onUpdateFillDraft = onUpdateAdaptiveFillDraft,
                                        onAppendChar = onAppendAdaptiveChar,
                                        onSubmitAnswer = onSubmitAdaptiveAnswer,
                                        onReportFaultyQuestion = onReportFaultyAdaptiveQuestion,
                                        onOpenFormula = onOpenFormula,
                                        onSpeakFi = ::speakFi,
                                        onStartDailyAfterPlacement = onOpenOrGenerateDailySet,
                                        onGenerateExtraSet = onGenerateExtraSet
                                    )
                                }
                            } else if (adaptiveUiState.profile.placementCompleted && adaptiveUiState.errorVi.isNullOrBlank()) {
                                item {
                                    VoxelBlockCard(accentColor = SuomiCyanPrimary) {
                                        Text(
                                            text = "📅 Bài ngữ pháp hôm nay đã sẵn sàng",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "10 câu chuẩn kirjakieli (5 điền từ + 5 chọn đáp án), tự động lưu trong ngày.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFCBD5E1)
                                        )
                                        Button(
                                            onClick = onOpenOrGenerateDailySet,
                                            shape = RoundedCornerShape(12.dp),
                                            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .minimumInteractiveComponentSize()
                                                .testTag("ag_generate_daily_button")
                                        ) {
                                            Text("Tạo bài hôm nay (10 câu)", fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        item {
                            TimedDrillSetupCard(
                                selectedLevelCode = selectedLevelCode,
                                selectedCategory = selectedCategory,
                                selectedMode = selectedMode,
                                selectedTimer = selectedTimer,
                                weaknessCount = weaknesses.size,
                                isGenerating = isGeneratingDrill,
                                errorMessage = drillError,
                                onSelectLevel = onSelectLevel,
                                onSelectCategory = onSelectCategory,
                                onSelectMode = onSelectMode,
                                onSelectTimer = onSelectTimer,
                                onStartDrill = { onGenerateTimedDrill(false) }
                            )
                        }

                        if (activeDrill != null) {
                            item {
                                TimedDrillActiveCard(
                                    session = activeDrill,
                                    currentIndex = currentQuestionIndex,
                                    answers = drillAnswers,
                                    fillDrafts = fillDrafts,
                                    remainingSeconds = remainingSeconds,
                                    isFinished = isDrillFinished,
                                    timedOut = timedOut,
                                    onSelectIndex = onSelectQuestionIndex,
                                    onUpdateFillDraft = onUpdateFillDraft,
                                    onAppendChar = onAppendCharToFillDraft,
                                    onSubmitAnswer = onSubmitDrillAnswer,
                                    onFinishEarly = onFinishDrillEarly,
                                    onStartNewDrill = { onGenerateTimedDrill(false) },
                                    onOpenWeaknesses = { activeSubTab = PracticeSubTab.WEAKNESSES },
                                    onSpeakFinnish = ::speakFi
                                )
                            }
                        }
                    }
                }

                PracticeSubTab.READING -> {
                    item {
                        ReadingComprehensionSection(
                            selectedLevelCode = selectedLevelCode,
                            selectedTopic = selectedReadingTopic,
                            customTopic = customReadingTopic,
                            readingLessons = readingLessons,
                            activeReading = activeReading,
                            readingAnswers = readingAnswers,
                            isGeneratingReading = isGeneratingReading,
                            readingError = readingError,
                            savedFinnishSet = savedFinnishSet,
                            onSelectLevel = onSelectLevel,
                            onSelectTopic = onSelectReadingTopic,
                            onCustomTopicChange = onCustomReadingTopicChange,
                            onGenerateReading = onGenerateReading,
                            onSelectReading = onSelectReading,
                            onDeleteReading = onDeleteReading,
                            onAnswerQuestion = onAnswerReadingQuestion,
                            onResetAnswers = onResetReadingAnswers,
                            onSaveVocabToAnki = onSaveVocabToAnki,
                            onSpeakFinnish = ::speakFi
                        )
                    }
                }

                PracticeSubTab.WEAKNESSES -> {
                    item {
                        WeaknessListSection(
                            weaknesses = weaknesses,
                            writingMistakeCounts = writingMistakeCounts,
                            onStartWeaknessDrill = {
                                activeSubTab = PracticeSubTab.TIMED_DRILL
                                onGenerateTimedDrill(true)
                            },
                            onMarkMastered = onMarkWeaknessMastered
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TimedDrillSetupCard(
    selectedLevelCode: String,
    selectedCategory: PracticeCategory,
    selectedMode: PracticeQuestionMode,
    selectedTimer: TimerOption,
    weaknessCount: Int,
    isGenerating: Boolean,
    errorMessage: String?,
    onSelectLevel: (String) -> Unit,
    onSelectCategory: (PracticeCategory) -> Unit,
    onSelectMode: (PracticeQuestionMode) -> Unit,
    onSelectTimer: (TimerOption) -> Unit,
    onStartDrill: () -> Unit
) {
    VoxelBlockCard(accentColor = SuomiCyanPrimary) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "⚡ Trắc nghiệm & Điền từ đếm giờ",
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
                            .testTag("pr_drill_level_$lvl")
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

        // Category chips: Rektio, K-P-T, Phân từ, Bị động, Tổng hợp, + Ôn điểm yếu
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(PracticeCategory.selectableDrillCategories) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { onSelectCategory(cat) },
                    label = { Text("${cat.emoji} ${cat.labelVi}") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SuomiCyanPrimary.copy(alpha = 0.25f),
                        selectedLabelColor = SuomiTealBright,
                        containerColor = SuomiSurfaceElevated,
                        labelColor = Color(0xFFCBD5E1)
                    ),
                    modifier = Modifier.testTag("pr_cat_${cat.code}")
                )
            }
            if (weaknessCount > 0) {
                item {
                    FilterChip(
                        selected = selectedCategory == PracticeCategory.WEAKNESS_FOCUS,
                        onClick = { onSelectCategory(PracticeCategory.WEAKNESS_FOCUS) },
                        label = { Text("🎯 Ôn điểm yếu ($weaknessCount)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SuomiRoseContainer,
                            selectedLabelColor = SuomiRose,
                            containerColor = SuomiSurfaceElevated,
                            labelColor = SuomiRose
                        ),
                        modifier = Modifier.testTag("pr_cat_WEAKNESS_FOCUS")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Mode & Timer rows
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(PracticeQuestionMode.entries) { mode ->
                FilterChip(
                    selected = selectedMode == mode,
                    onClick = { onSelectMode(mode) },
                    label = { Text(mode.labelVi, style = MaterialTheme.typography.labelSmall) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SuomiVioletAi.copy(alpha = 0.26f),
                        selectedLabelColor = Color(0xFFE0E7FF),
                        containerColor = SuomiSurfaceElevated,
                        labelColor = Color(0xFFCBD5E1)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Timer, contentDescription = null, tint = SuomiAmber, modifier = Modifier.size(16.dp))
            TimerOption.entries.forEach { opt ->
                FilterChip(
                    selected = selectedTimer == opt,
                    onClick = { onSelectTimer(opt) },
                    label = { Text(opt.labelVi, style = MaterialTheme.typography.labelSmall) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SuomiAmber.copy(alpha = 0.22f),
                        selectedLabelColor = SuomiAmber,
                        containerColor = SuomiSurfaceElevated,
                        labelColor = Color(0xFFCBD5E1)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onStartDrill,
            enabled = !isGenerating,
            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("pr_start_drill_btn")
        ) {
            if (isGenerating) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp,
                    color = Color(0xFF042430)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Đang tạo 8 câu ${selectedCategory.labelVi}...", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
            } else {
                Icon(Icons.Filled.Bolt, contentDescription = null, tint = Color(0xFF042430), modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Bắt đầu 8 câu ${selectedCategory.labelVi} ($selectedLevelCode)", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
            }
        }

        if (!errorMessage.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            InlineErrorRetryBanner(
                message = errorMessage,
                onRetry = onStartDrill,
                retryTag = "pr_retry_drill_btn"
            )
        }
    }
}

@Composable
private fun TimedDrillActiveCard(
    session: PracticeDrillSession,
    currentIndex: Int,
    answers: Map<String, QuestionAnswerRecord>,
    fillDrafts: Map<String, String>,
    remainingSeconds: Int,
    isFinished: Boolean,
    timedOut: Boolean,
    onSelectIndex: (Int) -> Unit,
    onUpdateFillDraft: (String, String) -> Unit,
    onAppendChar: (String, String) -> Unit,
    onSubmitAnswer: (String, String) -> Unit,
    onFinishEarly: () -> Unit,
    onStartNewDrill: () -> Unit,
    onOpenWeaknesses: () -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    val correctCount = answers.values.count { it.isCorrect }
    val totalCount = session.questions.size
    val currentQuestion = session.questions.getOrNull(currentIndex)

    val timerColor = when {
        session.timerTotalSeconds == 0 -> SuomiTealBright
        remainingSeconds <= 15 -> SuomiRose
        remainingSeconds <= 45 -> SuomiAmber
        else -> SuomiEmerald
    }

    VoxelBlockCard(accentColor = if (isFinished) SuomiEmerald else SuomiVioletAi) {
        // Top status bar: Timer + Score + Nộp bài
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = timerColor.copy(alpha = 0.18f),
                border = BorderStroke(1.dp, timerColor)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Timer, contentDescription = null, tint = timerColor, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (session.timerTotalSeconds == 0) "Tự do" else formatCountdown(remainingSeconds),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = timerColor
                    )
                }
            }

            Text(
                text = "Đúng $correctCount/$totalCount",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.ExtraBold,
                color = SuomiTealBright
            )

            if (!isFinished) {
                OutlinedButton(
                    onClick = onFinishEarly,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.testTag("pr_finish_early_btn")
                ) {
                    Text("Nộp bài", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Question number selector strip
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            itemsIndexed(session.questions) { idx, q ->
                val ans = answers[q.id]
                val isCurrent = idx == currentIndex
                val bg = when {
                    ans != null && ans.isCorrect -> SuomiEmeraldContainer
                    ans != null && !ans.isCorrect -> SuomiRoseContainer
                    isCurrent -> SuomiCyanPrimary.copy(alpha = 0.25f)
                    else -> SuomiSurfaceElevated
                }
                val border = when {
                    isCurrent -> Color.White
                    ans != null && ans.isCorrect -> SuomiEmerald
                    ans != null && !ans.isCorrect -> SuomiRose
                    else -> SuomiBorder
                }
                Surface(
                    onClick = { onSelectIndex(idx) },
                    shape = RoundedCornerShape(8.dp),
                    color = bg,
                    border = BorderStroke(if (isCurrent) 2.dp else 1.dp, border),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text(
                        text = "${idx + 1}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Summary banner when finished
        if (isFinished) {
            Spacer(modifier = Modifier.height(10.dp))
            val wrongCount = totalCount - correctCount
            val pct = if (totalCount > 0) (correctCount * 100) / totalCount else 0
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiBgDeep,
                border = BorderStroke(1.5.dp, if (pct >= 75) SuomiEmerald else SuomiAmber),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (timedOut) "⏰ Hết giờ! Kết quả: $correctCount/$totalCount ($pct%)"
                        else "🏁 Hoàn thành! Kết quả: $correctCount/$totalCount ($pct%)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (pct >= 75) SuomiEmerald else SuomiAmber
                    )
                    if (wrongCount > 0) {
                        Text(
                            text = "📌 $wrongCount câu sai/chưa làm đã tự động lưu vào Danh sách điểm yếu.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFDE68A)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onStartNewDrill,
                            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Làm bộ mới", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
                        }
                        if (wrongCount > 0) {
                            OutlinedButton(
                                onClick = onOpenWeaknesses,
                                border = BorderStroke(1.dp, SuomiRose),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Xem điểm yếu", color = SuomiRose, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        // Active question body
        if (currentQuestion != null) {
            Spacer(modifier = Modifier.height(12.dp))
            ActivePracticeQuestionBody(
                question = currentQuestion,
                index = currentIndex,
                totalCount = totalCount,
                answerRecord = answers[currentQuestion.id],
                fillDraft = fillDrafts[currentQuestion.id].orEmpty(),
                isDrillFinished = isFinished,
                onUpdateFillDraft = { onUpdateFillDraft(currentQuestion.id, it) },
                onAppendChar = { onAppendChar(currentQuestion.id, it) },
                onSubmitAnswer = { onSubmitAnswer(currentQuestion.id, it) },
                onNextQuestion = {
                    if (currentIndex + 1 < totalCount) onSelectIndex(currentIndex + 1)
                },
                onSpeakFinnish = onSpeakFinnish
            )
        }
    }
}

@Composable
private fun ActivePracticeQuestionBody(
    question: PracticeQuestion,
    index: Int,
    totalCount: Int,
    answerRecord: QuestionAnswerRecord?,
    fillDraft: String,
    isDrillFinished: Boolean,
    onUpdateFillDraft: (String) -> Unit,
    onAppendChar: (String) -> Unit,
    onSubmitAnswer: (String) -> Unit,
    onNextQuestion: () -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    var showViHint by rememberSaveable(question.id) { mutableStateOf(false) }
    val locked = answerRecord != null || isDrillFinished

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = SuomiBgDeep,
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
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = SuomiVioletAi.copy(alpha = 0.25f)
                    ) {
                        Text(
                            text = "${question.category.emoji} ${question.category.labelVi}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE0E7FF),
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = SuomiCyanPrimary.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = if (question.kind == QuestionKind.MCQ) "Trắc nghiệm" else "Điền từ",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = SuomiTealBright,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }
                IconButton(
                    onClick = {
                        val fullSentence = question.promptFi.replace("____", question.correctAnswer)
                        onSpeakFinnish(if (locked) fullSentence else question.promptFi.replace("____", "..."))
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Nghe câu tiếng Phần Lan",
                        tint = SuomiCyanPrimary
                    )
                }
            }

            Text(
                text = "Câu ${index + 1}/$totalCount: ${question.promptFi}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            if (question.baseCue.isNotBlank()) {
                Text(
                    text = "Gợi ý dạng gốc: ${question.baseCue}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = SuomiTealBright
                )
            }

            if (question.promptViHint.isNotBlank()) {
                OutlinedButton(
                    onClick = { showViHint = !showViHint },
                    border = BorderStroke(1.dp, SuomiBorder)
                ) {
                    Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = SuomiAmber, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (showViHint) "Ẩn nghĩa tiếng Việt" else "Xem nghĩa câu",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuomiAmber
                    )
                }
                if (showViHint) {
                    Text(
                        text = "🇻🇳 ${question.promptViHint}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1)
                    )
                }
            }

            // Input area: MCQ or Fill-in-blank
            if (question.kind == QuestionKind.MCQ && question.options.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    question.options.forEachIndexed { optIdx, optText ->
                        val isCorrectOpt = optText.equals(question.correctAnswer, ignoreCase = true)
                        val isChosenOpt = answerRecord?.userAnswer.equals(optText, ignoreCase = true)
                        val bg = when {
                            locked && isCorrectOpt -> SuomiEmeraldContainer
                            locked && isChosenOpt && !isCorrectOpt -> SuomiRoseContainer
                            else -> SuomiSurfaceElevated
                        }
                        val border = when {
                            locked && isCorrectOpt -> SuomiEmerald
                            locked && isChosenOpt && !isCorrectOpt -> SuomiRose
                            else -> SuomiBorder
                        }
                        Surface(
                            onClick = { if (!locked) onSubmitAnswer(optText) },
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = BorderStroke(1.dp, border),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("pr_mcq_opt_$optIdx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${('A' + optIdx)}. $optText",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (isChosenOpt || (locked && isCorrectOpt)) FontWeight.Bold else FontWeight.Normal,
                                    color = Color.White,
                                    modifier = Modifier.weight(1f)
                                )
                                if (locked && isCorrectOpt) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "Đúng", tint = SuomiEmerald, modifier = Modifier.size(18.dp))
                                } else if (locked && isChosenOpt) {
                                    Icon(Icons.Filled.Close, contentDescription = "Sai", tint = SuomiRose, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            } else {
                // Fill-in-the-blank with quick Finnish umlaut buttons (ä, ö, y)
                OutlinedTextField(
                    value = if (answerRecord != null) answerRecord.userAnswer else fillDraft,
                    onValueChange = { if (!locked) onUpdateFillDraft(it) },
                    enabled = !locked,
                    placeholder = {
                        Text(
                            text = "Nhập chính xác từ tiếng Phần Lan cần điền...",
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
                        unfocusedTextColor = Color.White,
                        disabledTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pr_fill_input")
                )

                if (!locked) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf("ä", "ö", "y").forEach { ch ->
                            OutlinedButton(
                                onClick = { onAppendChar(ch) },
                                border = BorderStroke(1.dp, SuomiBorder),
                                modifier = Modifier.testTag("pr_key_$ch")
                            ) {
                                Text(ch, color = SuomiTealBright, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Button(
                            onClick = { onSubmitAnswer(fillDraft) },
                            enabled = fillDraft.trim().isNotEmpty(),
                            colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                            modifier = Modifier.testTag("pr_check_fill_btn")
                        ) {
                            Text("Kiểm tra", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Explanation & Feedback once locked
            if (locked) {
                val isCorrect = answerRecord?.isCorrect == true
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isCorrect) SuomiEmeraldContainer else SuomiRoseContainer,
                    border = BorderStroke(1.dp, if (isCorrect) SuomiEmerald else SuomiRose),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isCorrect) "✅ Chính xác! Đáp án: ${question.correctAnswer}"
                            else "❌ Chưa đúng · Đáp án đúng: ${question.correctAnswer}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        if (question.explanationVi.isNotBlank()) {
                            Text(
                                text = "💡 ${question.explanationVi}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFDE68A)
                            )
                        }
                        if (!isCorrect) {
                            Text(
                                text = "📌 Đã tự động thêm vào Danh sách điểm yếu.",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFFE4E6)
                            )
                        }
                    }
                }

                if (index + 1 < totalCount) {
                    Button(
                        onClick = onNextQuestion,
                        colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("pr_next_question_btn")
                    ) {
                        Text("Câu tiếp theo", color = Color(0xFF042430), fontWeight = FontWeight.ExtraBold)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color(0xFF042430), modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
