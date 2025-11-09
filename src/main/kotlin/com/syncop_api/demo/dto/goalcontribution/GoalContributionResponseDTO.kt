package com.syncop_api.demo.dto.goalcontribution

import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class GoalContributionResponseDTO(
    val id: Long,
    val goalId: Long,
    val transactionId: Long?,
    val amount: BigDecimal,
    val contributionDate: LocalDate,
    val notes: String?,
    val createdAt: LocalDateTime
)

