package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "accounts")
data class Account(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @Column(name = "institution_id")
    val institutionId: Long? = null,

    @Column(name = "account_type_id", nullable = false)
    val accountTypeId: Int,

    @Column(name = "account_number", length = 100)
    val accountNumber: String? = null,

    @Column(name = "account_name", nullable = false, length = 255)
    val accountName: String,

    @Column(name = "currency_code", length = 3)
    val currencyCode: String = "USD",

    @Column(name = "current_balance", precision = 19, scale = 4)
    val currentBalance: BigDecimal = BigDecimal.ZERO,

    @Column(name = "available_balance", precision = 19, scale = 4)
    val availableBalance: BigDecimal = BigDecimal.ZERO,

    @Column(name = "credit_limit", precision = 19, scale = 4)
    val creditLimit: BigDecimal? = null,

    @Column(name = "interest_rate", precision = 5, scale = 4)
    val interestRate: BigDecimal? = null,

    @Column(name = "opening_date")
    val openingDate: LocalDate? = null,

    @Column(name = "closing_date")
    val closingDate: LocalDate? = null,

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "is_default")
    val isDefault: Boolean = false,

    @Column(name = "sync_enabled")
    val syncEnabled: Boolean = false,

    @Column(name = "last_sync_at")
    val lastSyncAt: LocalDateTime? = null,

    val notes: String? = null,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

