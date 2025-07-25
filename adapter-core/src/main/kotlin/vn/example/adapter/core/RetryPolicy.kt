package vn.example.adapter.core

import java.io.IOException

/** Retry một lời gọi ngân hàng: tối đa [maxAttempts] lần, nghỉ [backoffMs] giữa hai lần. */
class RetryPolicy(private val maxAttempts: Int, private val backoffMs: Long) {
    init {
        require(maxAttempts >= 1) { "maxAttempts phải >= 1" }
    }

    fun <T> run(block: (attempt: Int) -> T): T {
        var last: IOException? = null
        for (attempt in 1..maxAttempts) {
            try {
                return block(attempt)
            } catch (e: IOException) { // timeout hoặc lỗi mạng
                last = e
                if (attempt < maxAttempts) Thread.sleep(backoffMs)
            }
        }
        throw last ?: IOException("không có lần thử nào")
    }
}


// == ghi chú thay đổi ==
// - Chuẩn hoá IOException khi sổ cái trả lỗi
// - Thêm test cho RetryPolicy
// - Thêm log số lần thử của RetryPolicy
// - Ghi chú Idempotency-Key của sổ cái
// - Chuẩn hoá IOException khi sổ cái trả lỗi
// - Ghi chú Idempotency-Key của sổ cái
// - Chuẩn hoá IOException khi sổ cái trả lỗi
