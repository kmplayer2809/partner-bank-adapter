package vn.example.adapter.banky

import vn.example.adapter.core.BankAdapter
import vn.example.adapter.core.LedgerClient
import vn.example.adapter.core.LogMask
import vn.example.adapter.core.RetryPolicy
import vn.example.adapter.core.TopupRequest
import vn.example.adapter.core.TopupResult
import java.util.logging.Logger

/**
 * Nạp tiền ví qua ngân hàng Y: trừ tiền tài khoản ngân hàng rồi ghi có vào sổ cái.
 * Hai bước nằm trong một lần thử; retry chạy lại cả hai với requestId làm Idempotency-Key của sổ cái.
 */
class BankYTopupFlow(cfg: BankYFile) : BankAdapter {
    override val bankCode = "BANK_Y"
    private val bank = BankYClient(cfg.bankY)
    private val ledger = LedgerClient(cfg.ledger.baseUrl)
    private val retry = RetryPolicy(cfg.bankY.retry.maxAttempts, cfg.bankY.retry.backoffMs)
    private val log = Logger.getLogger("bank-y")

    override fun topup(req: TopupRequest): TopupResult = retry.run { attempt ->
        log.info("nạp tiền ${req.requestId} lần $attempt, tài khoản ${LogMask.account(req.bankAccount)}")
        val bankRef = bank.debit(req)
        ledger.credit(req.walletId, req.amount, req.requestId)
        TopupResult(req.requestId, bankRef, "SUCCESS")
    }
}


// == ghi chú thay đổi ==
// - Tách lỗi 4xx khỏi lỗi 5xx của ngân hàng Y
// - Đọc cấu hình ngân hàng Y một lần lúc khởi động
// - Tách lỗi 4xx khỏi lỗi 5xx của ngân hàng Y
// - Đọc cấu hình ngân hàng Y một lần lúc khởi động
// - Tách lỗi 4xx khỏi lỗi 5xx của ngân hàng Y
// - Thêm metric thời gian phản hồi ngân hàng Y
// - Tách lỗi 4xx khỏi lỗi 5xx của ngân hàng Y
// - Thêm metric thời gian phản hồi ngân hàng Y
// - Tách lỗi 4xx khỏi lỗi 5xx của ngân hàng Y
