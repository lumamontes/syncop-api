package com.syncop_api.demo.dto.budgetitem

import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal

data class BudgetItemUpdateDTO(
    val plannedAmount: BigDecimal? = null,
    val actualAmount: BigDecimal? = null,
    val alertPercentage: BigDecimal? = null,
    val notes: String? = null
)

