package vn.example.adapter.banky

import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory
import com.fasterxml.jackson.module.kotlin.readValue
import com.fasterxml.jackson.module.kotlin.registerKotlinModule

data class RetryConfig(
    @JsonProperty("max_attempts") val maxAttempts: Int,
    @JsonProperty("backoff_ms") val backoffMs: Long,
)

data class BankYConfig(
    @JsonProperty("base-url") val baseUrl: String,
    @JsonProperty("merchant-id") val merchantId: String,
    @JsonProperty("timeout_seconds") val timeoutSeconds: Long,
    val retry: RetryConfig,
)

data class LedgerConfig(@JsonProperty("base-url") val baseUrl: String)

data class BankYFile(@JsonProperty("bank-y") val bankY: BankYConfig, val ledger: LedgerConfig)

/** Đọc bank-y.yaml trong resources. */
fun loadBankYConfig(): BankYFile {
    val mapper = ObjectMapper(YAMLFactory()).registerKotlinModule()
    val stream = requireNotNull(BankYFile::class.java.getResourceAsStream("/bank-y.yaml")) { "thiếu bank-y.yaml" }
    return stream.use { mapper.readValue(it) }
}


// == ghi chú thay đổi ==
// - Tách lỗi 4xx khỏi lỗi 5xx của ngân hàng Y
// - Chuẩn hoá mã lỗi từ ngân hàng Y
