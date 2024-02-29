package vn.example.adapter.core

/** Che dữ liệu nhạy cảm trước khi ghi log. */
object LogMask {
    fun account(no: String): String = no // TODO: che trước khi lên production
}
