package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "budget_items")
data class BudgetItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "budget_id", nullable = false)
    val budgetId: Long,

    @Column(name = "category_id", nullable = false)
    val categoryId: Long,

    @Column(name = "planned_amount", nullable = false, precision = 19, scale = 4)
    val plannedAmount: BigDecimal,

    @Column(name = "actual_amount", precision = 19, scale = 4)
    val actualAmount: BigDecimal = BigDecimal.ZERO,

    @Column(name = "alert_percentage", precision = 5, scale = 2)
    val alertPercentage: BigDecimal = BigDecimal("80.00"),

    val notes: String? = null,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

