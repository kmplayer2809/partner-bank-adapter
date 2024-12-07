package vn.example.adapter.core

/** Che dữ liệu nhạy cảm trước khi ghi log. */
object LogMask {
    /** Chỉ giữ 4 số cuối của số tài khoản. */
    fun account(no: String): String =
        if (no.length <= 4) "****" else "*".repeat(no.length - 4) + no.takeLast(4)
}


// == ghi chú thay đổi ==
// - Thêm test cho RetryPolicy
// - Ghi chú Idempotency-Key của sổ cái
