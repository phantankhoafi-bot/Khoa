package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.example.R
import java.io.File
import com.example.model.ComicChapter
import com.example.model.ComicStyle
import com.example.model.DailySrsSummary
import com.example.model.DataUiState
import com.example.model.FlashcardAiInsight
import com.example.model.SavedWord
import com.example.model.SrsRating
import com.example.model.SrsWordRecord
import com.example.model.WeaknessOverview
import com.example.ui.components.VoxelBlockCard
import com.example.ui.components.VoxelDiamond
import com.example.ui.components.VoxelGold
import com.example.ui.components.VoxelGrassDark
import com.example.ui.components.VoxelGrassGreen
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager

private enum class WordsSubMode(val label: String, val tag: String) {
    FLASHCARDS("🃏 Flashcard", "words_mode_flashcard_chip"),
    COMIC_STUDIO("🐱 Truyện tranh", "words_mode_comic_chip"),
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
    dailySrsSummary: DailySrsSummary,
    srsRecords: Map<String, SrsWordRecord>,
    flashcardInsights: Map<String, FlashcardAiInsight>,
    loadingInsightWordId: String?,
    insightError: String?,
    weaknessOverview: WeaknessOverview?,
    isLoadingWeakness: Boolean,
    weaknessError: String?,
    selectedComicStyle: ComicStyle,
    comicChapters: List<ComicChapter>,
    isGeneratingComicScript: Boolean,
    comicError: String?,
    onRateFlashcard: (SavedWord, SrsRating) -> Unit,
    onRequestFlashcardAiHelp: (SavedWord) -> Unit,
    onRequestWeaknessOverview: () -> Unit,
    onSelectComicStyle: (ComicStyle) -> Unit,
    onGenerateNextComicChapter: (Set<String>, String) -> Unit,
    onAttachComicImage: (String, Uri) -> Unit,
    onAddWord: (String, String, String, String, String, String, String) -> Unit,
    onUpdateWord: (String, String, String, String, String, String, String, String) -> Unit,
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
                                .heightIn(min = 48.dp)
                                .testTag(tab.tag)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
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
                                onAttachImageToChapter = onAttachComicImage,
                                onSpeakFinnish = speakFinnish,
                                onShowMessage = onShowMessage
                            )
                        }

                        WordsSubMode.FLASHCARDS -> {
                            if (allWords.isEmpty()) {
                                EmptyWordsState(
                                    onAddClick = { showAddDialog = true },
                                    onGoComic = { mode = WordsSubMode.COMIC_STUDIO }
                                )
                            } else {
                                FlashcardReviewSection(
                                    allWords = allWords,
                                    dailySummary = dailySrsSummary,
                                    srsRecords = srsRecords,
                                    flashcardInsights = flashcardInsights,
                                    loadingInsightWordId = loadingInsightWordId,
                                    insightError = insightError,
                                    weaknessOverview = weaknessOverview,
                                    isLoadingWeakness = isLoadingWeakness,
                                    weaknessError = weaknessError,
                                    onRateCard = onRateFlashcard,
                                    onRequestAiHelp = onRequestFlashcardAiHelp,
                                    onRequestWeaknessOverview = onRequestWeaknessOverview,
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
                                val filtered = remember(allWords, searchQuery, masteryFilter, srsRecords) {
                                    allWords.filter { word ->
                                        val rec = srsRecords[word.id]
                                        val isMastered = (rec?.intervalDays ?: 0) >= 7 || word.masteryLevel >= 4L
                                        val matchesFilter = when (masteryFilter) {
                                            MasteryFilter.ALL -> true
                                            MasteryFilter.LEARNING -> !isMastered
                                            MasteryFilter.MASTERED -> isMastered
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
                                    contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 92.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    item {
                                        Button(
                                            onClick = {
                                                try {
                                                    val ankiTxt = buildAnkiDroidTxt(allWords)
                                                    val exportDir = File(context.cacheDir, "exports").apply { mkdirs() }
                                                    val exportFile = File(exportDir, "SUOMI_PRO_AnkiDroid.txt")
                                                    exportFile.writeText(ankiTxt, Charsets.UTF_8)
                                                    val uri = FileProvider.getUriForFile(
                                                        context,
                                                        "${context.packageName}.fileprovider",
                                                        exportFile
                                                    )
                                                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                                        type = "text/plain"
                                                        putExtra(Intent.EXTRA_SUBJECT, "SUOMI_PRO_AnkiDroid.txt")
                                                        putExtra(Intent.EXTRA_STREAM, uri)
                                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                    }
                                                    context.startActivity(
                                                        Intent.createChooser(sendIntent, "Xuất file .txt cho AnkiDroid")
                                                    )
                                                } catch (_: Exception) {
                                                    onShowMessage("Không xuất được file AnkiDroid lúc này. Vui lòng thử lại.")
                                                }
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .heightIn(min = 48.dp)
                                                .testTag("export_ankidroid_button")
                                        ) {
                                            Icon(Icons.Filled.FileDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "Xuất .txt AnkiDroid (${allWords.size} từ)",
                                                color = MaterialTheme.colorScheme.onPrimary,
                                                fontWeight = FontWeight.Bold
                                            )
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
                                            srsRecord = srsRecords[word.id],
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
                    .align(Alignment.BottomEnd)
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
            painter = painterResource(id = R.drawable.img_nordic_aurora_banner_1798103123596),
            contentDescription = "Rương từ vựng trống",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(16.dp))
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Kho từ vựng còn trống",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Hãy bấm lưu từ khi mổ xẻ bài đọc ở tab Đọc, hoặc thêm từ mới tại đây để ôn Flashcard 4 mức độ và tạo truyện tranh Mèo Lumi!",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onAddClick,
            colors = ButtonDefaults.buttonColors(containerColor = VoxelGrassDark),
            modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("empty_add_word_button")
        ) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Thêm từ đầu tiên", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = onGoComic, modifier = Modifier.heightIn(min = 48.dp)) {
            Text("Thử tạo Truyện tranh Mèo Lumi ngay")
        }
    }
}

@Composable
private fun SavedWordCard(
    word: SavedWord,
    srsRecord: SrsWordRecord?,
    onSpeak: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val scheduleText = remember(srsRecord) {
        if (srsRecord == null || srsRecord.totalReviews == 0) {
            "🆕 Từ mới chưa ôn"
        } else {
            val diffDays = ((srsRecord.nextDueAtMs - System.currentTimeMillis()) / 86_400_000L).toInt()
            val dueLabel = when {
                diffDays <= 0 -> "⏰ Đến hạn hôm nay"
                diffDays == 1 -> "📅 Ôn lại ngày mai"
                else -> "📅 Sau $diffDays ngày (chu kỳ ${srsRecord.intervalDays}n)"
            }
            val lapseSuffix = if (srsRecord.lapseCount > 0) " · Quên ${srsRecord.lapseCount} lần" else ""
            "$dueLabel$lapseSuffix"
        }
    }

    VoxelBlockCard(
        accentColor = if ((srsRecord?.intervalDays ?: 0) >= 7) VoxelGrassGreen else VoxelDiamond,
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
                    text = scheduleText,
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
