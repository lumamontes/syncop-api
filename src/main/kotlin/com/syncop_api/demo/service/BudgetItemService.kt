package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.budgetitem.BudgetItemCreateDTO
import com.syncop_api.demo.dto.budgetitem.BudgetItemResponseDTO
import com.syncop_api.demo.dto.budgetitem.BudgetItemUpdateDTO
import com.syncop_api.demo.entity.BudgetItem
import com.syncop_api.demo.repository.BudgetItemRepository
import com.syncop_api.demo.repository.BudgetRepository
import com.syncop_api.demo.repository.CategoryRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class BudgetItemService(
    private val budgetItemRepository: BudgetItemRepository,
    private val budgetRepository: BudgetRepository,
    private val categoryRepository: CategoryRepository
) {

    fun createBudgetItem(budgetId: Long, userId: Long, dto: BudgetItemCreateDTO): BudgetItemResponseDTO {
        val budget = budgetRepository.findById(budgetId)
            .orElseThrow { ResourceNotFoundException("Budget not found with id: $budgetId") }

        if (budget.userId != userId) {
            throw IllegalArgumentException("You can only add items to your own budgets")
        }

        if (!categoryRepository.existsById(dto.categoryId)) {
            throw ResourceNotFoundException("Category not found with id: ${dto.categoryId}")
        }

        // Check if item already exists for this budget and category
        val existingItem = budgetItemRepository.findByBudgetIdAndCategoryId(budgetId, dto.categoryId)
        if (existingItem != null) {
            throw IllegalArgumentException("Budget item already exists for this category")
        }

        val budgetItem = BudgetItem(
            budgetId = budgetId,
            categoryId = dto.categoryId,
            plannedAmount = dto.plannedAmount,
            alertPercentage = dto.alertPercentage,
            notes = dto.notes
        )

        val savedItem = budgetItemRepository.save(budgetItem)
        return toResponseDTO(savedItem)
    }

    @Transactional(readOnly = true)
    fun getBudgetItemById(id: Long): BudgetItemResponseDTO {
        val item = budgetItemRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Budget item not found with id: $id") }
        return toResponseDTO(item)
    }

    @Transactional(readOnly = true)
    fun getBudgetItemsByBudgetId(budgetId: Long): List<BudgetItemResponseDTO> {
        return budgetItemRepository.findByBudgetId(budgetId).map { toResponseDTO(it) }
    }

    fun updateBudgetItem(id: Long, userId: Long, dto: BudgetItemUpdateDTO): BudgetItemResponseDTO {
        val item = budgetItemRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Budget item not found with id: $id") }

        val budget = budgetRepository.findById(item.budgetId)
            .orElseThrow { ResourceNotFoundException("Budget not found") }

        if (budget.userId != userId) {
            throw IllegalArgumentException("You can only update items in your own budgets")
        }

        val updatedItem = item.copy(
            plannedAmount = dto.plannedAmount ?: item.plannedAmount,
            actualAmount = dto.actualAmount ?: item.actualAmount,
            alertPercentage = dto.alertPercentage ?: item.alertPercentage,
            notes = dto.notes ?: item.notes,
            updatedAt = LocalDateTime.now()
        )

        val savedItem = budgetItemRepository.save(updatedItem)
        return toResponseDTO(savedItem)
    }

    fun deleteBudgetItem(id: Long, userId: Long) {
        val item = budgetItemRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Budget item not found with id: $id") }

        val budget = budgetRepository.findById(item.budgetId)
            .orElseThrow { ResourceNotFoundException("Budget not found") }

        if (budget.userId != userId) {
            throw IllegalArgumentException("You can only delete items from your own budgets")
        }

        budgetItemRepository.delete(item)
    }

    private fun toResponseDTO(item: BudgetItem): BudgetItemResponseDTO {
        return BudgetItemResponseDTO(
            id = item.id,
            budgetId = item.budgetId,
            categoryId = item.categoryId,
            plannedAmount = item.plannedAmount,
            actualAmount = item.actualAmount,
            alertPercentage = item.alertPercentage,
            notes = item.notes,
            createdAt = item.createdAt,
            updatedAt = item.updatedAt
        )
    }
}

