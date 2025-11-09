package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "transactions")
data class Transaction(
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
    val transactionType: TransactionType,

    @Column(nullable = false, precision = 19, scale = 4)
    val amount: BigDecimal,

    @Column(name = "currency_code", length = 3)
    val currencyCode: String = "USD",

    @Column(name = "transaction_date", nullable = false)
    val transactionDate: LocalDate,

    @Column(name = "posting_date")
    val postingDate: LocalDate? = null,

    @Column(length = 500)
    val description: String? = null,

    @Column(name = "merchant_name", length = 255)
    val merchantName: String? = null,

    @Column(name = "reference_number", length = 100)
    val referenceNumber: String? = null,

    @Column(name = "status_id")
    val statusId: Int = 1, // Default to completed

    @Column(name = "is_recurring")
    val isRecurring: Boolean = false,

    @Column(name = "parent_transaction_id")
    val parentTransactionId: Long? = null, // For split transactions

    @Column(name = "transfer_account_id")
    val transferAccountId: Long? = null, // For transfers between accounts

    @Column(length = 255)
    val location: String? = null,

    val notes: String? = null,

    @Column(columnDefinition = "JSON")
    val tags: String? = null, // JSON array as string

    @Column(columnDefinition = "JSON")
    val attachments: String? = null, // JSON array as string

    @Column(name = "is_deleted")
    val isDeleted: Boolean = false,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class TransactionType {
    DEBIT, CREDIT, TRANSFER
}

