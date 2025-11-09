package com.syncop_api.demo.dto.transactionstatus

data class TransactionStatusResponseDTO(
    val id: Int,
    val statusCode: String,
    val statusName: String,
    val description: String?
)

