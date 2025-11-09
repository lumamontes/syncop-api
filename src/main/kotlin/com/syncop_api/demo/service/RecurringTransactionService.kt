package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.recurringtransaction.RecurringTransactionCreateDTO
import com.syncop_api.demo.dto.recurringtransaction.RecurringTransactionResponseDTO
import com.syncop_api.demo.dto.recurringtransaction.RecurringTransactionUpdateDTO
import com.syncop_api.demo.entity.RecurringTransaction
import com.syncop_api.demo.repository.AccountRepository
import com.syncop_api.demo.repository.CategoryRepository
import com.syncop_api.demo.repository.RecurringTransactionRepository
import com.syncop_api.demo.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class RecurringTransactionService(
    private val recurringTransactionRepository: RecurringTransactionRepository,
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository,
    private val categoryRepository: CategoryRepository
) {

    fun createRecurringTransaction(userId: Long, dto: RecurringTransactionCreateDTO): RecurringTransactionResponseDTO {
        if (!userRepository.existsById(userId)) {
            throw ResourceNotFoundException("User not found with id: $userId")
        }

        if (!accountRepository.existsById(dto.accountId)) {
            throw ResourceNotFoundException("Account not found with id: ${dto.accountId}")
        }

        if (dto.categoryId != null && !categoryRepository.existsById(dto.categoryId)) {
            throw ResourceNotFoundException("Category not found with id: ${dto.categoryId}")
        }

        val recurringTransaction = RecurringTransaction(
            userId = userId,
            accountId = dto.accountId,
            categoryId = dto.categoryId,
            transactionType = dto.transactionType,
            amount = dto.amount,
            currencyCode = dto.currencyCode,
            description = dto.description,
            merchantName = dto.merchantName,
            frequency = dto.frequency,
            frequencyInterval = dto.frequencyInterval,
            dayOfMonth = dto.dayOfMonth,
            dayOfWeek = dto.dayOfWeek,
            startDate = dto.startDate,
            endDate = dto.endDate,
            nextDueDate = dto.nextDueDate,
            autoPost = dto.autoPost,
            reminderDays = dto.reminderDays,
            notes = dto.notes
        )

        val saved = recurringTransactionRepository.save(recurringTransaction)
        return toResponseDTO(saved)
    }

    @Transactional(readOnly = true)
    fun getRecurringTransactionById(id: Long): RecurringTransactionResponseDTO {
        val recurring = recurringTransactionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Recurring transaction not found with id: $id") }
        return toResponseDTO(recurring)
    }

    @Transactional(readOnly = true)
    fun getRecurringTransactionsByUserId(userId: Long, activeOnly: Boolean = false): List<RecurringTransactionResponseDTO> {
        val transactions = if (activeOnly) {
            recurringTransactionRepository.findByUserIdAndIsActive(userId, true)
        } else {
            recurringTransactionRepository.findByUserId(userId)
        }
        return transactions.map { toResponseDTO(it) }
    }

    fun updateRecurringTransaction(id: Long, userId: Long, dto: RecurringTransactionUpdateDTO): RecurringTransactionResponseDTO {
        val recurring = recurringTransactionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Recurring transaction not found with id: $id") }

        if (recurring.userId != userId) {
            throw IllegalArgumentException("You can only update your own recurring transactions")
        }

        if (dto.categoryId != null && !categoryRepository.existsById(dto.categoryId)) {
            throw ResourceNotFoundException("Category not found with id: ${dto.categoryId}")
        }

        val updated = recurring.copy(
            categoryId = dto.categoryId ?: recurring.categoryId,
            transactionType = dto.transactionType ?: recurring.transactionType,
            amount = dto.amount ?: recurring.amount,
            currencyCode = dto.currencyCode ?: recurring.currencyCode,
            description = dto.description ?: recurring.description,
            merchantName = dto.merchantName ?: recurring.merchantName,
            frequency = dto.frequency ?: recurring.frequency,
            frequencyInterval = dto.frequencyInterval ?: recurring.frequencyInterval,
            dayOfMonth = dto.dayOfMonth ?: recurring.dayOfMonth,
            dayOfWeek = dto.dayOfWeek ?: recurring.dayOfWeek,
            startDate = dto.startDate ?: recurring.startDate,
            endDate = dto.endDate ?: recurring.endDate,
            nextDueDate = dto.nextDueDate ?: recurring.nextDueDate,
            isActive = dto.isActive ?: recurring.isActive,
            autoPost = dto.autoPost ?: recurring.autoPost,
            reminderDays = dto.reminderDays ?: recurring.reminderDays,
            notes = dto.notes ?: recurring.notes,
            updatedAt = LocalDateTime.now()
        )

        val saved = recurringTransactionRepository.save(updated)
        return toResponseDTO(saved)
    }

    fun deleteRecurringTransaction(id: Long, userId: Long) {
        val recurring = recurringTransactionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Recurring transaction not found with id: $id") }

        if (recurring.userId != userId) {
            throw IllegalArgumentException("You can only delete your own recurring transactions")
        }

        recurringTransactionRepository.delete(recurring)
    }

    private fun toResponseDTO(recurring: RecurringTransaction): RecurringTransactionResponseDTO {
        return RecurringTransactionResponseDTO(
            id = recurring.id,
            userId = recurring.userId,
            accountId = recurring.accountId,
            categoryId = recurring.categoryId,
            transactionType = recurring.transactionType,
            amount = recurring.amount,
            currencyCode = recurring.currencyCode,
            description = recurring.description,
            merchantName = recurring.merchantName,
            frequency = recurring.frequency,
            frequencyInterval = recurring.frequencyInterval,
            dayOfMonth = recurring.dayOfMonth,
            dayOfWeek = recurring.dayOfWeek,
            startDate = recurring.startDate,
            endDate = recurring.endDate,
            nextDueDate = recurring.nextDueDate,
            lastProcessedDate = recurring.lastProcessedDate,
            isActive = recurring.isActive,
            autoPost = recurring.autoPost,
            reminderDays = recurring.reminderDays,
            notes = recurring.notes,
            createdAt = recurring.createdAt,
            updatedAt = recurring.updatedAt
        )
    }
}

