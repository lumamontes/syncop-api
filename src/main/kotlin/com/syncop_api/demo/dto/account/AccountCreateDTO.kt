package com.syncop_api.demo.dto.account

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class AccountCreateDTO(
    @field:NotNull(message = "User ID is required")
    val userId: Long,

    val institutionId: Long? = null,

    @field:NotNull(message = "Account type ID is required")
    val accountTypeId: Int,

    val accountNumber: String? = null,

    @field:NotBlank(message = "Account name is required")
    val accountName: String,

    val currencyCode: String = "USD",

    @field:PositiveOrZero(message = "Current balance must be positive or zero")
    val currentBalance: BigDecimal = BigDecimal.ZERO,

    @field:PositiveOrZero(message = "Available balance must be positive or zero")
    val availableBalance: BigDecimal = BigDecimal.ZERO,

    val creditLimit: BigDecimal? = null,
    val interestRate: BigDecimal? = null,
    val openingDate: LocalDate? = null,
    val closingDate: LocalDate? = null,
    val isDefault: Boolean = false,
    val syncEnabled: Boolean = false,
    val notes: String? = null
)

