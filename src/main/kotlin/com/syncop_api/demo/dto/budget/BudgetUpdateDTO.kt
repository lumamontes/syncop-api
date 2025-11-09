package com.syncop_api.demo.dto.budget

import com.syncop_api.demo.entity.PeriodType
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class BudgetUpdateDTO(
    val budgetName: String? = null,
    val periodType: PeriodType? = null,
    val startDate: LocalDate? = null,
    val endDate: LocalDate? = null,
    val totalAmount: BigDecimal? = null,
    val currencyCode: String? = null,
    val isActive: Boolean? = null
)

