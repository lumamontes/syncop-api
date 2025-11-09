package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "recurring_transactions")
data class RecurringTransaction(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @Column(name = "account_id", nullable = false)
    val accountId: Long,

    @Column(name = "category_id")
    val categoryId: Long? = null,

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false)
    val transactionType: RecurringTransactionType,

    @Column(nullable = false, precision = 19, scale = 4)
    val amount: BigDecimal,

    @Column(name = "currency_code", length = 3)
    val currencyCode: String = "USD",

    @Column(length = 500)
    val description: String? = null,

    @Column(name = "merchant_name", length = 255)
    val merchantName: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val frequency: RecurringFrequency,

    @Column(name = "frequency_interval")
    val frequencyInterval: Int = 1, // Every N periods

    @Column(name = "day_of_month")
    val dayOfMonth: Int? = null, // For monthly recurring

    @Column(name = "day_of_week")
    val dayOfWeek: Int? = null, // For weekly recurring (1=Monday, 7=Sunday)

    @Column(name = "start_date", nullable = false)
    val startDate: LocalDate,

    @Column(name = "end_date")
    val endDate: LocalDate? = null,

    @Column(name = "next_due_date", nullable = false)
    val nextDueDate: LocalDate,

    @Column(name = "last_processed_date")
    val lastProcessedDate: LocalDate? = null,

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "auto_post")
    val autoPost: Boolean = true,

    @Column(name = "reminder_days")
    val reminderDays: Int = 3, // Remind N days before

    val notes: String? = null,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class RecurringTransactionType {
    DEBIT, CREDIT
}

enum class RecurringFrequency {
    DAILY, WEEKLY, BIWEEKLY, MONTHLY, QUARTERLY, YEARLY
}

