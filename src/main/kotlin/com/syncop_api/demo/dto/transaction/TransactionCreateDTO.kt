package com.syncop_api.demo.dto.transaction

import com.syncop_api.demo.entity.TransactionType
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class TransactionCreateDTO(
    @field:NotNull(message = "User ID is required")
    val userId: Long,

    @field:NotNull(message = "Account ID is required")
    val accountId: Long,

    val categoryId: Long? = null,

    @field:NotNull(message = "Transaction type is required")
    val transactionType: TransactionType,

    @field:NotNull(message = "Amount is required")
    @field:Positive(message = "Amount must be positive")
    val amount: BigDecimal,

    val currencyCode: String = "USD",

    @field:NotNull(message = "Transaction date is required")
    val transactionDate: LocalDate,

    val postingDate: LocalDate? = null,
    val description: String? = null,
    val merchantName: String? = null,
    val referenceNumber: String? = null,
    val statusId: Int = 1,
    val isRecurring: Boolean = false,
    val parentTransactionId: Long? = null,
    val transferAccountId: Long? = null,
    val location: String? = null,
    val notes: String? = null,
    val tags: List<String>? = null,
    val attachments: List<String>? = null
)

