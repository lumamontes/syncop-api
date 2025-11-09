package com.syncop_api.demo.dto.goal

import com.syncop_api.demo.entity.ContributionFrequency
import com.syncop_api.demo.entity.GoalType
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class GoalResponseDTO(
    val id: Long,
    val userId: Long,
    val goalName: String,
    val goalType: GoalType,
    val targetAmount: BigDecimal,
    val currentAmount: BigDecimal,
    val currencyCode: String,
    val targetDate: LocalDate?,
    val priority: Int,
    val linkedAccountId: Long?,
    val autoContribute: Boolean,
    val contributionAmount: BigDecimal?,
    val contributionFrequency: ContributionFrequency?,
    val isAchieved: Boolean,
    val achievedDate: LocalDate?,
    val isActive: Boolean,
    val notes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val progressPercentage: Double // Calculated field
)

