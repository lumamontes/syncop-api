package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.budget.BudgetCreateDTO
import com.syncop_api.demo.dto.budget.BudgetResponseDTO
import com.syncop_api.demo.dto.budget.BudgetUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.BudgetService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/budgets")
class BudgetController(
    private val budgetService: BudgetService
) {

    @PostMapping
    fun createBudget(
        @Valid @RequestBody dto: BudgetCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BudgetResponseDTO>> {
        val budget = budgetService.createBudget(currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(budget, "Budget created successfully"))
    }

    @GetMapping("/{id}")
    fun getBudgetById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BudgetResponseDTO>> {
        val budget = budgetService.getBudgetById(id)
        if (budget.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only access your own budgets"))
        }
        return ResponseEntity.ok(ApiResponse.success(budget))
    }

    @GetMapping
    fun getBudgets(
        @RequestParam(required = false, defaultValue = "false") activeOnly: Boolean,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<BudgetResponseDTO>>> {
        val budgets = budgetService.getBudgetsByUserId(currentUser.getId(), activeOnly)
        return ResponseEntity.ok(ApiResponse.success(budgets))
    }

    @PutMapping("/{id}")
    fun updateBudget(
        @PathVariable id: Long,
        @Valid @RequestBody dto: BudgetUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BudgetResponseDTO>> {
        val budget = budgetService.updateBudget(id, currentUser.getId(), dto)
        return ResponseEntity.ok(ApiResponse.success(budget, "Budget updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteBudget(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        budgetService.deleteBudget(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Budget deleted successfully"))
    }
}

