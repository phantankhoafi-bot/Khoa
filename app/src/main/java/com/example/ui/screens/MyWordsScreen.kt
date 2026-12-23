package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.FormatListBulleted
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DataUiState
import com.example.model.SavedWord

private enum class WordsSubMode { LIST, FLASHCARDS }
private enum class MasteryFilter(val label: String) {
    ALL("Tất cả"),
    LEARNING("Cần ôn"),
    MASTERED("Đã thuộc")
}

@Composable
fun MyWordsScreen(
    wordsState: DataUiState<List<SavedWord>>,
    onAddWord: (String, String, String, String, String, String, String) -> Unit,
    onUpdateWord: (String, String, String, String, String, String, String, String) -> Unit,
    onRecordReview: (SavedWord, Long) -> Unit,
    onDeleteWord: (SavedWord) -> Unit
) {
    var mode by remember { mutableStateOf(WordsSubMode.LIST) }
    var searchQuery by remember { mutableStateOf("") }
    var masteryFilter by remember { mutableStateOf(MasteryFilter.ALL) }
    var showAddDialog by remember { mutableStateOf(false) }
    var editingWord by remember { mutableStateOf<SavedWord?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
                .align(Alignment.TopCenter)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterChip(
                    selected = mode == WordsSubMode.LIST,
                    onClick = { mode = WordsSubMode.LIST },
                    label = { Text("Danh sách từ") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.FormatListBulleted,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    modifier = Modifier.testTag("words_mode_list_chip")
                )
                FilterChip(
                    selected = mode == WordsSubMode.FLASHCARDS,
                    onClick = { mode = WordsSubMode.FLASHCARDS },
                    label = { Text("Ôn Flashcard") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Style,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    modifier = Modifier.testTag("words_mode_flashcard_chip")
                )
            }

            when (wordsState) {
                is DataUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is DataUiState.Error -> {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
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
                    if (allWords.isEmpty()) {
                        EmptyVocabularyState(onAddClick = { showAddDialog = true })
                    } else if (mode == WordsSubMode.FLASHCARDS) {
                        FlashcardReviewPane(
                            words = allWords,
                            onRecordReview = onRecordReview,
                            onBackToList = { mode = WordsSubMode.LIST }
                        )
                    } else {
                        val filteredWords = remember(allWords, searchQuery, masteryFilter) {
                            allWords.filter { word ->
                                val matchesFilter = when (masteryFilter) {
                                    MasteryFilter.ALL -> true
                                    MasteryFilter.LEARNING -> word.masteryLevel < 3L
                                    MasteryFilter.MASTERED -> word.masteryLevel >= 3L
                                }
                                val q = searchQuery.trim()
                                val matchesQuery = q.isEmpty() ||
                                    word.finnish.contains(q, ignoreCase = true) ||
                                    word.vietnamese.contains(q, ignoreCase = true) ||
                                    word.spokenForm.contains(q, ignoreCase = true)
                                matchesFilter && matchesQuery
                            }
                        }

                        Column(modifier = Modifier.fillMaxSize()) {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = { Text("Tìm từ tiếng Phần Lan hoặc tiếng Việt...") },
                                leadingIcon = {
                                    Icon(Icons.Filled.Search, contentDescription = null)
                                },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                                    .testTag("words_search_input")
                            )

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                MasteryFilter.entries.forEach { f ->
                                    FilterChip(
                                        selected = masteryFilter == f,
                                        onClick = { masteryFilter = f },
                                        label = { Text(f.label) },
                                        modifier = Modifier.testTag("words_filter_${f.name.lowercase()}")
                                    )
                                }
                            }

                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(
                                    start = 16.dp,
                                    end = 16.dp,
                                    top = 4.dp,
                                    bottom = 88.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                items(filteredWords, key = { it.id }) { word ->
                                    SavedWordCard(
                                        word = word,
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

        if (mode == WordsSubMode.LIST) {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .testTag("words_add_fab")
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Thêm từ mới"
                )
            }
        }
    }

    if (showAddDialog) {
        WordEditorDialog(
            title = "Thêm từ vựng mới",
            initial = null,
            onDismiss = { showAddDialog = false },
            onConfirm = { fi, vi, type, forms, spoken, ex, notes ->
                showAddDialog = false
                onAddWord(fi, vi, type, forms, spoken, ex, notes)
            }
        )
    }

    editingWord?.let { target ->
        WordEditorDialog(
            title = "Chỉnh sửa từ vựng",
            initial = target,
            onDismiss = { editingWord = null },
            onConfirm = { fi, vi, type, forms, spoken, ex, notes ->
                editingWord = null
                onUpdateWord(target.id, fi, vi, type, forms, spoken, ex, notes)
            }
        )
    }
}

@Composable
private fun EmptyVocabularyState(onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_vocab_empty_1798058894752),
            contentDescription = "Sổ tay học từ vựng trống",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 320.dp)
                .height(210.dp)
                .clip(RoundedCornerShape(22.dp))
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Kho từ của bạn đang trống",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Hãy lưu từ trực tiếp từ mục Ngữ pháp hoặc Dịch, hoặc tự thêm từ mới để luyện tập với thẻ Flashcard.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))
        Button(
            onClick = onAddClick,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .height(48.dp)
                .testTag("words_empty_add_button")
        ) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Thêm từ đầu tiên")
        }
    }
}

@Composable
private fun SavedWordCard(
    word: SavedWord,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Surface(
        onClick = { expanded = !expanded },
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_word_card_${word.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = word.finnish,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (word.wordType.isNotBlank()) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = word.wordType,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = word.vietnamese,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                MasteryDots(level = word.masteryLevel.toInt())
                IconButton(
                    onClick = onEdit,
                    modifier = Modifier.testTag("edit_word_${word.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Sửa từ",
                        modifier = Modifier.size(19.dp)
                    )
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_word_${word.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Xoá từ",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                Spacer(modifier = Modifier.height(8.dp))
                if (word.keyForms.isNotBlank()) {
                    Text(
                        text = "Các dạng: ${word.keyForms}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }
                if (word.spokenForm.isNotBlank()) {
                    Text(
                        text = "Puhekieli: ${word.spokenForm}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }
                if (word.exampleSentence.isNotBlank()) {
                    Text(
                        text = "Ví dụ: ${word.exampleSentence}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }
                if (word.notes.isNotBlank()) {
                    Text(
                        text = "Ghi chú: ${word.notes}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun MasteryDots(level: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
        for (i in 1..3) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color = if (i <= level) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.outlineVariant,
                        shape = CircleShape
                    )
            )
        }
    }
}

@Composable
private fun FlashcardReviewPane(
    words: List<SavedWord>,
    onRecordReview: (SavedWord, Long) -> Unit,
    onBackToList: () -> Unit
) {
    var deck by remember(words.map { it.id }) { mutableStateOf(words.sortedBy { it.masteryLevel }) }
    var currentIndex by remember(deck) { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    var sessionDone by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = spring(stiffness = 280f, dampingRatio = 0.8f),
        label = "flashcard_flip"
    )

    if (sessionDone || currentIndex >= deck.size) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Hyvää työtä!",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Bạn vừa ôn xong toàn bộ ${deck.size} thẻ từ vựng!",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = {
                        deck = words.shuffled()
                        currentIndex = 0
                        flipped = false
                        sessionDone = false
                    },
                    modifier = Modifier.testTag("flashcard_restart_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Ôn lại bộ thẻ")
                }
                OutlinedButton(onClick = onBackToList) {
                    Text("Về danh sách")
                }
            }
        }
        return
    }

    val currentWord = deck[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Thẻ ${currentIndex + 1} / ${deck.size}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            IconButton(
                onClick = {
                    deck = words.shuffled()
                    currentIndex = 0
                    flipped = false
                },
                modifier = Modifier.testTag("flashcard_shuffle_button")
            ) {
                Icon(Icons.Filled.Shuffle, contentDescription = "Trộn thẻ")
            }
        }

        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / deck.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(999.dp))
        )

        Spacer(modifier = Modifier.height(18.dp))

        Surface(
            shape = RoundedCornerShape(26.dp),
            color = if (rotation <= 90f) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primaryContainer,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            tonalElevation = 4.dp,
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
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (currentWord.wordType.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = currentWord.wordType,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                        Text(
                            text = currentWord.finnish,
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        if (currentWord.spokenForm.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Puhekieli: ${currentWord.spokenForm}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Flip,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Chạm để lật xem nghĩa tiếng Việt",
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
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = currentWord.vietnamese,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            textAlign = TextAlign.Center
                        )
                        if (currentWord.keyForms.isNotBlank()) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = currentWord.keyForms,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        if (currentWord.exampleSentence.isNotBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = currentWord.exampleSentence,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                textAlign = TextAlign.Center
                            )
                        }
                        if (currentWord.notes.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = currentWord.notes,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        fun advanceWithRating(newMastery: Long) {
            onRecordReview(currentWord, newMastery)
            flipped = false
            if (currentIndex + 1 >= deck.size) {
                sessionDone = true
            } else {
                currentIndex += 1
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { advanceWithRating(0L) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("flashcard_rate_again")
            ) {
                Text("Chưa nhớ")
            }
            FilledTonalButton(
                onClick = { advanceWithRating((currentWord.masteryLevel + 1L).coerceAtMost(2L)) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("flashcard_rate_good")
            ) {
                Text("Hơi nhớ")
            }
            Button(
                onClick = { advanceWithRating(3L) },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("flashcard_rate_easy")
            ) {
                Text("Thuộc lòng")
            }
        }
    }
}

@Composable
private fun WordEditorDialog(
    title: String,
    initial: SavedWord?,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String, String, String, String) -> Unit
) {
    var finnish by remember { mutableStateOf(initial?.finnish.orEmpty()) }
    var vietnamese by remember { mutableStateOf(initial?.vietnamese.orEmpty()) }
    var wordType by remember { mutableStateOf(initial?.wordType.orEmpty()) }
    var keyForms by remember { mutableStateOf(initial?.keyForms.orEmpty()) }
    var spokenForm by remember { mutableStateOf(initial?.spokenForm.orEmpty()) }
    var exampleSentence by remember { mutableStateOf(initial?.exampleSentence.orEmpty()) }
    var notes by remember { mutableStateOf(initial?.notes.orEmpty()) }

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
                    onValueChange = { finnish = it.take(120) },
                    label = { Text("Từ tiếng Phần Lan (perusmuoto) *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("word_dialog_finnish_input")
                )
                OutlinedTextField(
                    value = vietnamese,
                    onValueChange = { vietnamese = it.take(300) },
                    label = { Text("Nghĩa tiếng Việt *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("word_dialog_vietnamese_input")
                )
                OutlinedTextField(
                    value = wordType,
                    onValueChange = { wordType = it.take(60) },
                    label = { Text("Loại từ (Danh từ, Động từ...)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = keyForms,
                    onValueChange = { keyForms = it.take(600) },
                    label = { Text("Các dạng biến cách / chia động từ") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = spokenForm,
                    onValueChange = { spokenForm = it.take(200) },
                    label = { Text("Văn nói (puhekieli)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = exampleSentence,
                    onValueChange = { exampleSentence = it.take(400) },
                    label = { Text("Câu ví dụ") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it.take(600) },
                    label = { Text("Ghi chú (k-p-t, ngữ cảnh...)") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(finnish, vietnamese, wordType, keyForms, spokenForm, exampleSentence, notes)
                },
                enabled = finnish.isNotBlank() && vietnamese.isNotBlank(),
                modifier = Modifier.testTag("word_dialog_save_button")
            ) {
                Text("Lưu")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Huỷ")
            }
        }
    )
}
