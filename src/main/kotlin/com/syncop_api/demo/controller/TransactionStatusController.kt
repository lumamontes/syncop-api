package com.syncop_api.demo.controller

import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.transactionstatus.TransactionStatusResponseDTO
import com.syncop_api.demo.service.TransactionStatusService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/transaction-statuses")
class TransactionStatusController(
    private val transactionStatusService: TransactionStatusService
) {

    @GetMapping
    fun getAllTransactionStatuses(): ResponseEntity<ApiResponse<List<TransactionStatusResponseDTO>>> {
        val statuses = transactionStatusService.getAllTransactionStatuses()
        return ResponseEntity.ok(ApiResponse.success(statuses))
    }

    @GetMapping("/{id}")
    fun getTransactionStatusById(@PathVariable id: Int): ResponseEntity<ApiResponse<TransactionStatusResponseDTO>> {
        val status = transactionStatusService.getTransactionStatusById(id)
        return ResponseEntity.ok(ApiResponse.success(status))
    }

    @GetMapping("/code/{statusCode}")
    fun getTransactionStatusByCode(@PathVariable statusCode: String): ResponseEntity<ApiResponse<TransactionStatusResponseDTO>> {
        val status = transactionStatusService.getTransactionStatusByCode(statusCode)
        return ResponseEntity.ok(ApiResponse.success(status))
    }
}

