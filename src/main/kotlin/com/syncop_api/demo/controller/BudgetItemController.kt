package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.budgetitem.BudgetItemCreateDTO
import com.syncop_api.demo.dto.budgetitem.BudgetItemResponseDTO
import com.syncop_api.demo.dto.budgetitem.BudgetItemUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.BudgetItemService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/budgets/{budgetId}/items")
class BudgetItemController(
    private val budgetItemService: BudgetItemService
) {

    @PostMapping
    fun createBudgetItem(
        @PathVariable budgetId: Long,
        @Valid @RequestBody dto: BudgetItemCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BudgetItemResponseDTO>> {
        val item = budgetItemService.createBudgetItem(budgetId, currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(item, "Budget item created successfully"))
    }

    @GetMapping
    fun getBudgetItems(
        @PathVariable budgetId: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<BudgetItemResponseDTO>>> {
        val items = budgetItemService.getBudgetItemsByBudgetId(budgetId)
        return ResponseEntity.ok(ApiResponse.success(items))
    }

    @GetMapping("/{id}")
    fun getBudgetItemById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BudgetItemResponseDTO>> {
        val item = budgetItemService.getBudgetItemById(id)
        return ResponseEntity.ok(ApiResponse.success(item))
    }

    @PutMapping("/{id}")
    fun updateBudgetItem(
        @PathVariable id: Long,
        @Valid @RequestBody dto: BudgetItemUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BudgetItemResponseDTO>> {
        val item = budgetItemService.updateBudgetItem(id, currentUser.getId(), dto)
        return ResponseEntity.ok(ApiResponse.success(item, "Budget item updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteBudgetItem(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        budgetItemService.deleteBudgetItem(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Budget item deleted successfully"))
    }
}

