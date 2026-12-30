package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.UploadFile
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
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.data.EnrichedWordDraft
import com.example.data.VocabImportParser
import com.example.data.VocabImportUiState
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
import com.example.ui.components.VocabQuickImportDialog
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
import kotlinx.coroutines.launch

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
    vocabImportState: VocabImportUiState = VocabImportUiState(),
    onRateFlashcard: (SavedWord, SrsRating) -> Unit,
    onRequestFlashcardAiHelp: (SavedWord) -> Unit,
    onRequestWeaknessOverview: () -> Unit,
    onSelectComicStyle: (ComicStyle) -> Unit,
    onGenerateNextComicChapter: (Set<String>, String) -> Unit,
    onAttachComicImage: (String, Uri) -> Unit,
    onAddWord: (String, String, String, String, String, String, String) -> Unit,
    onImportWordsWithAi: (String, () -> Unit) -> Unit = { _, _ -> },
    onCancelVocabImport: () -> Unit = {},
    onAutoFillWordWithAi: suspend (String) -> Result<EnrichedWordDraft> = {
        Result.failure(IllegalStateException("Chưa kết nối AI."))
    },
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
    var showQuickImportDialog by remember { mutableStateOf(false) }
    var quickImportText by remember { mutableStateOf("") }
    var pickedTxtName by remember { mutableStateOf<String?>(null) }
    var editingWord by remember { mutableStateOf<SavedWord?>(null) }

    val txtFilePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        val displayName = runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
                if (c.moveToFirst()) c.getString(0) else null
            }
        }.getOrNull() ?: "danh_sach_tu.txt"

        VocabImportParser.readTextFromUri(context, uri)
            .onSuccess { text ->
                quickImportText = text
                pickedTxtName = displayName
                showQuickImportDialog = true
            }
            .onFailure { err ->
                onShowMessage(err.message ?: "Không đọc được file .txt đã chọn.")
            }
    }

    val launchTxtPicker: () -> Unit = {
        try {
            txtFilePicker.launch(arrayOf("text/plain", "text/*"))
        } catch (_: Exception) {
            onShowMessage("Không mở được trình chọn file trên thiết bị này.")
        }
    }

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
                                    onQuickImportClick = { showQuickImportDialog = true },
                                    onPickTxtClick = launchTxtPicker,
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
                                    onQuickImportClick = { showQuickImportDialog = true },
                                    onPickTxtClick = launchTxtPicker,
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
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Button(
                                                onClick = { showQuickImportDialog = true },
                                                colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 12.dp),
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .heightIn(min = 48.dp)
                                                    .testTag("quick_import_words_button")
                                            ) {
                                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = "Nhập từ (AI dịch)",
                                                    color = Color.White,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                            Button(
                                                onClick = launchTxtPicker,
                                                colors = ButtonDefaults.buttonColors(containerColor = VoxelGrassDark),
                                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 12.dp),
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .heightIn(min = 48.dp)
                                                    .testTag("import_txt_file_button")
                                            ) {
                                                Icon(Icons.Filled.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = "Nhập file .txt",
                                                    color = Color.White,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }

                                    if (vocabImportState.isImporting) {
                                        item {
                                            Surface(
                                                shape = RoundedCornerShape(12.dp),
                                                color = SuomiVioletAi.copy(alpha = 0.2f),
                                                border = BorderStroke(1.dp, SuomiVioletAi),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Row(
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        modifier = Modifier.weight(1f)
                                                    ) {
                                                        CircularProgressIndicator(
                                                            modifier = Modifier.size(18.dp),
                                                            strokeWidth = 2.dp,
                                                            color = SuomiCyanPrimary
                                                        )
                                                        Spacer(modifier = Modifier.width(10.dp))
                                                        Text(
                                                            text = vocabImportState.progressText.ifBlank { "✨ AI đang dịch & thêm từ..." },
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = Color.White
                                                        )
                                                    }
                                                    TextButton(onClick = onCancelVocabImport) {
                                                        Text("Dừng", color = SuomiCyanPrimary)
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    item {
                                        OutlinedButton(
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
                                            border = BorderStroke(1.dp, SuomiCyanPrimary),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .heightIn(min = 48.dp)
                                                .testTag("export_ankidroid_button")
                                        ) {
                                            Icon(
                                                Icons.Filled.FileDownload,
                                                contentDescription = null,
                                                tint = SuomiCyanPrimary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "Xuất .txt AnkiDroid (${allWords.size} từ)",
                                                color = SuomiCyanPrimary,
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

    if (showQuickImportDialog) {
        VocabQuickImportDialog(
            rawInput = quickImportText,
            pickedFileName = pickedTxtName,
            importState = vocabImportState,
            onInputChange = { quickImportText = it },
            onPickTxtFile = launchTxtPicker,
            onSubmitImport = {
                onImportWordsWithAi(quickImportText) {
                    quickImportText = ""
                    pickedTxtName = null
                    showQuickImportDialog = false
                }
            },
            onCancelImport = onCancelVocabImport,
            onDismiss = { showQuickImportDialog = false }
        )
    }

    if (showAddDialog) {
        WordEditorDialog(
            title = "💎 Thêm từ mới vào Rương",
            initialWord = null,
            onAutoFillWithAi = onAutoFillWordWithAi,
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
            onAutoFillWithAi = onAutoFillWordWithAi,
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
    onQuickImportClick: () -> Unit,
    onPickTxtClick: () -> Unit,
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
            text = "Nhập danh sách từ tiếng Phần Lan hoặc chọn file .txt để AI tự dịch & tạo ví dụ ngay, hoặc lưu từ khi mổ xẻ bài báo ở tab Đọc!",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onQuickImportClick,
            colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("empty_quick_import_button")
        ) {
            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Nhập từ nhanh (AI tự dịch & tạo ví dụ)", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onPickTxtClick,
            colors = ButtonDefaults.buttonColors(containerColor = VoxelGrassDark),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("empty_import_txt_button")
        ) {
            Icon(Icons.Filled.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Nhập từ file .txt", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(
            onClick = onAddClick,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("empty_add_word_button")
        ) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Thêm thủ công 1 từ")
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = onGoComic, modifier = Modifier.heightIn(min = 48.dp)) {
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
    onAutoFillWithAi: suspend (String) -> Result<EnrichedWordDraft>,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, String, String, String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var finnish by remember(initialWord) { mutableStateOf(initialWord?.finnish.orEmpty()) }
    var vietnamese by remember(initialWord) { mutableStateOf(initialWord?.vietnamese.orEmpty()) }
    var wordType by remember(initialWord) { mutableStateOf(initialWord?.wordType.orEmpty()) }
    var keyForms by remember(initialWord) { mutableStateOf(initialWord?.keyForms.orEmpty()) }
    var spokenForm by remember(initialWord) { mutableStateOf(initialWord?.spokenForm.orEmpty()) }
    var exampleSentence by remember(initialWord) { mutableStateOf(initialWord?.exampleSentence.orEmpty()) }
    var notes by remember(initialWord) { mutableStateOf(initialWord?.notes.orEmpty()) }
    var isAutoFilling by remember { mutableStateOf(false) }
    var autoFillError by remember { mutableStateOf<String?>(null) }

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
                    onValueChange = {
                        finnish = it
                        autoFillError = null
                    },
                    label = { Text("Tiếng Phần Lan *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("word_dialog_finnish")
                )
                Button(
                    onClick = {
                        if (isAutoFilling || finnish.isBlank()) return@Button
                        scope.launch {
                            isAutoFilling = true
                            autoFillError = null
                            onAutoFillWithAi(finnish)
                                .onSuccess { draft ->
                                    if (draft.finnish.isNotBlank()) finnish = draft.finnish
                                    vietnamese = draft.vietnamese
                                    wordType = draft.wordType
                                    keyForms = draft.keyForms
                                    spokenForm = draft.spokenForm
                                    exampleSentence = draft.exampleSentence
                                    notes = draft.notes
                                }
                                .onFailure { err ->
                                    autoFillError = err.message ?: "AI chưa dịch được từ này. Hãy thử lại."
                                }
                            isAutoFilling = false
                        }
                    },
                    enabled = !isAutoFilling && finnish.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("word_dialog_ai_autofill_button")
                ) {
                    if (isAutoFilling) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("AI đang dịch & tạo ví dụ...", color = Color.White)
                    } else {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("AI tự dịch, chia biến cách & tạo ví dụ", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                if (!autoFillError.isNullOrBlank()) {
                    Text(
                        text = autoFillError.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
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
                enabled = !isAutoFilling && finnish.isNotBlank() && vietnamese.isNotBlank(),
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
