package vn.example.adapter.bankz

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import vn.example.adapter.core.BankAdapter
import vn.example.adapter.core.TopupRequest
import vn.example.adapter.core.TopupResult
import java.io.IOException

class BankZClient(private val baseUrl: String, private val signer: BankZSigner) : BankAdapter {
    override val bankCode = "BANK_Z"
    private val http = OkHttpClient()

    override fun topup(req: TopupRequest): TopupResult {
        val body = """{"ref":"${req.requestId}","account":"${req.bankAccount}","amount":${req.amount}}"""
        val (ts, sig) = signer.sign(body)
        val call = Request.Builder()
            .url("$baseUrl/topup")
            .header("X-Timestamp", ts)
            .header("X-Signature", sig)
            .post(body.toRequestBody("application/json".toMediaType()))
            .build()
        http.newCall(call).execute().use { res ->
            if (!res.isSuccessful) throw IOException("ngân hàng Z trả ${res.code}")
            return TopupResult(req.requestId, res.header("X-Ref") ?: "", "SUCCESS")
        }
    }
}


// == ghi chú thay đổi ==
// - Log mã lỗi chữ ký của ngân hàng Z
// - Log mã lỗi chữ ký của ngân hàng Z
// - Thêm metric request bị ngân hàng Z từ chối
// - Sửa typo thông báo lỗi ngân hàng Z
// - Chuẩn hoá header gửi ngân hàng Z
// - Chuẩn hoá header gửi ngân hàng Z
