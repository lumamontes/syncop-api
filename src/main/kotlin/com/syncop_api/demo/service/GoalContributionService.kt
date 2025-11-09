package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.goalcontribution.GoalContributionCreateDTO
import com.syncop_api.demo.dto.goalcontribution.GoalContributionResponseDTO
import com.syncop_api.demo.entity.GoalContribution
import com.syncop_api.demo.repository.GoalContributionRepository
import com.syncop_api.demo.repository.GoalRepository
import com.syncop_api.demo.repository.TransactionRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.LocalDateTime

@Service
@Transactional
class GoalContributionService(
    private val goalContributionRepository: GoalContributionRepository,
    private val goalRepository: GoalRepository,
    private val transactionRepository: TransactionRepository,
    private val goalService: GoalService
) {

    fun createContribution(goalId: Long, userId: Long, dto: GoalContributionCreateDTO): GoalContributionResponseDTO {
        val goal = goalRepository.findById(goalId)
            .orElseThrow { ResourceNotFoundException("Goal not found with id: $goalId") }

        if (goal.userId != userId) {
            throw IllegalArgumentException("You can only add contributions to your own goals")
        }

        if (dto.transactionId != null && !transactionRepository.existsById(dto.transactionId)) {
            throw ResourceNotFoundException("Transaction not found with id: ${dto.transactionId}")
        }

        val contribution = GoalContribution(
            goalId = goalId,
            transactionId = dto.transactionId,
            amount = dto.amount,
            contributionDate = dto.contributionDate,
            notes = dto.notes
        )

        val savedContribution = goalContributionRepository.save(contribution)

        // Update goal's current amount
        val newCurrentAmount = goal.currentAmount.add(dto.amount)
        goalService.updateGoal(goalId, userId, com.syncop_api.demo.dto.goal.GoalUpdateDTO(currentAmount = newCurrentAmount))

        return toResponseDTO(savedContribution)
    }

    @Transactional(readOnly = true)
    fun getContributionById(id: Long): GoalContributionResponseDTO {
        val contribution = goalContributionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Goal contribution not found with id: $id") }
        return toResponseDTO(contribution)
    }

    @Transactional(readOnly = true)
    fun getContributionsByGoalId(goalId: Long): List<GoalContributionResponseDTO> {
        return goalContributionRepository.findByGoalId(goalId).map { toResponseDTO(it) }
    }

    fun deleteContribution(id: Long, userId: Long) {
        val contribution = goalContributionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Goal contribution not found with id: $id") }

        val goal = goalRepository.findById(contribution.goalId)
            .orElseThrow { ResourceNotFoundException("Goal not found") }

        if (goal.userId != userId) {
            throw IllegalArgumentException("You can only delete contributions from your own goals")
        }

        // Update goal's current amount (subtract contribution)
        val newCurrentAmount = goal.currentAmount.subtract(contribution.amount)
        goalService.updateGoal(contribution.goalId, userId, com.syncop_api.demo.dto.goal.GoalUpdateDTO(currentAmount = newCurrentAmount))

        goalContributionRepository.delete(contribution)
    }

    private fun toResponseDTO(contribution: GoalContribution): GoalContributionResponseDTO {
        return GoalContributionResponseDTO(
            id = contribution.id,
            goalId = contribution.goalId,
            transactionId = contribution.transactionId,
            amount = contribution.amount,
            contributionDate = contribution.contributionDate,
            notes = contribution.notes,
            createdAt = contribution.createdAt
        )
    }
}

