package com.syncop_api.demo.dto.goalcontribution

import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class GoalContributionCreateDTO(
    @field:NotNull(message = "Amount is required")
    @field:Positive(message = "Amount must be positive")
    val amount: BigDecimal,

    @field:NotNull(message = "Contribution date is required")
    val contributionDate: LocalDate,

    val transactionId: Long? = null,
    val notes: String? = null
)

