package vn.example.adapter.banky

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import vn.example.adapter.core.TopupRequest
import java.io.IOException
import java.time.Duration

/** Gọi API trừ tiền của ngân hàng Y. Ngân hàng Y tự chống trùng theo request_id trong 24 giờ. */
class BankYClient(private val cfg: BankYConfig) {
    private val http = OkHttpClient.Builder()
        .callTimeout(Duration.ofSeconds(cfg.timeoutSeconds))
        .build()

    fun debit(req: TopupRequest): String {
        val json = """{"merchant_id":"${cfg.merchantId}","request_id":"${req.requestId}","account":"${req.bankAccount}","amount":${req.amount}}"""
        val call = Request.Builder()
            .url("${cfg.baseUrl}/v2/debit")
            .post(json.toRequestBody("application/json".toMediaType()))
            .build()
        http.newCall(call).execute().use { res ->
            if (!res.isSuccessful) throw IOException("ngân hàng Y trả ${res.code}")
            return res.header("X-Bank-Ref") ?: req.requestId
        }
    }
}


// == ghi chú thay đổi ==
// - Log request_id khi gọi ngân hàng Y
// - Log request_id khi gọi ngân hàng Y
// - Sửa typo thông báo lỗi nạp tiền
// - Đọc cấu hình ngân hàng Y một lần lúc khởi động
// - Thêm metric thời gian phản hồi ngân hàng Y
// - Chuẩn hoá mã lỗi từ ngân hàng Y
// - Đọc cấu hình ngân hàng Y một lần lúc khởi động
// - Log request_id khi gọi ngân hàng Y
// - Thêm metric thời gian phản hồi ngân hàng Y
