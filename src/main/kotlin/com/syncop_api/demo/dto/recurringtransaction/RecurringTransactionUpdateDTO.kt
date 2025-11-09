package com.syncop_api.demo.dto.recurringtransaction

import com.syncop_api.demo.entity.RecurringFrequency
import com.syncop_api.demo.entity.RecurringTransactionType
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class RecurringTransactionUpdateDTO(
    val categoryId: Long? = null,
    val transactionType: RecurringTransactionType? = null,
    val amount: BigDecimal? = null,
    val currencyCode: String? = null,
    val description: String? = null,
    val merchantName: String? = null,
    val frequency: RecurringFrequency? = null,
    val frequencyInterval: Int? = null,
    val dayOfMonth: Int? = null,
    val dayOfWeek: Int? = null,
    val startDate: LocalDate? = null,
    val endDate: LocalDate? = null,
    val nextDueDate: LocalDate? = null,
    val isActive: Boolean? = null,
    val autoPost: Boolean? = null,
    val reminderDays: Int? = null,
    val notes: String? = null
)

