package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ComicChapter
import com.example.model.ComicStyle
import com.example.model.DataUiState
import com.example.model.SavedWord
import com.example.model.SmartDailyPlan
import com.example.ui.components.VoxelAmethyst
import com.example.ui.components.VoxelBlockCard
import com.example.ui.components.VoxelDiamond
import com.example.ui.components.VoxelGold
import com.example.ui.components.VoxelGrassDark
import com.example.ui.components.VoxelGrassGreen
import com.example.ui.components.VoxelSegmentedXpBar
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager

private enum class WordsSubMode(val label: String, val tag: String) {
    FLASHCARDS("🃏 Flashcard AI", "words_mode_flashcard_chip"),
    COMIC_STUDIO("🎨 Truyện tranh", "words_mode_comic_chip"),
    LIST("📦 Rương từ", "words_mode_list_chip")
}

private enum class MasteryFilter(val label: String) {
    ALL("Tất cả"),
    LEARNING("Cần ôn"),
    MASTERED("Đã thuộc")
}

@Composable
fun MyWordsScreen(
    wordsState: DataUiState<List<SavedWord>>,
    smartDailyPlan: SmartDailyPlan?,
    isBuildingSmartPlan: Boolean,
    selectedComicStyle: ComicStyle,
    comicChapters: List<ComicChapter>,
    isGeneratingComicScript: Boolean,
    comicError: String?,
    onRefreshSmartPlan: () -> Unit,
    onSelectComicStyle: (ComicStyle) -> Unit,
    onGenerateNextComicChapter: (Set<String>, String) -> Unit,
    onRetryComicArtwork: (String) -> Unit,
    onAddWord: (String, String, String, String, String, String, String) -> Unit,
    onUpdateWord: (String, String, String, String, String, String, String, String) -> Unit,
    onRecordReview: (SavedWord, Long) -> Unit,
    onDeleteWord: (SavedWord) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val ttsManager = remember(context) { FinnishTtsManager(context) }
    DisposableEffect(ttsManager) {
        onDispose { ttsManager.shutdown() }
    }

    var mode by remember { mutableStateOf(WordsSubMode.FLASHCARDS) }
    var searchQuery by remember { mutableStateOf("") }
    var masteryFilter by remember { mutableStateOf(MasteryFilter.ALL) }
    var showAddDialog by remember { mutableStateOf(false) }
    var editingWord by remember { mutableStateOf<SavedWord?>(null) }

    val speakFinnish: (String) -> Unit = { phrase ->
        if (!ttsManager.speak(phrase, slow = false)) {
            onShowMessage("Thiết bị chưa tải gói giọng đọc tiếng Phần Lan (fi-FI).")
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .align(Alignment.TopCenter)
        ) {
            // --- 3-Way Blocky Voxel Sub-Tab Bar ---
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, SuomiBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    WordsSubMode.entries.forEach { tab ->
                        val selected = mode == tab
                        Surface(
                            onClick = { mode = tab },
                            shape = RoundedCornerShape(10.dp),
                            color = when {
                                selected && tab == WordsSubMode.COMIC_STUDIO -> SuomiVioletAi
                                selected && tab == WordsSubMode.FLASHCARDS -> VoxelGrassDark
                                selected -> SuomiCyanPrimary
                                else -> Color.Transparent
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag(tab.tag)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            when (wordsState) {
                is DataUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = VoxelGrassGreen)
                    }
                }

                is DataUiState.Error -> {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = wordsState.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }

                is DataUiState.Success -> {
                    val allWords = wordsState.data
                    when (mode) {
                        WordsSubMode.COMIC_STUDIO -> {
                            ComicStudioSection(
                                savedWords = allWords,
                                selectedStyle = selectedComicStyle,
                                chapters = comicChapters,
                                isGeneratingScript = isGeneratingComicScript,
                                comicError = comicError,
                                onSelectStyle = onSelectComicStyle,
                                onGenerateNextChapter = onGenerateNextComicChapter,
                                onRetryArtwork = onRetryComicArtwork,
                                onSpeakFinnish = speakFinnish
                            )
                        }

                        WordsSubMode.FLASHCARDS -> {
                            if (allWords.isEmpty()) {
                                EmptyWordsState(
                                    onAddClick = { showAddDialog = true },
                                    onGoComic = { mode = WordsSubMode.COMIC_STUDIO }
                                )
                            } else {
                                SmartDailyFlashcardDeck(
                                    words = allWords,
                                    smartPlan = smartDailyPlan,
                                    isBuildingPlan = isBuildingSmartPlan,
                                    onRefreshSmartPlan = onRefreshSmartPlan,
                                    onRecordReview = onRecordReview,
                                    onSpeakFinnish = speakFinnish,
                                    onGoToComicStudio = { mode = WordsSubMode.COMIC_STUDIO }
                                )
                            }
                        }

                        WordsSubMode.LIST -> {
                            if (allWords.isEmpty()) {
                                EmptyWordsState(
                                    onAddClick = { showAddDialog = true },
                                    onGoComic = { mode = WordsSubMode.COMIC_STUDIO }
                                )
                            } else {
                                val filtered = remember(allWords, searchQuery, masteryFilter) {
                                    allWords.filter { word ->
                                        val matchesFilter = when (masteryFilter) {
                                            MasteryFilter.ALL -> true
                                            MasteryFilter.LEARNING -> word.masteryLevel < 4L
                                            MasteryFilter.MASTERED -> word.masteryLevel >= 4L
                                        }
                                        val q = searchQuery.trim().lowercase()
                                        val matchesSearch = q.isEmpty() ||
                                            word.finnish.lowercase().contains(q) ||
                                            word.vietnamese.lowercase().contains(q) ||
                                            word.notes.lowercase().contains(q)
                                        matchesFilter && matchesSearch
                                    }
                                }

                                LazyColumn(
                                    modifier = Modifier.fillMaxSize(),
                                    contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 96.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    // AnkiDroid Export + Add Row
                                    item {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Button(
                                                onClick = {
                                                    val ankiTxt = buildAnkiDroidTxt(allWords)
                                                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                                        type = "text/plain"
                                                        putExtra(Intent.EXTRA_SUBJECT, "SUOMI_PRO_AnkiDroid.txt")
                                                        putExtra(Intent.EXTRA_TEXT, ankiTxt)
                                                    }
                                                    context.startActivity(
                                                        Intent.createChooser(sendIntent, "Xuất file .txt cho AnkiDroid")
                                                    )
                                                },
                                                colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .testTag("export_ankidroid_button")
                                            ) {
                                                Icon(Icons.Filled.FileDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = "Xuất .txt AnkiDroid (${allWords.size})",
                                                    color = MaterialTheme.colorScheme.onPrimary,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }

                                    item {
                                        OutlinedTextField(
                                            value = searchQuery,
                                            onValueChange = { searchQuery = it },
                                            placeholder = { Text("Tìm từ tiếng Phần Lan hoặc tiếng Việt...") },
                                            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                                            singleLine = true,
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("words_search_input")
                                        )
                                    }

                                    item {
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            MasteryFilter.entries.forEach { f ->
                                                FilterChip(
                                                    selected = masteryFilter == f,
                                                    onClick = { masteryFilter = f },
                                                    label = { Text(f.label) },
                                                    modifier = Modifier.testTag("words_filter_${f.name.lowercase()}")
                                                )
                                            }
                                        }
                                    }

                                    items(filtered, key = { it.id }) { word ->
                                        SavedWordCard(
                                            word = word,
                                            onSpeak = { speakFinnish(word.finnish) },
                                            onEdit = { editingWord = word },
                                            onDelete = { onDeleteWord(word) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (mode == WordsSubMode.LIST) {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = VoxelGrassDark,
                contentColor = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(18.dp)
                    .testTag("add_word_fab")
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Thêm từ mới vào Rương")
            }
        }
    }

    if (showAddDialog) {
        WordEditorDialog(
            title = "💎 Thêm từ mới vào Rương",
            initialWord = null,
            onDismiss = { showAddDialog = false },
            onSave = { fi, vi, type, forms, spoken, ex, notes ->
                onAddWord(fi, vi, type, forms, spoken, ex, notes)
                showAddDialog = false
            }
        )
    }

    editingWord?.let { target ->
        WordEditorDialog(
            title = "Chỉnh sửa từ vựng",
            initialWord = target,
            onDismiss = { editingWord = null },
            onSave = { fi, vi, type, forms, spoken, ex, notes ->
                onUpdateWord(target.id, fi, vi, type, forms, spoken, ex, notes)
                editingWord = null
            }
        )
    }
}

private fun buildAnkiDroidTxt(words: List<SavedWord>): String {
    return words.joinToString("\n") { w ->
        val front = w.finnish.replace("\t", " ").replace("\n", " ")
        val backParts = buildList {
            if (w.vietnamese.isNotBlank()) add(w.vietnamese)
            if (w.keyForms.isNotBlank()) add("Biến cách: ${w.keyForms}")
            if (w.exampleSentence.isNotBlank()) add("Ví dụ: ${w.exampleSentence}")
            if (w.notes.isNotBlank()) add("Ghi chú: ${w.notes}")
        }.joinToString("<br>").replace("\t", " ").replace("\n", " ")
        "$front\t$backParts"
    }
}

@Composable
private fun EmptyWordsState(
    onAddClick: () -> Unit,
    onGoComic: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_voxel_nordic_world_1798066198308),
            contentDescription = "Rương từ vựng trống",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(16.dp))
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "📦 Rương từ vựng còn trống",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Hãy bấm lưu từ khi mổ xẻ báo ở tab Đọc, hoặc thêm từ mới tại đây để ôn Flashcard mỗi ngày và cho AI vẽ truyện tranh Doraemon/Songoku!",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = VoxelGrassDark),
            modifier = Modifier.testTag("empty_add_word_button")
        ) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Thêm từ đầu tiên", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = onGoComic) {
            Text("🎨 Thử vẽ Truyện tranh AI ngay")
        }
    }
}

@Composable
private fun SavedWordCard(
    word: SavedWord,
    onSpeak: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    VoxelBlockCard(
        accentColor = if (word.masteryLevel >= 4L) VoxelGrassGreen else VoxelDiamond,
        modifier = Modifier.testTag("saved_word_card_${word.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = word.finnish,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    if (word.wordType.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = SuomiSurfaceElevated
                        ) {
                            Text(
                                text = word.wordType,
                                style = MaterialTheme.typography.labelSmall,
                                color = VoxelDiamond,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = word.vietnamese,
                    style = MaterialTheme.typography.bodyMedium,
                    color = VoxelGrassGreen
                )
                if (word.keyForms.isNotBlank()) {
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = word.keyForms,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1)
                    )
                }
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = "⭐ Thành thạo: ${word.masteryLevel}/5 · Đã ôn: ${word.reviewCount} lần",
                    style = MaterialTheme.typography.labelSmall,
                    color = VoxelGold
                )
            }
            Row {
                IconButton(onClick = onSpeak) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Nghe phát âm ${word.finnish}",
                        tint = VoxelDiamond
                    )
                }
                IconButton(
                    onClick = onEdit,
                    modifier = Modifier.testTag("edit_word_${word.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Chỉnh sửa ${word.finnish}",
                        tint = Color.White
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_word_${word.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Xoá ${word.finnish}",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
private fun SmartDailyFlashcardDeck(
    words: List<SavedWord>,
    smartPlan: SmartDailyPlan?,
    isBuildingPlan: Boolean,
    onRefreshSmartPlan: () -> Unit,
    onRecordReview: (SavedWord, Long) -> Unit,
    onSpeakFinnish: (String) -> Unit,
    onGoToComicStudio: () -> Unit
) {
    // Build adaptive daily order: if AI plan exists, follow AI difficulty order;
    // otherwise locally interleave hard/due old words + newly added words automatically!
    val orderedDeck = remember(words, smartPlan) {
        val byId = words.associateBy { it.id }
        if (smartPlan != null && smartPlan.items.isNotEmpty()) {
            val aiOrdered = smartPlan.items
                .sortedByDescending { it.priorityScore }
                .mapNotNull { byId[it.wordId] }
            val remaining = words.filter { w -> aiOrdered.none { it.id == w.id } }
            aiOrdered + remaining
        } else {
            val nowMs = System.currentTimeMillis()
            val newToday = words.filter {
                val ageHours = (nowMs - (it.createdAt?.toDate()?.time ?: nowMs)) / 3_600_000L
                ageHours <= 24L || it.reviewCount == 0L
            }.sortedByDescending { it.createdAt?.toDate()?.time ?: 0L }
            val oldByDifficulty = words.filter { it !in newToday }
                .sortedWith(compareBy<SavedWord> { it.masteryLevel }.thenBy { it.reviewCount })
            // Interleave: hard old word, new word, hard old word, new word...
            buildList {
                val maxLen = maxOf(oldByDifficulty.size, newToday.size)
                for (i in 0 until maxLen) {
                    if (i < oldByDifficulty.size) add(oldByDifficulty[i])
                    if (i < newToday.size) add(newToday[i])
                }
            }
        }
    }

    val planByWordId = remember(smartPlan) {
        smartPlan?.items?.associateBy { it.wordId }.orEmpty()
    }

    var deck by remember(orderedDeck) { mutableStateOf(orderedDeck) }
    var currentIndex by remember(orderedDeck) { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = spring(stiffness = 380f),
        label = "flashcard_flip"
    )

    if (deck.isEmpty() || currentIndex >= deck.size) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            VoxelBlockCard(accentColor = VoxelGrassGreen) {
                Text(
                    text = "🏆 Hoàn thành buổi ôn Flashcard hôm nay!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = VoxelGrassGreen,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Bạn đã quét sạch ${deck.size} thẻ từ vựng. Giờ thử biến các từ mới thành 1 trang truyện tranh Doraemon/Songoku để nhớ siêu lâu nhé!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onGoToComicStudio,
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🎨 Vẽ Truyện Tranh AI từ từ mới", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        currentIndex = 0
                        flipped = false
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("flashcard_restart_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Ôn lại vòng nữa")
                }
            }
        }
        return
    }

    val currentWord = deck[currentIndex]
    val aiHint = planByWordId[currentWord.id]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- AI Adaptive Scheduler Strip ---
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = SuomiSurfaceInput,
            border = BorderStroke(1.dp, VoxelAmethyst.copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (smartPlan?.generatedByAi == true) "🧠 AI đã xếp lịch theo độ khó" else "⚡ Tự trộn từ cũ khó + từ mới hôm nay",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = VoxelAmethyst
                    )
                    Text(
                        text = smartPlan?.headlineVi ?: "Thẻ ${currentIndex + 1}/${deck.size} · Bấm nút bên cạnh để AI phân tích sâu hơn.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1),
                        maxLines = 2
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = onRefreshSmartPlan,
                    enabled = !isBuildingPlan,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier.testTag("ai_smart_schedule_button")
                ) {
                    if (isBuildingPlan) {
                        CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = Color.White)
                    } else {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("AI xếp", style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🃏 Thẻ ${currentIndex + 1} / ${deck.size}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = VoxelGrassGreen
            )
            Row {
                IconButton(onClick = { onSpeakFinnish(currentWord.finnish) }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Nghe từ này",
                        tint = VoxelDiamond
                    )
                }
                IconButton(
                    onClick = {
                        deck = words.shuffled()
                        currentIndex = 0
                        flipped = false
                    },
                    modifier = Modifier.testTag("flashcard_shuffle_button")
                ) {
                    Icon(Icons.Filled.Shuffle, contentDescription = "Trộn ngẫu nhiên", tint = Color.White)
                }
            }
        }

        VoxelSegmentedXpBar(
            progress = (currentIndex + 1).toFloat() / deck.size.toFloat(),
            segments = 12,
            activeColor = VoxelGrassGreen
        )

        Spacer(modifier = Modifier.height(12.dp))

        // --- Tactile 3D Flipping Voxel Flashcard ---
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (rotation <= 90f) MaterialTheme.colorScheme.surface else Color(0xFF102A3A),
            border = BorderStroke(
                2.dp,
                if (rotation <= 90f) VoxelDiamond else VoxelGrassGreen
            ),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clickable { flipped = !flipped }
                .testTag("flashcard_surface")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp),
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        val tagText = aiHint?.difficultyTagVi
                            ?: if (currentWord.reviewCount == 0L) "🆕 Từ mới" else "🔁 Từ cũ · Mức ${currentWord.masteryLevel}/5"
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (currentWord.masteryLevel <= 2L) SuomiVioletAi.copy(alpha = 0.28f) else VoxelGrassDark.copy(alpha = 0.7f),
                            border = BorderStroke(1.dp, VoxelAmethyst)
                        ) {
                            Text(
                                text = tagText,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        if (aiHint != null) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = aiHint.reasonVi,
                                style = MaterialTheme.typography.bodySmall,
                                color = VoxelGold,
                                textAlign = TextAlign.Center
                            )
                        }
                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = currentWord.finnish,
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        if (currentWord.wordType.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentWord.wordType,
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
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .graphicsLayer { rotationY = 180f },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = currentWord.finnish,
                            style = MaterialTheme.typography.titleMedium,
                            color = VoxelDiamond
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = currentWord.vietnamese,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = VoxelGrassGreen,
                            textAlign = TextAlign.Center
                        )
                        if (currentWord.keyForms.isNotBlank()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = SuomiSurfaceInput,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = currentWord.keyForms,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                        if (currentWord.exampleSentence.isNotBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = currentWord.exampleSentence,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFE2E8F0),
                                textAlign = TextAlign.Center
                            )
                        }
                        if (currentWord.notes.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = currentWord.notes,
                                style = MaterialTheme.typography.bodySmall,
                                color = VoxelGold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        fun advanceWithRating(newMastery: Long) {
            onRecordReview(currentWord, newMastery)
            flipped = false
            currentIndex += 1
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { advanceWithRating((currentWord.masteryLevel - 1L).coerceAtLeast(0L)) },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("flashcard_again_button")
            ) {
                Text("Quên", color = MaterialTheme.colorScheme.onErrorContainer, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { advanceWithRating((currentWord.masteryLevel + 1L).coerceAtMost(5L)) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0E4D64)),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("flashcard_good_button")
            ) {
                Text("Nhớ sơ", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { advanceWithRating((currentWord.masteryLevel + 2L).coerceAtMost(5L)) },
                colors = ButtonDefaults.buttonColors(containerColor = VoxelGrassDark),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("flashcard_easy_button")
            ) {
                Text("Thuộc 💎", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun WordEditorDialog(
    title: String,
    initialWord: SavedWord?,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, String, String, String) -> Unit
) {
    var finnish by remember(initialWord) { mutableStateOf(initialWord?.finnish.orEmpty()) }
    var vietnamese by remember(initialWord) { mutableStateOf(initialWord?.vietnamese.orEmpty()) }
    var wordType by remember(initialWord) { mutableStateOf(initialWord?.wordType.orEmpty()) }
    var keyForms by remember(initialWord) { mutableStateOf(initialWord?.keyForms.orEmpty()) }
    var spokenForm by remember(initialWord) { mutableStateOf(initialWord?.spokenForm.orEmpty()) }
    var exampleSentence by remember(initialWord) { mutableStateOf(initialWord?.exampleSentence.orEmpty()) }
    var notes by remember(initialWord) { mutableStateOf(initialWord?.notes.orEmpty()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = finnish,
                    onValueChange = { finnish = it },
                    label = { Text("Tiếng Phần Lan *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("word_dialog_finnish")
                )
                OutlinedTextField(
                    value = vietnamese,
                    onValueChange = { vietnamese = it },
                    label = { Text("Nghĩa tiếng Việt *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("word_dialog_vietnamese")
                )
                OutlinedTextField(
                    value = wordType,
                    onValueChange = { wordType = it },
                    label = { Text("Loại từ (Danh từ, Động từ...)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = keyForms,
                    onValueChange = { keyForms = it },
                    label = { Text("Các dạng biến cách / chia động từ") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = exampleSentence,
                    onValueChange = { exampleSentence = it },
                    label = { Text("Câu ví dụ") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Ghi chú (K-P-T, rektio...)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (finnish.isNotBlank() && vietnamese.isNotBlank()) {
                        onSave(
                            finnish.trim(),
                            vietnamese.trim(),
                            wordType.trim(),
                            keyForms.trim(),
                            spokenForm.trim(),
                            exampleSentence.trim(),
                            notes.trim()
                        )
                    }
                },
                enabled = finnish.isNotBlank() && vietnamese.isNotBlank(),
                modifier = Modifier.testTag("word_dialog_save_button")
            ) {
                Text("Lưu")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Hủy")
            }
        }
    )
}
