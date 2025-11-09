package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.budget.BudgetCreateDTO
import com.syncop_api.demo.dto.budget.BudgetResponseDTO
import com.syncop_api.demo.dto.budget.BudgetUpdateDTO
import com.syncop_api.demo.entity.Budget
import com.syncop_api.demo.repository.BudgetRepository
import com.syncop_api.demo.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class BudgetService(
    private val budgetRepository: BudgetRepository,
    private val userRepository: UserRepository
) {

    fun createBudget(userId: Long, dto: BudgetCreateDTO): BudgetResponseDTO {
        if (!userRepository.existsById(userId)) {
            throw ResourceNotFoundException("User not found with id: $userId")
        }

        if (dto.endDate.isBefore(dto.startDate)) {
            throw IllegalArgumentException("End date must be after start date")
        }

        val budget = Budget(
            userId = userId,
            budgetName = dto.budgetName,
            periodType = dto.periodType,
            startDate = dto.startDate,
            endDate = dto.endDate,
            totalAmount = dto.totalAmount,
            currencyCode = dto.currencyCode
        )

        val savedBudget = budgetRepository.save(budget)
        return toResponseDTO(savedBudget)
    }

    @Transactional(readOnly = true)
    fun getBudgetById(id: Long): BudgetResponseDTO {
        val budget = budgetRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Budget not found with id: $id") }
        return toResponseDTO(budget)
    }

    @Transactional(readOnly = true)
    fun getBudgetsByUserId(userId: Long, activeOnly: Boolean = false): List<BudgetResponseDTO> {
        val budgets = if (activeOnly) {
            budgetRepository.findByUserIdAndIsActive(userId, true)
        } else {
            budgetRepository.findByUserId(userId)
        }
        return budgets.map { toResponseDTO(it) }
    }

    fun updateBudget(id: Long, userId: Long, dto: BudgetUpdateDTO): BudgetResponseDTO {
        val budget = budgetRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Budget not found with id: $id") }

        if (budget.userId != userId) {
            throw IllegalArgumentException("You can only update your own budgets")
        }

        val startDate = dto.startDate ?: budget.startDate
        val endDate = dto.endDate ?: budget.endDate

        if (endDate.isBefore(startDate)) {
            throw IllegalArgumentException("End date must be after start date")
        }

        val updatedBudget = budget.copy(
            budgetName = dto.budgetName ?: budget.budgetName,
            periodType = dto.periodType ?: budget.periodType,
            startDate = startDate,
            endDate = endDate,
            totalAmount = dto.totalAmount ?: budget.totalAmount,
            currencyCode = dto.currencyCode ?: budget.currencyCode,
            isActive = dto.isActive ?: budget.isActive,
            updatedAt = LocalDateTime.now()
        )

        val savedBudget = budgetRepository.save(updatedBudget)
        return toResponseDTO(savedBudget)
    }

    fun deleteBudget(id: Long, userId: Long) {
        val budget = budgetRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Budget not found with id: $id") }

        if (budget.userId != userId) {
            throw IllegalArgumentException("You can only delete your own budgets")
        }

        budgetRepository.delete(budget)
    }

    private fun toResponseDTO(budget: Budget): BudgetResponseDTO {
        return BudgetResponseDTO(
            id = budget.id,
            userId = budget.userId,
            budgetName = budget.budgetName,
            periodType = budget.periodType,
            startDate = budget.startDate,
            endDate = budget.endDate,
            totalAmount = budget.totalAmount,
            currencyCode = budget.currencyCode,
            isActive = budget.isActive,
            createdAt = budget.createdAt,
            updatedAt = budget.updatedAt
        )
    }
}

