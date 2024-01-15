# partner-bank-adapter

Kết nối ngân hàng đối tác cho ví điện tử (Kotlin, Gradle đa module): nạp tiền ví qua ngân hàng Y và ngân hàng Z, xong
thì gọi sổ cái ghi có.

Đây là một trong ba dịch vụ của cùng một đội ví (hư cấu):

| Repo | Vai trò |
| --- | --- |
| ewallet-ledger-service | sổ cái: ghi bút toán idempotent, chống trùng trong cửa sổ 60 giây |
| **partner-bank-adapter** (repo này) | gọi ngân hàng Y, ngân hàng Z; retry; ghi có vào sổ cái |
| cashback-promo-engine | cashback, voucher, ngân sách khuyến mãi |

> **MoMory · đa repo (2/3): sự cố ở repo khác cảnh báo PR ở repo này.** Lịch sử repo (commit, PR, issue) là hư cấu.
> Tháng 3/2025, tăng retry ngân hàng Y lên 4 lần × 20 giây làm khách được ghi có hai lần: các lần retry muộn rơi ra
> ngoài cửa sổ idempotency 60 giây của sổ cái. Sự cố **INC-2025-031 được ghi ở repo ewallet-ledger-service**, không ở
> đây; bài học của nó nêu đúng file của repo này (`retry.max_attempts: 2` trong
> `bank-y/src/main/resources/bank-y.yaml`).
>
> Nạp cả ba repo vào **một** workspace MoMory rồi mở PR từ nhánh `demo/retry-4` (`max_attempts` 2 → 4): MoMory
> comment sự cố INC-2025-031 của repo sổ cái, lý do đã xác minh, và người nên hỏi ở cả đội adapter lẫn đội sổ cái.
> Chỉ nạp repo này thì MoMory vẫn nhắc PR hạ retry về 2 và thread TH-37. MoMory chỉ cảnh báo, không duyệt hay chặn PR.

| Module | Nội dung |
| --- | --- |
| `adapter-core` | retry, client gọi sổ cái, che log |
| `bank-y` | nạp tiền qua ngân hàng Y (`bank-y/src/main/resources/bank-y.yaml`) |
| `bank-z` | nạp tiền qua ngân hàng Z, ký request |
