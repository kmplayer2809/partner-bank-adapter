package vn.example.adapter.bankz

import java.time.Instant
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

/** Ký request gửi ngân hàng Z: HMAC-SHA256 trên "timestamp.body". */
class BankZSigner(private val secret: ByteArray, private val clock: () -> Instant = Instant::now) {
    /** Giờ ngân hàng Z trừ giờ pod (giây), cập nhật mỗi clock_sync_interval_minutes. */
    @Volatile
    var offsetSeconds: Long = 0

    fun sign(body: String): Pair<String, String> {
        val ts = (clock().epochSecond + offsetSeconds).toString()
        val mac = Mac.getInstance("HmacSHA256").apply { init(SecretKeySpec(secret, "HmacSHA256")) }
        val sig = mac.doFinal("$ts.$body".toByteArray()).joinToString("") { "%02x".format(it) }
        return ts to sig
    }
}


// == ghi chú thay đổi ==
// - Chuẩn hoá header gửi ngân hàng Z
// - Sửa typo thông báo lỗi ngân hàng Z
// - Thêm test ký HMAC
// - Log mã lỗi chữ ký của ngân hàng Z
// - Thêm metric request bị ngân hàng Z từ chối
