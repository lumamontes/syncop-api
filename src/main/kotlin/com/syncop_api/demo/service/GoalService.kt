package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.goal.GoalCreateDTO
import com.syncop_api.demo.dto.goal.GoalResponseDTO
import com.syncop_api.demo.dto.goal.GoalUpdateDTO
import com.syncop_api.demo.entity.Goal
import com.syncop_api.demo.repository.AccountRepository
import com.syncop_api.demo.repository.GoalRepository
import com.syncop_api.demo.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Service
@Transactional
class GoalService(
    private val goalRepository: GoalRepository,
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository
) {

    fun createGoal(userId: Long, dto: GoalCreateDTO): GoalResponseDTO {
        if (!userRepository.existsById(userId)) {
            throw ResourceNotFoundException("User not found with id: $userId")
        }

        if (dto.linkedAccountId != null && !accountRepository.existsById(dto.linkedAccountId)) {
            throw ResourceNotFoundException("Account not found with id: ${dto.linkedAccountId}")
        }

        val goal = Goal(
            userId = userId,
            goalName = dto.goalName,
            goalType = dto.goalType,
            targetAmount = dto.targetAmount,
            currentAmount = dto.currentAmount,
            currencyCode = dto.currencyCode,
            targetDate = dto.targetDate,
            priority = dto.priority,
            linkedAccountId = dto.linkedAccountId,
            autoContribute = dto.autoContribute,
            contributionAmount = dto.contributionAmount,
            contributionFrequency = dto.contributionFrequency,
            notes = dto.notes
        )

        val savedGoal = goalRepository.save(goal)
        return toResponseDTO(savedGoal)
    }

    @Transactional(readOnly = true)
    fun getGoalById(id: Long): GoalResponseDTO {
        val goal = goalRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Goal not found with id: $id") }
        return toResponseDTO(goal)
    }

    @Transactional(readOnly = true)
    fun getGoalsByUserId(userId: Long, activeOnly: Boolean = false): List<GoalResponseDTO> {
        val goals = if (activeOnly) {
            goalRepository.findByUserIdAndIsActive(userId, true)
        } else {
            goalRepository.findByUserId(userId)
        }
        return goals.map { toResponseDTO(it) }
    }

    fun updateGoal(id: Long, userId: Long, dto: GoalUpdateDTO): GoalResponseDTO {
        val goal = goalRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Goal not found with id: $id") }

        if (goal.userId != userId) {
            throw IllegalArgumentException("You can only update your own goals")
        }

        if (dto.linkedAccountId != null && !accountRepository.existsById(dto.linkedAccountId)) {
            throw ResourceNotFoundException("Account not found with id: ${dto.linkedAccountId}")
        }

        val updatedGoal = goal.copy(
            goalName = dto.goalName ?: goal.goalName,
            goalType = dto.goalType ?: goal.goalType,
            targetAmount = dto.targetAmount ?: goal.targetAmount,
            currentAmount = dto.currentAmount ?: goal.currentAmount,
            currencyCode = dto.currencyCode ?: goal.currencyCode,
            targetDate = dto.targetDate ?: goal.targetDate,
            priority = dto.priority ?: goal.priority,
            linkedAccountId = dto.linkedAccountId ?: goal.linkedAccountId,
            autoContribute = dto.autoContribute ?: goal.autoContribute,
            contributionAmount = dto.contributionAmount ?: goal.contributionAmount,
            contributionFrequency = dto.contributionFrequency ?: goal.contributionFrequency,
            isActive = dto.isActive ?: goal.isActive,
            notes = dto.notes ?: goal.notes,
            updatedAt = LocalDateTime.now()
        )

        // Check if goal is achieved
        val isAchieved = updatedGoal.currentAmount >= updatedGoal.targetAmount
        val finalGoal = if (isAchieved && !updatedGoal.isAchieved) {
            updatedGoal.copy(
                isAchieved = true,
                achievedDate = LocalDate.now()
            )
        } else {
            updatedGoal
        }

        val savedGoal = goalRepository.save(finalGoal)
        return toResponseDTO(savedGoal)
    }

    fun deleteGoal(id: Long, userId: Long) {
        val goal = goalRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Goal not found with id: $id") }

        if (goal.userId != userId) {
            throw IllegalArgumentException("You can only delete your own goals")
        }

        goalRepository.delete(goal)
    }

    private fun toResponseDTO(goal: Goal): GoalResponseDTO {
        val progressPercentage = if (goal.targetAmount > BigDecimal.ZERO) {
            (goal.currentAmount.divide(goal.targetAmount, 4, java.math.RoundingMode.HALF_UP)
                .multiply(BigDecimal("100"))).toDouble()
        } else {
            0.0
        }

        return GoalResponseDTO(
            id = goal.id,
            userId = goal.userId,
            goalName = goal.goalName,
            goalType = goal.goalType,
            targetAmount = goal.targetAmount,
            currentAmount = goal.currentAmount,
            currencyCode = goal.currencyCode,
            targetDate = goal.targetDate,
            priority = goal.priority,
            linkedAccountId = goal.linkedAccountId,
            autoContribute = goal.autoContribute,
            contributionAmount = goal.contributionAmount,
            contributionFrequency = goal.contributionFrequency,
            isAchieved = goal.isAchieved,
            achievedDate = goal.achievedDate,
            isActive = goal.isActive,
            notes = goal.notes,
            createdAt = goal.createdAt,
            updatedAt = goal.updatedAt,
            progressPercentage = progressPercentage
        )
    }
}

