package com.syncop_api.demo.dto.budget

import com.syncop_api.demo.entity.PeriodType
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class BudgetCreateDTO(
    @field:NotBlank(message = "Budget name is required")
    val budgetName: String,

    @field:NotNull(message = "Period type is required")
    val periodType: PeriodType,

    @field:NotNull(message = "Start date is required")
    val startDate: LocalDate,

    @field:NotNull(message = "End date is required")
    val endDate: LocalDate,

    @field:NotNull(message = "Total amount is required")
    @field:PositiveOrZero(message = "Total amount must be positive or zero")
    val totalAmount: BigDecimal,

    val currencyCode: String = "USD"
)

