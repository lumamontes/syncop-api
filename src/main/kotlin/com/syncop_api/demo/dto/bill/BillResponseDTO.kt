package com.syncop_api.demo.dto.bill

import com.syncop_api.demo.entity.BillStatus
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

data class BillResponseDTO(
    val id: Long,
    val userId: Long,
    val recurringTransactionId: Long?,
    val billName: String,
    val payee: String,
    val amountDue: BigDecimal,
    val minimumPayment: BigDecimal?,
    val dueDate: LocalDate,
    val paidDate: LocalDate?,
    val paidAmount: BigDecimal?,
    val status: BillStatus,
    val notes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val isOverdue: Boolean // Calculated field
)

