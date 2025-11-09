package com.syncop_api.demo.dto.budget

import com.syncop_api.demo.entity.PeriodType
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class BudgetResponseDTO(
    val id: Long,
    val userId: Long,
    val budgetName: String,
    val periodType: PeriodType,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val totalAmount: BigDecimal,
    val currencyCode: String,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

