package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "goals")
data class Goal(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @Column(name = "goal_name", nullable = false, length = 255)
    val goalName: String,

    @Enumerated(EnumType.STRING)
    @Column(name = "goal_type", nullable = false)
    val goalType: GoalType,

    @Column(name = "target_amount", nullable = false, precision = 19, scale = 4)
    val targetAmount: BigDecimal,

    @Column(name = "current_amount", precision = 19, scale = 4)
    val currentAmount: BigDecimal = BigDecimal.ZERO,

    @Column(name = "currency_code", length = 3)
    val currencyCode: String = "USD",

    @Column(name = "target_date")
    val targetDate: LocalDate? = null,

    val priority: Int = 1,

    @Column(name = "linked_account_id")
    val linkedAccountId: Long? = null,

    @Column(name = "auto_contribute")
    val autoContribute: Boolean = false,

    @Column(name = "contribution_amount", precision = 19, scale = 4)
    val contributionAmount: BigDecimal? = null,

    @Enumerated(EnumType.STRING)
    @Column(name = "contribution_frequency", length = 20)
    val contributionFrequency: ContributionFrequency? = null,

    @Column(name = "is_achieved")
    val isAchieved: Boolean = false,

    @Column(name = "achieved_date")
    val achievedDate: LocalDate? = null,

    @Column(name = "is_active")
    val isActive: Boolean = true,

    val notes: String? = null,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class GoalType {
    SAVINGS, DEBT_PAYOFF, INVESTMENT, PURCHASE, EMERGENCY_FUND, OTHER
}

enum class ContributionFrequency {
    WEEKLY, BIWEEKLY, MONTHLY, QUARTERLY
}

