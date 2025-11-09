package com.syncop_api.demo.dto.budgetitem

import java.math.BigDecimal
import java.time.LocalDateTime

data class BudgetItemResponseDTO(
    val id: Long,
    val budgetId: Long,
    val categoryId: Long,
    val plannedAmount: BigDecimal,
    val actualAmount: BigDecimal,
    val alertPercentage: BigDecimal,
    val notes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

