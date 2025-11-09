package com.syncop_api.demo.dto.account

import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class AccountResponseDTO(
    val id: Long,
    val userId: Long,
    val institutionId: Long?,
    val accountTypeId: Int,
    val accountNumber: String?,
    val accountName: String,
    val currencyCode: String,
    val currentBalance: BigDecimal,
    val availableBalance: BigDecimal,
    val creditLimit: BigDecimal?,
    val interestRate: BigDecimal?,
    val openingDate: LocalDate?,
    val closingDate: LocalDate?,
    val isActive: Boolean,
    val isDefault: Boolean,
    val syncEnabled: Boolean,
    val lastSyncAt: LocalDateTime?,
    val notes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

