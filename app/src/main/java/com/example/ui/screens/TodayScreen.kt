package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.GrammarFormula
import com.example.data.GrammarFormulaBank
import com.example.model.AdaptiveDailyGrammarSummary
import com.example.model.CefrLevel
import com.example.model.CefrLevelProgress
import com.example.model.DEFAULT_DAILY_GOAL_OPTIONS
import com.example.model.DailyProgressCalculator
import com.example.model.DailySrsSummary
import com.example.model.TodayPlanAction
import com.example.model.TodayPlanItem
import com.example.model.TodaySubTab
import com.example.model.WeaknessItem
import com.example.ui.components.GrammarFormulaDetailSections
import com.example.ui.components.NordicHeroBanner
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.viewmodel.TodayUiState

private val AccentAmber = SuomiAmber
private val AccentEmerald = SuomiEmerald
private val AccentPurple = SuomiVioletAi
private val AccentRose = SuomiRose
private val FinlandBlue = SuomiCyanPrimary
private val SuomiTeal = SuomiTealBright

@Composable
fun TodayScreen(
    uiState: TodayUiState,
    userLevel: CefrLevel,
    userDisplayName: String,
    srsSummary: DailySrsSummary,
    weaknesses: List<WeaknessItem>,
    savedWordCount: Int,
    dailyGrammarSummary: AdaptiveDailyGrammarSummary = AdaptiveDailyGrammarSummary(),
    onSelectSubTab: (TodaySubTab) -> Unit,
    onSelectDailyGoal: (Int) -> Unit,
    onPlanAction: (TodayPlanAction) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectLevelFilter: (String) -> Unit,
    onSelectCategoryFilter: (String) -> Unit,
    onClearFilters: () -> Unit,
    onToggleFormulaExpanded: (String) -> Unit,
    onToggleFormulaStudied: (String) -> Unit,
    onSpeakFinnish: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val todayPlan = remember(
        srsSummary,
        weaknesses,
        uiState.progress.studiedFormulaIds.size,
        uiState.progress.todayXp,
        uiState.progress.dailyGoalXp,
        dailyGrammarSummary
    ) {
        DailyProgressCalculator.buildTodayPlan(
            srsSummary = srsSummary,
            weaknesses = weaknesses,
            studiedFormulaCount = uiState.progress.studiedFormulaIds.size,
            totalFormulaCount = GrammarFormulaBank.formulas.size,
            todayXp = uiState.progress.todayXp,
            dailyGoalXp = uiState.progress.dailyGoalXp,
            dailyGrammarSummary = dailyGrammarSummary
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
        ) {
            // Sub-tab switcher: Hôm nay | 128 Công thức
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TodaySubTab.entries.forEach { tab ->
                    val selected = uiState.activeSubTab == tab
                    Surface(
                        onClick = { onSelectSubTab(tab) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
                        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("today_subtab_${tab.name.lowercase()}")
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = if (tab == TodaySubTab.FORMULAS) {
                                    "128 Công thức (${uiState.progress.studiedFormulaIds.size})"
                                } else {
                                    tab.label
                                },
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            when (uiState.activeSubTab) {
                TodaySubTab.OVERVIEW -> {
                    TodayOverviewContent(
                        uiState = uiState,
                        userLevel = userLevel,
                        userDisplayName = userDisplayName,
                        savedWordCount = savedWordCount,
                        todayPlan = todayPlan,
                        onSelectDailyGoal = onSelectDailyGoal,
                        onPlanAction = onPlanAction,
                        onOpenFormulaBank = { onSelectSubTab(TodaySubTab.FORMULAS) }
                    )
                }

                TodaySubTab.FORMULAS -> {
                    GrammarFormulaBankSection(
                        uiState = uiState,
                        onSearchQueryChange = onSearchQueryChange,
                        onSelectLevelFilter = onSelectLevelFilter,
                        onSelectCategoryFilter = onSelectCategoryFilter,
                        onClearFilters = onClearFilters,
                        onToggleFormulaExpanded = onToggleFormulaExpanded,
                        onToggleFormulaStudied = onToggleFormulaStudied,
                        onSpeakFinnish = onSpeakFinnish
                    )
                }
            }
        }
    }
}

@Composable
private fun TodayOverviewContent(
    uiState: TodayUiState,
    userLevel: CefrLevel,
    userDisplayName: String,
    savedWordCount: Int,
    todayPlan: List<TodayPlanItem>,
    onSelectDailyGoal: (Int) -> Unit,
    onPlanAction: (TodayPlanAction) -> Unit,
    onOpenFormulaBank: () -> Unit
) {
    val progress = uiState.progress
    val greetingName = userDisplayName.substringBefore(" ").takeIf { it.isNotBlank() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            NordicHeroBanner(
                badgeText = "LỘ TRÌNH ${userLevel.code} · SUOMI PRO",
                title = if (greetingName != null) "Moi $greetingName! Hôm nay học gì?" else "Moi! Kế hoạch tiếng Phần Lan hôm nay",
                subtitle = "Mỗi ngày tích lũy XP đều đặn, ôn đúng lịch SRS và xử lý gọn từng điểm yếu ngữ pháp."
            )
        }

        // Daily Goal + Streak + XP Card
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.TrackChanges,
                                contentDescription = null,
                                tint = FinlandBlue,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "Mục tiêu ngày",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = if (progress.isDailyGoalReached) AccentEmerald.copy(alpha = 0.16f) else FinlandBlue.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = "${progress.todayXp} / ${progress.dailyGoalXp} XP",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (progress.isDailyGoalReached) AccentEmerald else FinlandBlue,
                                modifier = Modifier
                                    .padding(horizontal = 12.dp, vertical = 4.dp)
                                    .testTag("today_xp_counter")
                            )
                        }
                    }

                    LinearProgressIndicator(
                        progress = { progress.goalProgressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = if (progress.isDailyGoalReached) AccentEmerald else FinlandBlue,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
                    )

                    Text(
                        text = if (progress.isDailyGoalReached) {
                            "Tuyệt vời! Bạn đã đạt mục tiêu hôm nay — tiếp tục để tăng tổng XP nhé."
                        } else {
                            "Còn ${progress.dailyGoalXp - progress.todayXp} XP nữa để hoàn thành mục tiêu hôm nay."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // 3 Key Metric Tiles: Streak, Total XP, Saved Words
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatMiniCard(
                            icon = Icons.Filled.LocalFireDepartment,
                            tint = AccentAmber,
                            value = "${progress.currentStreakDays} ngày",
                            label = "Chuỗi · Kỷ lục ${progress.longestStreakDays}",
                            modifier = Modifier
                                .weight(1f)
                                .testTag("today_streak_card")
                        )
                        StatMiniCard(
                            icon = Icons.Filled.Stars,
                            tint = AccentPurple,
                            value = "${progress.totalXp}",
                            label = "Tổng XP tích lũy",
                            modifier = Modifier.weight(1f)
                        )
                        StatMiniCard(
                            icon = Icons.AutoMirrored.Filled.MenuBook,
                            tint = SuomiTeal,
                            value = "$savedWordCount",
                            label = "Từ đã lưu",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Text(
                        text = "Chọn mức mục tiêu mỗi ngày:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DEFAULT_DAILY_GOAL_OPTIONS.forEach { option ->
                            val selected = progress.dailyGoalXp == option.xp
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectDailyGoal(option.xp) },
                                label = {
                                    Text(
                                        text = "${option.label} (${option.subtitle.substringBefore(" ·")})",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = FinlandBlue.copy(alpha = 0.14f),
                                    selectedLabelColor = FinlandBlue
                                ),
                                modifier = Modifier.testTag("goal_chip_${option.xp}")
                            )
                        }
                    }
                }
            }
        }

        // Today's Plan Section
        item {
            Text(
                text = "Kế hoạch hôm nay",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                text = "Tự động sắp xếp từ lịch ôn SRS và danh sách điểm yếu của bạn.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(todayPlan, key = { it.id }) { item ->
            TodayPlanCard(
                item = item,
                onClick = { onPlanAction(item.action) }
            )
        }

        // CEFR Level Progress Card (A1 -> B2)
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tiến độ theo cấp độ",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${progress.studiedFormulaIds.size}/${GrammarFormulaBank.formulas.size} công thức",
                            style = MaterialTheme.typography.labelMedium,
                            color = FinlandBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    uiState.levelProgress.forEach { row ->
                        CefrProgressRowItem(
                            row = row,
                            isCurrentUserLevel = row.levelCode.equals(userLevel.code, ignoreCase = true)
                        )
                    }

                    Button(
                        onClick = onOpenFormulaBank,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("open_128_formulas_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Mở kho 128 công thức ngữ pháp")
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun TodayPlanCard(
    item: TodayPlanItem,
    onClick: () -> Unit
) {
    val accent = when {
        item.isCompleted -> AccentEmerald
        item.action == TodayPlanAction.OPEN_DAILY_GRAMMAR -> AccentPurple
        item.action == TodayPlanAction.OPEN_WEAKNESS_PRACTICE -> AccentRose
        item.action == TodayPlanAction.OPEN_SRS_FLASHCARDS -> FinlandBlue
        item.action == TodayPlanAction.OPEN_GRAMMAR_BANK -> AccentPurple
        else -> SuomiTeal
    }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("today_plan_${item.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = accent.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = item.badgeText,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = "+${item.xpReward} XP",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = AccentAmber
                    )
                }
                Text(
                    text = item.titleVi,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = item.subtitleVi,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = if (item.isCompleted) Icons.Filled.CheckCircle else Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = item.titleVi,
                tint = accent,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun CefrProgressRowItem(
    row: CefrLevelProgress,
    isCurrentUserLevel: Boolean
) {
    val barColor = when (row.levelCode) {
        "A1" -> AccentEmerald
        "A2" -> SuomiTeal
        "B1" -> FinlandBlue
        else -> AccentPurple
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = barColor.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = row.levelCode,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = barColor,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = if (isCurrentUserLevel) "${row.titleVi} (Mục tiêu)" else row.titleVi,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = if (isCurrentUserLevel) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = "${row.studiedFormulas}/${row.totalFormulas}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        LinearProgressIndicator(
            progress = { row.fraction },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(999.dp)),
            color = barColor,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
        )
    }
}

@Composable
private fun GrammarFormulaBankSection(
    uiState: TodayUiState,
    onSearchQueryChange: (String) -> Unit,
    onSelectLevelFilter: (String) -> Unit,
    onSelectCategoryFilter: (String) -> Unit,
    onClearFilters: () -> Unit,
    onToggleFormulaExpanded: (String) -> Unit,
    onToggleFormulaStudied: (String) -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Search box + filters
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("grammar_search_input"),
                placeholder = {
                    Text("Tìm công thức (vd: K-P-T, rektio, partitiivi, puhekieli...)")
                },
                leadingIcon = {
                    Icon(Icons.Filled.Search, contentDescription = "Tìm kiếm")
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(Icons.Filled.Close, contentDescription = "Xóa từ khóa")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            // Level chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GrammarFormulaBank.allLevels.forEach { level ->
                    FilterChip(
                        selected = uiState.selectedLevelFilter == level,
                        onClick = { onSelectLevelFilter(level) },
                        label = { Text(level) },
                        modifier = Modifier.testTag("formula_level_$level")
                    )
                }
            }

            // Category chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GrammarFormulaBank.allCategories.forEach { category ->
                    FilterChip(
                        selected = uiState.selectedCategoryFilter == category,
                        onClick = { onSelectCategoryFilter(category) },
                        label = {
                            Text(
                                text = category,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hiển thị ${uiState.filteredFormulas.size} / ${GrammarFormulaBank.formulas.size} công thức",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.testTag("formula_count_label")
                )
                if (uiState.searchQuery.isNotBlank() ||
                    uiState.selectedLevelFilter != "Tất cả" ||
                    uiState.selectedCategoryFilter != "Tất cả"
                ) {
                    OutlinedButton(
                        onClick = onClearFilters,
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text("Xóa bộ lọc")
                    }
                }
            }
        }

        if (uiState.filteredFormulas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Không tìm thấy công thức phù hợp.",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Thử tìm từ khóa ngắn hơn như \"K-P-T\", \"rektio\", \"partitiivi\" hoặc xóa bộ lọc.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = onClearFilters,
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text("Xem đủ 128 công thức")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(
                    items = uiState.filteredFormulas,
                    key = { it.id }
                ) { formula ->
                    val indexNumber = remember(formula.id) {
                        GrammarFormulaBank.formulas.indexOfFirst { it.id == formula.id } + 1
                    }
                    GrammarFormulaCard(
                        number = indexNumber,
                        formula = formula,
                        isExpanded = uiState.expandedFormulaId == formula.id,
                        isStudied = formula.id in uiState.progress.studiedFormulaIds,
                        onToggleExpand = { onToggleFormulaExpanded(formula.id) },
                        onToggleStudied = { onToggleFormulaStudied(formula.id) },
                        onSpeakFinnish = onSpeakFinnish
                    )
                }
            }
        }
    }
}

@Composable
private fun GrammarFormulaCard(
    number: Int,
    formula: GrammarFormula,
    isExpanded: Boolean,
    isStudied: Boolean,
    onToggleExpand: () -> Unit,
    onToggleStudied: () -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    val levelColor = when (formula.level) {
        "A1" -> AccentEmerald
        "A2" -> SuomiTeal
        "B1" -> FinlandBlue
        else -> AccentPurple
    }

    Card(
        onClick = onToggleExpand,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = 1.dp,
            color = if (isStudied) AccentEmerald.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("grammar_card_${formula.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = levelColor.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "#$number · ${formula.level}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = levelColor,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = formula.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    val cleanTitle = remember(formula.titleVi) {
                        formula.titleVi.replaceFirst(Regex("^\\d+\\.\\s*"), "")
                    }
                    Text(
                        text = cleanTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = formula.rulePattern,
                        style = MaterialTheme.typography.bodySmall,
                        color = FinlandBlue,
                        fontWeight = FontWeight.Medium,
                        maxLines = if (isExpanded) Int.MAX_VALUE else 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (isExpanded) "Thu gọn" else "Mở chi tiết",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (isStudied) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Đã học",
                            tint = AccentEmerald,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    if (formula.detail != null) {
                        GrammarFormulaDetailSections(
                            detail = formula.detail,
                            onSpeakFinnish = onSpeakFinnish
                        )
                    } else {
                        // Memory Tip
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Mẹo ghi nhớ",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiTeal
                                )
                                Text(
                                    text = formula.memoryTipVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        // Common Mistake
                        if (formula.commonMistakeVi.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = AccentRose.copy(alpha = 0.08f),
                                border = BorderStroke(1.dp, AccentRose.copy(alpha = 0.25f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "Lỗi người Việt hay gặp",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = AccentRose
                                    )
                                    Text(
                                        text = formula.commonMistakeVi,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        // Examples with TTS
                        Text(
                            text = "Ví dụ thực tế",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        formula.examples.forEach { (fi, vi) ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Text(
                                            text = fi,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = vi,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(
                                        onClick = { onSpeakFinnish(fi) }
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = "Nghe phát âm ví dụ",
                                            tint = FinlandBlue
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Mark studied toggle (+5 XP)
                    Button(
                        onClick = onToggleStudied,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("toggle_studied_${formula.id}"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isStudied) AccentEmerald else FinlandBlue
                        )
                    ) {
                        Icon(
                            imageVector = if (isStudied) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isStudied) "Đã nắm vững công thức này" else "Đánh dấu đã hiểu (+5 XP)")
                    }
                }
            }
        }
    }
}
