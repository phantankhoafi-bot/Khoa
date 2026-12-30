package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.VocabImportParser
import com.example.data.VocabImportUiState
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi

@Composable
fun VocabQuickImportDialog(
    rawInput: String,
    pickedFileName: String?,
    importState: VocabImportUiState,
    onInputChange: (String) -> Unit,
    onPickTxtFile: () -> Unit,
    onSubmitImport: () -> Unit,
    onCancelImport: () -> Unit,
    onDismiss: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val parsedPreview = remember(rawInput) { VocabImportParser.parse(rawInput) }

    AlertDialog(
        onDismissRequest = { if (!importState.isImporting) onDismiss() },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = SuomiCyanPrimary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Nhập từ & File .txt (AI tự dịch)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Chỉ cần gõ/dán từ tiếng Phần Lan (mỗi dòng 1 từ hoặc cách nhau bởi dấu phẩy) hoặc chọn file .txt. AI sẽ tự dịch nghĩa, chia biến cách, tạo ví dụ và lưu vào Rương từ + Flashcard.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                OutlinedButton(
                    onClick = onPickTxtFile,
                    enabled = !importState.isImporting,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SuomiCyanPrimary),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("vocab_import_pick_txt_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.UploadFile,
                        contentDescription = null,
                        tint = SuomiCyanPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (!pickedFileName.isNullOrBlank()) {
                            "Đã nạp: $pickedFileName (chọn file khác)"
                        } else {
                            "Chọn file .txt từ máy (hỗ trợ cả file Anki)"
                        },
                        color = SuomiCyanPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                OutlinedTextField(
                    value = rawInput,
                    onValueChange = onInputChange,
                    enabled = !importState.isImporting,
                    placeholder = {
                        Text(
                            "Ví dụ:\nrevontuli\nystävä\npuhua\nkauppa - cửa hàng"
                        )
                    },
                    minLines = 5,
                    maxLines = 9,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SuomiCyanPrimary,
                        unfocusedBorderColor = SuomiBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("vocab_import_text_input")
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuomiSurfaceElevated,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (parsedPreview.isEmpty()) {
                                "Chưa có từ nào"
                            } else {
                                "✅ Đã nhận diện ${parsedPreview.size} từ hợp lệ (tối đa ${VocabImportParser.MAX_IMPORT_WORDS} từ/lượt)"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = if (parsedPreview.isEmpty()) MaterialTheme.colorScheme.onSurfaceVariant else SuomiTealBright,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                if (importState.isImporting) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SuomiVioletAi.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, SuomiVioletAi),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = SuomiCyanPrimary
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = importState.progressText.ifBlank { "✨ AI đang dịch & tạo ví dụ..." },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White
                            )
                        }
                    }
                }

                if (!importState.errorMessage.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = importState.errorMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    focusManager.clearFocus()
                    keyboardController?.hide()
                    onSubmitImport()
                },
                enabled = !importState.isImporting && parsedPreview.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("vocab_import_submit_button")
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (parsedPreview.isEmpty()) {
                        "AI dịch & Lưu"
                    } else {
                        "AI dịch & Lưu (${parsedPreview.size} từ)"
                    },
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            if (importState.isImporting) {
                TextButton(
                    onClick = onCancelImport,
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Dừng")
                }
            } else {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Đóng")
                }
            }
        }
    )
}
