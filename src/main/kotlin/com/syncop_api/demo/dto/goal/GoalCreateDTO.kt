package com.syncop_api.demo.dto.goal

import com.syncop_api.demo.entity.ContributionFrequency
import com.syncop_api.demo.entity.GoalType
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class GoalCreateDTO(
    @field:NotBlank(message = "Goal name is required")
    val goalName: String,

    @field:NotNull(message = "Goal type is required")
    val goalType: GoalType,

    @field:NotNull(message = "Target amount is required")
    @field:Positive(message = "Target amount must be positive")
    val targetAmount: BigDecimal,

    @field:PositiveOrZero(message = "Current amount must be positive or zero")
    val currentAmount: BigDecimal = BigDecimal.ZERO,

    val currencyCode: String = "USD",
    val targetDate: LocalDate? = null,
    val priority: Int = 1,
    val linkedAccountId: Long? = null,
    val autoContribute: Boolean = false,
    val contributionAmount: BigDecimal? = null,
    val contributionFrequency: ContributionFrequency? = null,
    val notes: String? = null
)

