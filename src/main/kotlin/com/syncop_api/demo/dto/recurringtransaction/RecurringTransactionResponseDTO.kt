package com.syncop_api.demo.dto.recurringtransaction

import com.syncop_api.demo.entity.RecurringFrequency
import com.syncop_api.demo.entity.RecurringTransactionType
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class RecurringTransactionResponseDTO(
    val id: Long,
    val userId: Long,
    val accountId: Long,
    val categoryId: Long?,
    val transactionType: RecurringTransactionType,
    val amount: BigDecimal,
    val currencyCode: String,
    val description: String?,
    val merchantName: String?,
    val frequency: RecurringFrequency,
    val frequencyInterval: Int,
    val dayOfMonth: Int?,
    val dayOfWeek: Int?,
    val startDate: LocalDate,
    val endDate: LocalDate?,
    val nextDueDate: LocalDate,
    val lastProcessedDate: LocalDate?,
    val isActive: Boolean,
    val autoPost: Boolean,
    val reminderDays: Int,
    val notes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

