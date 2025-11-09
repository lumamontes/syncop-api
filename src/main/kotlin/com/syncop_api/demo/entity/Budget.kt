package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "budgets")
data class Budget(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @Column(name = "budget_name", nullable = false, length = 255)
    val budgetName: String,

    @Enumerated(EnumType.STRING)
    @Column(name = "period_type", nullable = false)
    val periodType: PeriodType,

    @Column(name = "start_date", nullable = false)
    val startDate: LocalDate,

    @Column(name = "end_date", nullable = false)
    val endDate: LocalDate,

    @Column(name = "total_amount", nullable = false, precision = 19, scale = 4)
    val totalAmount: BigDecimal,

    @Column(name = "currency_code", length = 3)
    val currencyCode: String = "USD",

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class PeriodType {
    MONTHLY, QUARTERLY, YEARLY, CUSTOM
}

