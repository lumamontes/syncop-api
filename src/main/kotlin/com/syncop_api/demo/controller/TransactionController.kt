package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.transaction.TransactionCreateDTO
import com.syncop_api.demo.dto.transaction.TransactionResponseDTO
import com.syncop_api.demo.dto.transaction.TransactionUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.TransactionService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/transactions")
class TransactionController(
    private val transactionService: TransactionService
) {

    @PostMapping
    fun createTransaction(
        @Valid @RequestBody dto: TransactionCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<TransactionResponseDTO>> {
        // Ensure user can only create transactions for themselves
        val transactionDto = dto.copy(userId = currentUser.getId())
        val transaction = transactionService.createTransaction(transactionDto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(transaction, "Transaction created successfully"))
    }

    @GetMapping("/{id}")
    fun getTransactionById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<TransactionResponseDTO>> {
        val transaction = transactionService.getTransactionById(id)
        // Ensure user can only access their own transactions
        if (transaction.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only access your own transactions"))
        }
        return ResponseEntity.ok(ApiResponse.success(transaction))
    }

    @GetMapping
    fun getAllTransactions(
        @RequestParam(required = false) accountId: Long?,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<TransactionResponseDTO>>> {
        // Users can only see their own transactions
        val transactions = if (accountId != null) {
            transactionService.getTransactionsByAccountId(accountId)
                .filter { it.userId == currentUser.getId() }
        } else {
            transactionService.getTransactionsByUserId(currentUser.getId())
        }
        return ResponseEntity.ok(ApiResponse.success(transactions))
    }

    @PutMapping("/{id}")
    fun updateTransaction(
        @PathVariable id: Long,
        @Valid @RequestBody dto: TransactionUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<TransactionResponseDTO>> {
        val transaction = transactionService.getTransactionById(id)
        // Ensure user can only update their own transactions
        if (transaction.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only update your own transactions"))
        }
        val updatedTransaction = transactionService.updateTransaction(id, dto)
        return ResponseEntity.ok(ApiResponse.success(updatedTransaction, "Transaction updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteTransaction(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        val transaction = transactionService.getTransactionById(id)
        // Ensure user can only delete their own transactions
        if (transaction.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only delete your own transactions"))
        }
        transactionService.deleteTransaction(id)
        return ResponseEntity.ok(ApiResponse.success(Unit, "Transaction deleted successfully"))
    }
}

