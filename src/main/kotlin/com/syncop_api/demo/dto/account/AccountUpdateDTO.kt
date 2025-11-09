package com.syncop_api.demo.dto.account

import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class AccountUpdateDTO(
    val accountName: String? = null,
    val currencyCode: String? = null,
    val currentBalance: BigDecimal? = null,
    val availableBalance: BigDecimal? = null,
    val creditLimit: BigDecimal? = null,
    val interestRate: BigDecimal? = null,
    val openingDate: LocalDate? = null,
    val closingDate: LocalDate? = null,
    val isActive: Boolean? = null,
    val isDefault: Boolean? = null,
    val syncEnabled: Boolean? = null,
    val notes: String? = null
)

