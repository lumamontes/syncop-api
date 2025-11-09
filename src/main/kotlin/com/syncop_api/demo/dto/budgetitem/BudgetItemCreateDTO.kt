package com.syncop_api.demo.dto.budgetitem

import java.math.BigDecimal

data class BudgetItemCreateDTO(
    val budgetId: Long,
    val categoryId: Long,
    val plannedAmount: BigDecimal,
    val actualAmount: BigDecimal = BigDecimal.ZERO,
    val alertPercentage: BigDecimal = BigDecimal("80.00"),
    val notes: String? = null
)