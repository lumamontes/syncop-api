package com.syncop_api.demo.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.transaction.TransactionCreateDTO
import com.syncop_api.demo.dto.transaction.TransactionResponseDTO
import com.syncop_api.demo.dto.transaction.TransactionUpdateDTO
import com.syncop_api.demo.entity.Transaction
import com.syncop_api.demo.repository.AccountRepository
import com.syncop_api.demo.repository.TransactionRepository
import com.syncop_api.demo.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class TransactionService(
    private val transactionRepository: TransactionRepository,
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository,
    private val objectMapper: ObjectMapper
) {

    fun createTransaction(dto: TransactionCreateDTO): TransactionResponseDTO {
        // Verify user exists
        if (!userRepository.existsById(dto.userId)) {
            throw ResourceNotFoundException("User not found with id: ${dto.userId}")
        }

        // Verify account exists
        if (!accountRepository.existsById(dto.accountId)) {
            throw ResourceNotFoundException("Account not found with id: ${dto.accountId}")
        }

        val transaction = Transaction(
            userId = dto.userId,
            accountId = dto.accountId,
            categoryId = dto.categoryId,
            transactionType = dto.transactionType,
            amount = dto.amount,
            currencyCode = dto.currencyCode,
            transactionDate = dto.transactionDate,
            postingDate = dto.postingDate,
            description = dto.description,
            merchantName = dto.merchantName,
            referenceNumber = dto.referenceNumber,
            statusId = dto.statusId,
            isRecurring = dto.isRecurring,
            parentTransactionId = dto.parentTransactionId,
            transferAccountId = dto.transferAccountId,
            location = dto.location,
            notes = dto.notes,
            tags = dto.tags?.let { objectMapper.writeValueAsString(it) },
            attachments = dto.attachments?.let { objectMapper.writeValueAsString(it) }
        )

        val savedTransaction = transactionRepository.save(transaction)
        return toResponseDTO(savedTransaction)
    }

    @Transactional(readOnly = true)
    fun getTransactionById(id: Long): TransactionResponseDTO {
        val transaction = transactionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Transaction not found with id: $id") }
        return toResponseDTO(transaction)
    }

    @Transactional(readOnly = true)
    fun getTransactionsByUserId(userId: Long): List<TransactionResponseDTO> {
        return transactionRepository.findByUserId(userId).map { toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun getTransactionsByAccountId(accountId: Long): List<TransactionResponseDTO> {
        return transactionRepository.findByAccountId(accountId).map { toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun getAllTransactions(): List<TransactionResponseDTO> {
        return transactionRepository.findAll().map { toResponseDTO(it) }
    }

    fun updateTransaction(id: Long, dto: TransactionUpdateDTO): TransactionResponseDTO {
        val transaction = transactionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Transaction not found with id: $id") }

        val updatedTransaction = transaction.copy(
            categoryId = dto.categoryId ?: transaction.categoryId,
            transactionType = dto.transactionType ?: transaction.transactionType,
            amount = dto.amount ?: transaction.amount,
            currencyCode = dto.currencyCode ?: transaction.currencyCode,
            transactionDate = dto.transactionDate ?: transaction.transactionDate,
            postingDate = dto.postingDate ?: transaction.postingDate,
            description = dto.description ?: transaction.description,
            merchantName = dto.merchantName ?: transaction.merchantName,
            referenceNumber = dto.referenceNumber ?: transaction.referenceNumber,
            statusId = dto.statusId ?: transaction.statusId,
            isRecurring = dto.isRecurring ?: transaction.isRecurring,
            location = dto.location ?: transaction.location,
            notes = dto.notes ?: transaction.notes,
            tags = dto.tags?.let { objectMapper.writeValueAsString(it) } ?: transaction.tags,
            attachments = dto.attachments?.let { objectMapper.writeValueAsString(it) } ?: transaction.attachments,
            isDeleted = dto.isDeleted ?: transaction.isDeleted,
            updatedAt = LocalDateTime.now()
        )

        val savedTransaction = transactionRepository.save(updatedTransaction)
        return toResponseDTO(savedTransaction)
    }

    fun deleteTransaction(id: Long) {
        val transaction = transactionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Transaction not found with id: $id") }
        transactionRepository.delete(transaction)
    }

    private fun toResponseDTO(transaction: Transaction): TransactionResponseDTO {
        return TransactionResponseDTO(
            id = transaction.id,
            userId = transaction.userId,
            accountId = transaction.accountId,
            categoryId = transaction.categoryId,
            transactionType = transaction.transactionType,
            amount = transaction.amount,
            currencyCode = transaction.currencyCode,
            transactionDate = transaction.transactionDate,
            postingDate = transaction.postingDate,
            description = transaction.description,
            merchantName = transaction.merchantName,
            referenceNumber = transaction.referenceNumber,
            statusId = transaction.statusId,
            isRecurring = transaction.isRecurring,
            parentTransactionId = transaction.parentTransactionId,
            transferAccountId = transaction.transferAccountId,
            location = transaction.location,
            notes = transaction.notes,
            tags = transaction.tags?.let { objectMapper.readValue(it, Array<String>::class.java).toList() },
            attachments = transaction.attachments?.let { objectMapper.readValue(it, Array<String>::class.java).toList() },
            isDeleted = transaction.isDeleted,
            createdAt = transaction.createdAt,
            updatedAt = transaction.updatedAt
        )
    }
}

