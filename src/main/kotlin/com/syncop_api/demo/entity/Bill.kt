package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "bills")
data class Bill(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @Column(name = "recurring_transaction_id")
    val recurringTransactionId: Long? = null,

    @Column(name = "bill_name", nullable = false, length = 255)
    val billName: String,

    @Column(nullable = false, length = 255)
    val payee: String,

    @Column(name = "amount_due", nullable = false, precision = 19, scale = 4)
    val amountDue: BigDecimal,

    @Column(name = "minimum_payment", precision = 19, scale = 4)
    val minimumPayment: BigDecimal? = null,

    @Column(name = "due_date", nullable = false)
    val dueDate: LocalDate,

    @Column(name = "paid_date")
    val paidDate: LocalDate? = null,

    @Column(name = "paid_amount", precision = 19, scale = 4)
    val paidAmount: BigDecimal? = null,

    @Enumerated(EnumType.STRING)
    val status: BillStatus = BillStatus.PENDING,

    val notes: String? = null,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class BillStatus {
    PENDING, PAID, OVERDUE, CANCELLED
}

