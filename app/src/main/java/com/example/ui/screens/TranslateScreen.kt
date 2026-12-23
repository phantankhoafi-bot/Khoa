package com.example.ui.screens

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AiUiState
import com.example.model.CefrLevel
import com.example.model.TranslateDirection
import com.example.model.TranslationResult
import com.example.model.WordKeyForms
import com.example.ui.components.PhotoInputControls

@Composable
fun TranslateScreen(
    level: CefrLevel,
    translationState: AiUiState<TranslationResult>,
    savedFinnishSet: Set<String>,
    onTranslate: (String, Bitmap?, TranslateDirection) -> Unit,
    onSaveResult: (TranslationResult) -> Unit,
    onShowMessage: (String) -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    var attachedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var direction by remember { mutableStateOf(TranslateDirection.AUTO) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Dịch Việt ⇄ Phần Lan",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Nhập 1 từ đơn để xem đầy đủ các dạng biến cách/chia động từ, 2 ví dụ và puhekieli vs văn viết chuẩn.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TranslateDirection.entries.forEach { dir ->
                                FilterChip(
                                    selected = direction == dir,
                                    onClick = { direction = dir },
                                    label = { Text(dir.labelVi, style = MaterialTheme.typography.labelMedium) },
                                    modifier = Modifier.testTag("translate_dir_${dir.name.lowercase()}")
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("Ví dụ: kahvi, mennä, ngôi nhà, hoặc câu muốn dịch...") },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(14.dp),
                            trailingIcon = {
                                if (inputText.isNotEmpty()) {
                                    IconButton(
                                        onClick = { inputText = "" },
                                        modifier = Modifier.testTag("translate_clear_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Clear,
                                            contentDescription = "Xoá nội dung"
                                        )
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("translate_text_input")
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        PhotoInputControls(
                            selectedBitmap = attachedBitmap,
                            onBitmapSelected = { attachedBitmap = it },
                            onPermissionMessage = onShowMessage,
                            testTagPrefix = "translate"
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { onTranslate(inputText, attachedBitmap, direction) },
                            enabled = translationState !is AiUiState.Loading &&
                                (inputText.isNotBlank() || attachedBitmap != null),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("translate_submit_button")
                        ) {
                            if (translationState is AiUiState.Loading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.5.dp
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Đang dịch & tra cứu dạng từ...")
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.Translate,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Dịch ngay (mức ${level.code})")
                            }
                        }
                    }
                }
            }

            when (translationState) {
                is AiUiState.Idle -> {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            QuickLookupChip("talo (danh từ)", Modifier.weight(1f)) {
                                inputText = "talo"
                                onTranslate("talo", null, TranslateDirection.FI_TO_VI)
                            }
                            QuickLookupChip("puhua (động từ)", Modifier.weight(1f)) {
                                inputText = "puhua"
                                onTranslate("puhua", null, TranslateDirection.FI_TO_VI)
                            }
                        }
                    }
                }

                is AiUiState.Loading -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            tonalElevation = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    strokeWidth = 2.5.dp
                                )
                                Spacer(modifier = Modifier.width(14.dp))
                                Text("Đang tra nghĩa, biến cách, ví dụ và puhekieli...")
                            }
                        }
                    }
                }

                is AiUiState.Error -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = translationState.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }

                is AiUiState.Success -> {
                    val result = translationState.data
                    val finnishKey = result.finnishBaseForm.ifBlank {
                        if (result.sourceLanguage.equals("fi", ignoreCase = true)) result.extractedText else result.translation
                    }.trim().lowercase()
                    val alreadySaved = finnishKey.isNotEmpty() && finnishKey in savedFinnishSet

                    if (result.hasError && result.correctedInput.isNotBlank()) {
                        item {
                            CorrectionBannerCard(
                                correctedSentence = result.correctedInput,
                                reasonVi = result.errorReasonVi
                            )
                        }
                    }

                    item {
                        TranslationMainCard(
                            result = result,
                            alreadySaved = alreadySaved,
                            onSave = { onSaveResult(result) }
                        )
                    }

                    val forms = result.keyForms
                    if (forms != null && (result.singleWord || forms.toCompactSummary().isNotBlank())) {
                        item {
                            KeyFormsCard(forms = forms)
                        }
                    }

                    if (result.spokenForm.isNotBlank() || result.standardForm.isNotBlank()) {
                        item {
                            SpokenVsStandardCard(
                                standardForm = result.standardForm,
                                spokenForm = result.spokenForm,
                                noteVi = result.spokenNoteVi
                            )
                        }
                    }

                    if (result.examples.isNotEmpty()) {
                        item {
                            ExamplesCard(result)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickLookupChip(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    FilledTonalButton(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        modifier = modifier.height(48.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
private fun TranslationMainCard(
    result: TranslationResult,
    alreadySaved: Boolean,
    onSave: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("translate_result_card")
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    if (result.wordType.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = result.wordType,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Text(
                        text = result.translation,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    if (result.finnishBaseForm.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Perusmuoto: ${result.finnishBaseForm}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
                FilledTonalButton(
                    onClick = { if (!alreadySaved) onSave() },
                    enabled = !alreadySaved,
                    modifier = Modifier.testTag("translate_save_word_button")
                ) {
                    Icon(
                        imageVector = if (alreadySaved) Icons.Filled.Check else Icons.Filled.BookmarkAdd,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (alreadySaved) "Đã lưu" else "Lưu từ")
                }
            }

            if (result.extractedText.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Gốc: ${result.extractedText}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f)
                )
            }

            if (result.certaintyNoteVi.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.75f)
                ) {
                    Text(
                        text = "Lưu ý: ${result.certaintyNoteVi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun KeyFormsCard(forms: WordKeyForms) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("translate_key_forms_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            val heading = when (forms.category.lowercase()) {
                "noun" -> "Các dạng biến cách chính (Danh từ)"
                "verb" -> "Các dạng chia chính (Động từ)"
                else -> "Các dạng quan trọng"
            }
            Text(
                text = heading,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(10.dp))

            when (forms.category.lowercase()) {
                "noun" -> {
                    val items = listOf(
                        "Nominatiivi (Chủ cách)" to forms.nominative,
                        "Genetiivi (Sở hữu cách)" to forms.genitive,
                        "Partitiivi (Bộ phận cách)" to forms.partitive,
                        "Illatiivi (Vào trong)" to forms.illative,
                        "Monikon partitiivi (Partitive số nhiều)" to forms.partitivePlural
                    )
                    items.forEachIndexed { i, (label, value) ->
                        FormKeyValueRow(label, value.ifBlank { "Chưa chắc" })
                        if (i < items.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            )
                        }
                    }
                }

                "verb" -> {
                    val items = listOf(
                        "Minä hiện tại (Preesens)" to forms.minaPresent,
                        "Minä quá khứ (Imperfekti)" to forms.minaPast,
                        "Quá khứ phân từ (NUT-partisiippi)" to forms.pastParticiple
                    )
                    items.forEachIndexed { i, (label, value) ->
                        FormKeyValueRow(label, value.ifBlank { "Chưa chắc" })
                        if (i < items.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            )
                        }
                    }
                }

                else -> {
                    Text(
                        text = forms.otherNotes.ifBlank { "Không có biến cách đặc biệt." },
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            if (forms.category.lowercase() != "other" && forms.otherNotes.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Ghi chú: ${forms.otherNotes}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun FormKeyValueRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun SpokenVsStandardCard(
    standardForm: String,
    spokenForm: String,
    noteVi: String
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("translate_puhekieli_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.RecordVoiceOver,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Văn nói (Puhekieli) vs Văn viết (Kirjakieli)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "KIRJAKIELI (CHUẨN)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = standardForm.ifBlank { "Chưa chắc" },
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "PUHEKIELI (VĂN NÓI)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = spokenForm.ifBlank { "Chưa chắc" },
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
            if (noteVi.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = noteVi,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }
    }
}

@Composable
private fun ExamplesCard(result: TranslationResult) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("translate_examples_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Ví dụ thực tế",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(10.dp))
            result.examples.forEachIndexed { idx, ex ->
                Text(
                    text = "${idx + 1}. ${ex.finnish}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = ex.vietnamese,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (idx < result.examples.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 10.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                }
            }
        }
    }
}
