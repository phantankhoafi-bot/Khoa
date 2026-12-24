package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiTealBright

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyModalSheet(
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = SuomiSurfaceCard
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.PrivacyTip,
                contentDescription = null,
                tint = SuomiTealBright,
                modifier = Modifier.size(28.dp)
            )
            Text(
                text = "Chính sách quyền riêng tư & Điều khoản sử dụng",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "SUOMI PRO tôn trọng dữ liệu cá nhân và minh bạch về mọi quyền thiết bị mà ứng dụng sử dụng.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider(color = SuomiBorder)

            PolicySectionCard(
                title = "1. Dữ liệu tài khoản & đồng bộ",
                body = "Khi bạn đăng nhập bằng Google, SUOMI PRO chỉ lưu mã tài khoản, tên hiển thị, trình độ CEFR (A1–B2) và kho từ vựng bạn chủ động lưu trên Firebase Firestore để đồng bộ giữa các thiết bị. Lịch ôn SRS, truyện tranh, lịch sử bài tập, chuỗi ngày và XP được lưu cục bộ trên máy."
            )
            PolicySectionCard(
                title = "2. Xử lý AI an toàn (Firebase AI Logic)",
                body = "Các đoạn văn bản, bài viết, hoặc bản ghi âm luyện nói bạn gửi sẽ được chuyển trực tiếp qua Firebase AI Logic (có bảo vệ App Check và giới hạn lượt mỗi ngày) để chấm điểm và giải thích. Ứng dụng không nhúng API key riêng tư trong mã nguồn và không bán dữ liệu cho bên thứ ba."
            )
            PolicySectionCard(
                title = "3. Quyền Micro & Ảnh",
                body = "• Micro (RECORD_AUDIO): Chỉ xin quyền khi bạn bấm ghi âm trong mục Nghe/Nói. Ứng dụng không bao giờ ghi âm ngầm. File ghi âm tạm được lưu trong bộ nhớ đệm và có thể xóa bất cứ lúc nào.\n• Chọn ảnh: Dùng trình chọn ảnh chuẩn Android (Photo Picker), không yêu cầu quyền đọc toàn bộ thư viện ảnh của bạn."
            )
            PolicySectionCard(
                title = "4. Nội dung YouTube & báo chí bên ngoài",
                body = "Video YouTube được phát qua trình phát YouTube IFrame chính thức. Văn bản người dùng dán từ trang tin công khai chỉ dùng cho mục đích tự học ngôn ngữ cá nhân; ứng dụng không lưu trữ kho báo hay phân phối lại nội dung có bản quyền."
            )
            PolicySectionCard(
                title = "5. Quyền xóa toàn bộ dữ liệu",
                body = "Bạn có thể xóa vĩnh viễn toàn bộ kho từ vựng trên đám mây (Firestore), hồ sơ trình độ và toàn bộ dữ liệu lưu trên máy bất cứ lúc nào trong Cài đặt (⚙️) → \"Xóa toàn bộ dữ liệu của tôi\"."
            )

            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("close_privacy_sheet_button")
            ) {
                Text("Đã hiểu", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun PolicySectionCard(
    title: String,
    body: String
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SuomiSurfaceElevated,
        border = BorderStroke(1.dp, SuomiBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = SuomiTealBright
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun DeleteAllDataConfirmDialog(
    isDeleting: Boolean,
    onDismiss: () -> Unit,
    onConfirmDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = { if (!isDeleting) onDismiss() },
        icon = {
            Icon(
                imageVector = Icons.Filled.DeleteForever,
                contentDescription = null,
                tint = SuomiRose
            )
        },
        title = {
            Text(
                text = "Xóa toàn bộ dữ liệu của bạn?",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Text(
                text = "Hành động này không thể hoàn tác. Toàn bộ kho từ vựng trên đám mây, lịch ôn Flashcard, truyện tranh đã tạo, lịch sử Nghe/Nói/Viết, danh sách điểm yếu, XP và chuỗi ngày trên máy sẽ bị xóa sạch rồi đăng xuất."
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirmDelete,
                enabled = !isDeleting,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("confirm_delete_all_data_button")
            ) {
                if (isDeleting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                } else {
                    Text("Xóa vĩnh viễn", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                enabled = !isDeleting
            ) {
                Text("Hủy")
            }
        }
    )
}
