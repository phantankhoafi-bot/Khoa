package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.ComicChapter
import com.example.model.ComicStyle
import com.example.model.SavedWord
import com.example.ui.components.VoxelAmethyst
import com.example.ui.components.VoxelBlockCard
import com.example.ui.components.VoxelComicStudioBanner
import com.example.ui.components.VoxelDiamond
import com.example.ui.components.VoxelGold
import com.example.ui.components.VoxelGrassDark
import com.example.ui.components.VoxelGrassGreen
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiSurfaceInput
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import java.io.File

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ComicStudioSection(
    savedWords: List<SavedWord>,
    selectedStyle: ComicStyle,
    chapters: List<ComicChapter>,
    isGeneratingScript: Boolean,
    comicError: String?,
    onSelectStyle: (ComicStyle) -> Unit,
    onGenerateNextChapter: (Set<String>, String) -> Unit,
    onAttachImageToChapter: (String, Uri) -> Unit,
    onSpeakFinnish: (String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val newestWords = remember(savedWords) {
        savedWords.sortedByDescending { it.createdAt?.toDate()?.time ?: 0L }.take(15)
    }
    var selectedIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var customWordsInput by remember { mutableStateOf("") }
    var pendingUploadChapterId by remember { mutableStateOf<String?>(null) }

    // Zero-permission Android Photo Picker for attaching user-generated comic page images
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        val chapterId = pendingUploadChapterId
        pendingUploadChapterId = null
        if (uri != null && chapterId != null) {
            onAttachImageToChapter(chapterId, uri)
        }
    }

    LaunchedEffect(newestWords) {
        if (selectedIds.isEmpty() && newestWords.isNotEmpty()) {
            selectedIds = newestWords.take(10).map { it.id }.toSet()
        }
    }

    val latestEpisodeNumber = chapters.maxOfOrNull { it.episodeNumber } ?: 0

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 6.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // --- Hero Voxel Comic Studio Banner ---
        item {
            VoxelComicStudioBanner(
                chaptersCount = chapters.size,
                wordsAvailable = savedWords.size
            )
        }

        // --- Comic Generator Control Block ---
        item {
            VoxelBlockCard(accentColor = VoxelAmethyst) {
                Text(
                    text = "1. CHỌN PHONG CÁCH MÈO LUMI (NHÂN VẬT GỐC ĐỒNG NHẤT)",
                    style = MaterialTheme.typography.labelLarge,
                    color = VoxelAmethyst,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ComicStyle.entries.forEach { style ->
                        val active = style == selectedStyle
                        Surface(
                            onClick = { onSelectStyle(style) },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) SuomiVioletAi else SuomiSurfaceInput,
                            border = BorderStroke(
                                if (active) 2.dp else 1.dp,
                                if (active) VoxelGold else SuomiBorder
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("comic_style_${style.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(text = style.emoji, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = style.labelVi.removePrefix("Mèo Lumi "),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "💎 2. TỪ ĐANG HỌC CHO TRANG ${chapters.size + 1} (tối đa 10 từ)",
                    style = MaterialTheme.typography.labelLarge,
                    color = VoxelDiamond,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(6.dp))

                if (newestWords.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        newestWords.forEach { word ->
                            val picked = word.id in selectedIds
                            Surface(
                                onClick = {
                                    selectedIds = if (picked) {
                                        selectedIds - word.id
                                    } else if (selectedIds.size < 10) {
                                        selectedIds + word.id
                                    } else {
                                        selectedIds
                                    }
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = if (picked) VoxelGrassDark.copy(alpha = 0.85f) else SuomiSurfaceInput,
                                border = BorderStroke(
                                    1.dp,
                                    if (picked) VoxelGrassGreen else SuomiBorder
                                ),
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (picked) {
                                        Icon(
                                            imageVector = Icons.Filled.Check,
                                            contentDescription = null,
                                            tint = VoxelGrassGreen,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(
                                        text = word.finnish,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (picked) FontWeight.Bold else FontWeight.Normal,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                OutlinedTextField(
                    value = customWordsInput,
                    onValueChange = { customWordsInput = it },
                    placeholder = {
                        Text(
                            if (newestWords.isEmpty()) "Nhập từ mới (vd: kahvi, lumi, sauna, ystävä, matkustaa...)"
                            else "Hoặc nhập thêm từ mới cách nhau dấu phẩy..."
                        )
                    },
                    singleLine = false,
                    maxLines = 2,
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VoxelAmethyst,
                        unfocusedBorderColor = SuomiBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("comic_custom_words_input")
                )

                if (comicError != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = comicError,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = { onGenerateNextChapter(selectedIds, customWordsInput) },
                                colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.testTag("comic_error_retry_button")
                            ) {
                                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Thử lại", style = MaterialTheme.typography.labelSmall, color = Color.White)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { onGenerateNextChapter(selectedIds, customWordsInput) },
                    enabled = !isGeneratingScript,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("generate_comic_page_button")
                ) {
                    if (isGeneratingScript) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.5.dp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "AI đang viết Trang ${chapters.size + 1} + Prompt 2×2...",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    } else {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = VoxelGold, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (chapters.isEmpty()) {
                                "✨ Tạo Trang 1 + Prompt vẽ ảnh 2×2"
                            } else {
                                "✨ Tạo Trang tiếp (Trang ${chapters.size + 1})"
                            },
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }

        // --- Serialized Comic Chapters (Newest first so freshly created page is immediately visible) ---
        items(chapters.reversed(), key = { it.id }) { chapter ->
            ComicChapterCard(
                chapter = chapter,
                isLatestPage = chapter.episodeNumber == latestEpisodeNumber,
                isGeneratingNext = isGeneratingScript,
                onCopyPrompt = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(
                        ClipData.newPlainText("SUOMI PRO Comic Prompt Page ${chapter.episodeNumber}", chapter.englishImagePrompt)
                    )
                    onShowMessage("📋 Đã chép Prompt tiếng Anh Trang ${chapter.episodeNumber}! Dán sang AI vẽ ảnh rồi tải ảnh lên đây.")
                },
                onUploadImageClick = {
                    pendingUploadChapterId = chapter.id
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                onGenerateNextPage = { onGenerateNextChapter(selectedIds, customWordsInput) },
                onSpeakFinnish = onSpeakFinnish
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ComicChapterCard(
    chapter: ComicChapter,
    isLatestPage: Boolean,
    isGeneratingNext: Boolean,
    onCopyPrompt: () -> Unit,
    onUploadImageClick: () -> Unit,
    onGenerateNextPage: () -> Unit,
    onSpeakFinnish: (String) -> Unit
) {
    var showFullPrompt by remember(chapter.id) { mutableStateOf(false) }

    val loadedBitmap: Bitmap? = remember(chapter.attachedImagePath) {
        decodeSampledBitmap(chapter.attachedImagePath, maxDimension = 1440)
    }

    VoxelBlockCard(accentColor = VoxelGold) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = VoxelGold.copy(alpha = 0.2f),
                border = BorderStroke(1.dp, VoxelGold)
            ) {
                Text(
                    text = "${chapter.style.emoji} TRANG ${chapter.episodeNumber}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = VoxelGold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Text(
                text = chapter.style.labelVi,
                style = MaterialTheme.typography.labelSmall,
                color = SuomiTealBright
            )
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = chapter.titleVi,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
        if (chapter.titleFi.isNotBlank()) {
            Text(
                text = chapter.titleFi,
                style = MaterialTheme.typography.bodySmall,
                color = VoxelDiamond
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Uploaded Comic Image Slot (User uploads image created in external AI) ---
        if (loadedBitmap != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SuomiSurfaceInput),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    bitmap = loadedBitmap.asImageBitmap(),
                    contentDescription = "Ảnh trang truyện ${chapter.episodeNumber}: ${chapter.titleVi}",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }
        } else {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiSurfaceInput,
                border = BorderStroke(1.5.dp, SuomiBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🖼️ Khung ảnh 2×2 Trang ${chapter.episodeNumber} (chưa gắn ảnh)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = VoxelDiamond,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "1) Bấm Copy prompt tiếng Anh bên dưới → 2) Dán sang AI vẽ ảnh (bong bóng để trống, không chữ) → 3) Bấm Tải ảnh lên để gắn vào trang này.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFCBD5E1),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // --- Action Bar: Copy Prompt + Upload Image ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onCopyPrompt,
                colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("comic_copy_prompt_${chapter.episodeNumber}")
            ) {
                Icon(
                    imageVector = Icons.Filled.ContentCopy,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Copy prompt",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary,
                    maxLines = 1
                )
            }
            Button(
                onClick = onUploadImageClick,
                colors = ButtonDefaults.buttonColors(containerColor = VoxelGrassDark),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("comic_upload_image_${chapter.episodeNumber}")
            ) {
                Icon(
                    imageVector = Icons.Filled.AddPhotoAlternate,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(17.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (loadedBitmap == null) "Tải ảnh lên" else "Đổi ảnh",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1
                )
            }
        }

        // --- Expandable English 2x2 Image Prompt Box ---
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = SuomiSurfaceInput,
            border = BorderStroke(1.dp, VoxelDiamond.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📝 Prompt vẽ ảnh 2×2 (Tiếng Anh · Bong bóng trống)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = VoxelDiamond,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(
                        onClick = { showFullPrompt = !showFullPrompt },
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (showFullPrompt) "Thu gọn" else "Xem prompt",
                            style = MaterialTheme.typography.labelSmall,
                            color = VoxelGold
                        )
                        Icon(
                            imageVector = if (showFullPrompt) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = null,
                            tint = VoxelGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                if (showFullPrompt) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = chapter.englishImagePrompt,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE2E8F0)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- 4 Interactive Comic Dialogue Panels (Finnish + Vietnamese + Audio) ---
        Text(
            text = "💬 LỜI THOẠI 4 KHUNG TRANH (chạm loa để nghe):",
            style = MaterialTheme.typography.labelLarge,
            color = VoxelGrassGreen,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(6.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            chapter.panels.forEach { panel ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuomiSurfaceElevated,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Khung ${panel.panelNumber}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = VoxelGold
                            )
                            IconButton(
                                onClick = { onSpeakFinnish(panel.finnishDialogue) }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Nghe thoại khung ${panel.panelNumber}",
                                    tint = VoxelDiamond
                                )
                            }
                        }
                        Text(
                            text = panel.finnishDialogue,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "🇻🇳 ${panel.vietnameseTranslation}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                        if (panel.usedWords.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                panel.usedWords.forEach { w ->
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = VoxelGrassDark.copy(alpha = 0.7f),
                                        border = BorderStroke(1.dp, VoxelGrassGreen)
                                    ) {
                                        Text(
                                            text = "💎 $w",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (chapter.recapForNextEpisode.isNotBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SuomiVioletAi.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, VoxelAmethyst.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "➡️ Nối mạch sang Trang ${chapter.episodeNumber + 1}: ${chapter.recapForNextEpisode}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        if (isLatestPage) {
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = onGenerateNextPage,
                enabled = !isGeneratingNext,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, VoxelAmethyst),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("comic_next_page_button")
            ) {
                Text(
                    text = "Trang tiếp (Trang ${chapter.episodeNumber + 1} nối cốt truyện)",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = VoxelAmethyst,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

private fun decodeSampledBitmap(path: String?, maxDimension: Int): Bitmap? {
    if (path.isNullOrBlank()) return null
    val file = File(path)
    if (!file.exists()) return null
    return try {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(path, bounds)
        val width = bounds.outWidth
        val height = bounds.outHeight
        if (width <= 0 || height <= 0) return null
        var sampleSize = 1
        while (width / sampleSize > maxDimension || height / sampleSize > maxDimension) {
            sampleSize *= 2
        }
        BitmapFactory.decodeFile(
            path,
            BitmapFactory.Options().apply { inSampleSize = sampleSize }
        )
    } catch (_: Exception) {
        null
    }
}
