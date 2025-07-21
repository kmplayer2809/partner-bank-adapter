package vn.example.adapter.core

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

/**
 * Gọi ewallet-ledger-service để ghi có vào ví sau khi ngân hàng xác nhận.
 * Idempotency-Key giữ nguyên qua mọi lần retry; sổ cái chỉ chống trùng trong cửa sổ của nó.
 */
class LedgerClient(private val baseUrl: String, private val http: OkHttpClient = OkHttpClient()) {
    fun credit(walletId: String, amount: Long, idempotencyKey: String) {
        val body = """{"wallet_id":"$walletId","amount":$amount}""".toRequestBody(JSON)
        val req = Request.Builder()
            .url("$baseUrl/v1/entries")
            .header("Idempotency-Key", idempotencyKey)
            .post(body)
            .build()
        http.newCall(req).execute().use { res ->
            if (!res.isSuccessful) throw IOException("sổ cái trả ${res.code}")
        }
    }

    private companion object {
        val JSON = "application/json".toMediaType()
    }
}


// == ghi chú thay đổi ==
// - Thêm log số lần thử của RetryPolicy
// - Thêm log số lần thử của RetryPolicy
// - Đổi tên biến cho dễ đọc
// - Đổi tên biến cho dễ đọc
// - Thêm log số lần thử của RetryPolicy
// - Thêm log số lần thử của RetryPolicy
