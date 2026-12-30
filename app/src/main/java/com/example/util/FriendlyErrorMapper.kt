package com.example.util

import com.example.data.OpenRouterApiException
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ResponseStoppedException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.TimeoutCancellationException
import org.json.JSONException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

/**
 * Converts any raw Firebase / network / JSON / API exception into a short,
 * clear Vietnamese message suitable for end users (never leaking raw English SDK errors).
 */
object FriendlyErrorMapper {

    fun toVietnameseMessage(
        error: Throwable?,
        fallback: String = "Kết nối AI tạm gặp trục trặc. Hãy bấm Thử lại."
    ): String {
        if (error == null) return fallback
        if (error is OpenRouterApiException && error.message.isNotBlank()) {
            return error.message
        }
        val msg = generateSequence(error) { it.cause }
            .mapNotNull { it.message }
            .joinToString(" ")
            .lowercase()

        return when {
            "app check" in msg || "attestation" in msg || "play integrity" in msg ->
                "Không xác thực được thiết bị (App Check / Play Integrity). Kiểm tra mạng và Google Play Services rồi bấm Thử lại."

            error is TimeoutCancellationException ||
                error is RequestTimeoutException ||
                error is SocketTimeoutException ||
                "timeout" in msg || "timed out" in msg ->
                "Phản hồi quá lâu. Vui lòng bấm Thử lại."

            error is UnknownHostException ||
                error is IOException ||
                "unable to resolve host" in msg ||
                "network" in msg ||
                "failed to connect" in msg ->
                "Mạng không ổn định. Kiểm tra kết nối rồi bấm Thử lại."

            error is QuotaExceededException ||
                "quota" in msg ||
                "resource_exhausted" in msg ||
                "429" in msg ->
                "AI đang quá tải tạm thời. Chờ vài giây rồi bấm Thử lại."

            "401" in msg || "403" in msg || "permission_denied" in msg || "unauthenticated" in msg ->
                "Chưa có quyền truy cập dịch vụ. Hãy đăng nhập lại hoặc kiểm tra Cài đặt."

            error is ResponseStoppedException || error is JSONException ->
                "AI trả lời chưa trọn vẹn. Bấm Thử lại để tạo lại ngay."

            error is ServerException || "500" in msg || "503" in msg || "unavailable" in msg ->
                "Máy chủ AI tạm bận. Hãy bấm Thử lại sau giây lát."

            error is FirebaseFirestoreException ->
                "Không đồng bộ được dữ liệu đám mây. Kiểm tra mạng rồi thử lại."

            else -> fallback
        }
    }
}
