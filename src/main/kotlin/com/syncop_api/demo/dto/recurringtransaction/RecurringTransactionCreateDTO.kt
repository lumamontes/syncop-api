package com.syncop_api.demo.dto.recurringtransaction

import com.syncop_api.demo.entity.RecurringFrequency
import com.syncop_api.demo.entity.RecurringTransactionType
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class RecurringTransactionCreateDTO(
    @field:NotNull(message = "Account ID is required")
    val accountId: Long,

    val categoryId: Long? = null,

    @field:NotNull(message = "Transaction type is required")
    val transactionType: RecurringTransactionType,

    @field:NotNull(message = "Amount is required")
    @field:Positive(message = "Amount must be positive")
    val amount: BigDecimal,

    val currencyCode: String = "USD",
    val description: String? = null,
    val merchantName: String? = null,

    @field:NotNull(message = "Frequency is required")
    val frequency: RecurringFrequency,

    val frequencyInterval: Int = 1,
    val dayOfMonth: Int? = null,
    val dayOfWeek: Int? = null,

    @field:NotNull(message = "Start date is required")
    val startDate: LocalDate,

    val endDate: LocalDate? = null,

    @field:NotNull(message = "Next due date is required")
    val nextDueDate: LocalDate,

    val autoPost: Boolean = true,
    val reminderDays: Int = 3,
    val notes: String? = null
)

