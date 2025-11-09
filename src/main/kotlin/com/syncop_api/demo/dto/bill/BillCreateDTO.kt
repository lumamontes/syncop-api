package com.syncop_api.demo.dto.bill

import com.syncop_api.demo.entity.BillStatus
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class BillCreateDTO(
    val recurringTransactionId: Long? = null,

    @field:NotBlank(message = "Bill name is required")
    val billName: String,

    @field:NotBlank(message = "Payee is required")
    val payee: String,

    @field:NotNull(message = "Amount due is required")
    @field:Positive(message = "Amount due must be positive")
    val amountDue: BigDecimal,

    val minimumPayment: BigDecimal? = null,

    @field:NotNull(message = "Due date is required")
    val dueDate: LocalDate,

    val status: BillStatus = BillStatus.PENDING,
    val notes: String? = null
)

