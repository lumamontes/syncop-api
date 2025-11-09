package com.syncop_api.demo.dto.goal

import com.syncop_api.demo.entity.ContributionFrequency
import com.syncop_api.demo.entity.GoalType
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class GoalUpdateDTO(
    val goalName: String? = null,
    val goalType: GoalType? = null,
    val targetAmount: BigDecimal? = null,
    val currentAmount: BigDecimal? = null,
    val currencyCode: String? = null,
    val targetDate: LocalDate? = null,
    val priority: Int? = null,
    val linkedAccountId: Long? = null,
    val autoContribute: Boolean? = null,
    val contributionAmount: BigDecimal? = null,
    val contributionFrequency: ContributionFrequency? = null,
    val isActive: Boolean? = null,
    val notes: String? = null
)

