package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.recurringtransaction.RecurringTransactionCreateDTO
import com.syncop_api.demo.dto.recurringtransaction.RecurringTransactionResponseDTO
import com.syncop_api.demo.dto.recurringtransaction.RecurringTransactionUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.RecurringTransactionService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/recurring-transactions")
class RecurringTransactionController(
    private val recurringTransactionService: RecurringTransactionService
) {

    @PostMapping
    fun createRecurringTransaction(
        @Valid @RequestBody dto: RecurringTransactionCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<RecurringTransactionResponseDTO>> {
        val recurring = recurringTransactionService.createRecurringTransaction(currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(recurring, "Recurring transaction created successfully"))
    }

    @GetMapping("/{id}")
    fun getRecurringTransactionById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<RecurringTransactionResponseDTO>> {
        val recurring = recurringTransactionService.getRecurringTransactionById(id)
        if (recurring.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only access your own recurring transactions"))
        }
        return ResponseEntity.ok(ApiResponse.success(recurring))
    }

    @GetMapping
    fun getRecurringTransactions(
        @RequestParam(required = false, defaultValue = "false") activeOnly: Boolean,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<RecurringTransactionResponseDTO>>> {
        val transactions = recurringTransactionService.getRecurringTransactionsByUserId(currentUser.getId(), activeOnly)
        return ResponseEntity.ok(ApiResponse.success(transactions))
    }

    @PutMapping("/{id}")
    fun updateRecurringTransaction(
        @PathVariable id: Long,
        @Valid @RequestBody dto: RecurringTransactionUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<RecurringTransactionResponseDTO>> {
        val recurring = recurringTransactionService.updateRecurringTransaction(id, currentUser.getId(), dto)
        return ResponseEntity.ok(ApiResponse.success(recurring, "Recurring transaction updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteRecurringTransaction(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        recurringTransactionService.deleteRecurringTransaction(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Recurring transaction deleted successfully"))
    }
}

