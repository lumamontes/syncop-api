package com.syncop_api.demo.dto.bill

import com.syncop_api.demo.entity.BillStatus
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate

data class BillUpdateDTO(
    val billName: String? = null,
    val payee: String? = null,
    val amountDue: BigDecimal? = null,
    val minimumPayment: BigDecimal? = null,
    val dueDate: LocalDate? = null,
    val paidDate: LocalDate? = null,
    val paidAmount: BigDecimal? = null,
    val status: BillStatus? = null,
    val notes: String? = null
)

