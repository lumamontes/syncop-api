package com.syncop_api.demo.dto.transaction

import com.syncop_api.demo.entity.TransactionType
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class TransactionResponseDTO(
    val id: Long,
    val userId: Long,
    val accountId: Long,
    val categoryId: Long?,
    val transactionType: TransactionType,
    val amount: BigDecimal,
    val currencyCode: String,
    val transactionDate: LocalDate,
    val postingDate: LocalDate?,
    val description: String?,
    val merchantName: String?,
    val referenceNumber: String?,
    val statusId: Int,
    val isRecurring: Boolean,
    val parentTransactionId: Long?,
    val transferAccountId: Long?,
    val location: String?,
    val notes: String?,
    val tags: List<String>?,
    val attachments: List<String>?,
    val isDeleted: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

