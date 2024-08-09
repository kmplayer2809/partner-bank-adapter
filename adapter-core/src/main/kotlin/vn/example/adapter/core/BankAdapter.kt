package vn.example.adapter.core

data class TopupRequest(val requestId: String, val walletId: String, val bankAccount: String, val amount: Long)

data class TopupResult(val requestId: String, val bankRef: String, val status: String)

/** Mỗi ngân hàng đối tác cài một adapter. */
interface BankAdapter {
    val bankCode: String
    fun topup(req: TopupRequest): TopupResult
}


// == ghi chú thay đổi ==
// - Ghi chú Idempotency-Key của sổ cái
// - Đổi tên biến cho dễ đọc
