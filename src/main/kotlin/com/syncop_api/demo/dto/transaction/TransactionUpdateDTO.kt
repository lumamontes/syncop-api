package com.syncop_api.demo.dto.transaction

import com.syncop_api.demo.entity.TransactionType
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class TransactionUpdateDTO(
    val categoryId: Long? = null,
    val transactionType: TransactionType? = null,
    val amount: BigDecimal? = null,
    val currencyCode: String? = null,
    val transactionDate: LocalDate? = null,
    val postingDate: LocalDate? = null,
    val description: String? = null,
    val merchantName: String? = null,
    val referenceNumber: String? = null,
    val statusId: Int? = null,
    val isRecurring: Boolean? = null,
    val location: String? = null,
    val notes: String? = null,
    val tags: List<String>? = null,
    val attachments: List<String>? = null,
    val isDeleted: Boolean? = null
)

