package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.OPENROUTER_MODEL_PRESETS
import com.example.data.OpenRouterClient
import com.example.data.OpenRouterConfig
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiAmberContainer
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FriendlyErrorMapper
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpenRouterSettingsSheet(
    currentConfig: OpenRouterConfig,
    openRouterClient: OpenRouterClient,
    onSave: (apiKey: String, modelId: String, useForArticle: Boolean, useForOthers: Boolean) -> Unit,
    onClear: () -> Unit,
    onDismiss: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var apiKeyDraft by remember(currentConfig) { mutableStateOf(currentConfig.apiKey) }
    var modelIdDraft by remember(currentConfig) { mutableStateOf(currentConfig.effectiveModelId) }
    var useForArticle by remember(currentConfig) { mutableStateOf(currentConfig.enabledForArticleAnalysis) }
    var useForOthers by remember(currentConfig) { mutableStateOf(currentConfig.enabledForOtherFeatures) }
    var showKeyPlain by remember { mutableStateOf(false) }

    var isTesting by remember { mutableStateOf(false) }
    var testSuccessMsg by remember { mutableStateOf<String?>(null) }
    var testErrorMsg by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = SuomiSurfaceCard
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Key,
                    contentDescription = null,
                    tint = SuomiTealBright,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "Cài đặt API OpenRouter (BYOK)",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiBgDeep,
                border = BorderStroke(1.dp, SuomiBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "• Phần Quét link bài báo, dịch video YouTube & chấm file ghi âm vẫn dùng Gemini qua Firebase.\n• Phần Mổ xẻ câu báo và các tính năng AI chữ khác sẽ chạy trực tiếp qua API key OpenRouter của bạn (vẫn giữ bộ nhớ đệm dùng chung).\n• Key chỉ lưu riêng trên máy bạn, không tải lên máy chủ.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp)
                )
            }

            OutlinedTextField(
                value = apiKeyDraft,
                onValueChange = {
                    apiKeyDraft = it
                    testSuccessMsg = null
                    testErrorMsg = null
                },
                label = { Text("OpenRouter API Key (sk-or-v1-...)") },
                placeholder = { Text("Dán key từ openrouter.ai/keys") },
                singleLine = true,
                visualTransformation = if (showKeyPlain) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(
                        onClick = { showKeyPlain = !showKeyPlain },
                        modifier = Modifier.testTag("openrouter_toggle_visibility")
                    ) {
                        Icon(
                            imageVector = if (showKeyPlain) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                            contentDescription = if (showKeyPlain) "Ẩn API key" else "Hiện API key",
                            tint = SuomiTealBright
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("openrouter_api_key_input")
            )

            OutlinedTextField(
                value = modelIdDraft,
                onValueChange = {
                    modelIdDraft = it
                    testSuccessMsg = null
                    testErrorMsg = null
                },
                label = { Text("OpenRouter Model ID") },
                placeholder = { Text("vd: google/gemini-2.5-flash-lite") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("openrouter_model_input")
            )

            Text(
                text = "Chọn nhanh model gợi ý:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OPENROUTER_MODEL_PRESETS.forEach { preset ->
                    val selected = modelIdDraft.trim().equals(preset.modelId, ignoreCase = true)
                    Surface(
                        onClick = {
                            modelIdDraft = preset.modelId
                            testSuccessMsg = null
                            testErrorMsg = null
                        },
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) SuomiVioletAi.copy(alpha = 0.25f) else SuomiSurfaceElevated,
                        border = BorderStroke(
                            if (selected) 1.5.dp else 1.dp,
                            if (selected) SuomiVioletAi else SuomiBorder
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = preset.labelVi,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) Color.White else SuomiTealBright,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = preset.noteVi,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = SuomiBorder)

            // Routing Toggle 1: Article Sentence Analysis
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiSurfaceElevated,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dùng OpenRouter để Mổ xẻ bài báo",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.White
                        )
                        Text(
                            text = "Phân tích từng câu & từng từ trong tab Đọc (quét link báo vẫn dùng Gemini).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(
                        checked = useForArticle,
                        onCheckedChange = { useForArticle = it },
                        modifier = Modifier.testTag("openrouter_switch_article")
                    )
                }
            }

            // Routing Toggle 2: All Other Text AI Features
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SuomiSurfaceElevated,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dùng OpenRouter cho các phần AI khác",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.White
                        )
                        Text(
                            text = "Luyện tập, Đọc hiểu, Viết/Dịch, Nghe hội thoại, AI Coach, Truyện tranh & Tra từ.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(
                        checked = useForOthers,
                        onCheckedChange = { useForOthers = it },
                        modifier = Modifier.testTag("openrouter_switch_others")
                    )
                }
            }

            if (testSuccessMsg != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiEmerald.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuomiEmerald)
                        Text(
                            text = testSuccessMsg.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White
                        )
                    }
                }
            }

            if (testErrorMsg != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiRose.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, SuomiRose.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Filled.ErrorOutline, contentDescription = null, tint = SuomiRose)
                        Text(
                            text = testErrorMsg.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFFE4E6)
                        )
                    }
                }
            }

            if (apiKeyDraft.trim().isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiAmberContainer,
                    border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Chưa nhập API key → App sẽ tự động dùng Gemini mặc định.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFDE68A),
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (!isTesting) {
                            isTesting = true
                            testSuccessMsg = null
                            testErrorMsg = null
                            scope.launch {
                                val res = openRouterClient.testConnection(apiKeyDraft, modelIdDraft)
                                isTesting = false
                                res.onSuccess { msg ->
                                    testSuccessMsg = msg
                                }.onFailure { err ->
                                    testErrorMsg = FriendlyErrorMapper.toVietnameseMessage(
                                        err,
                                        "Không kết nối được OpenRouter. Kiểm tra lại API key và tên model."
                                    )
                                }
                            }
                        }
                    },
                    enabled = !isTesting && apiKeyDraft.trim().isNotEmpty(),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("openrouter_test_button")
                ) {
                    if (isTesting) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = SuomiTealBright
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(if (isTesting) "Đang test..." else "Test kết nối", color = SuomiTealBright)
                }

                Button(
                    onClick = {
                        onSave(apiKeyDraft, modelIdDraft, useForArticle, useForOthers)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("openrouter_save_button")
                ) {
                    Text("Lưu cấu hình", color = SuomiBgDeep, fontWeight = FontWeight.Bold)
                }
            }

            if (currentConfig.hasKey) {
                OutlinedButton(
                    onClick = {
                        onClear()
                        onDismiss()
                    },
                    border = BorderStroke(1.dp, SuomiRose.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("openrouter_clear_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = null,
                        tint = SuomiRose,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Xóa API key (quay về dùng Gemini)", color = Color(0xFFFFE4E6))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
