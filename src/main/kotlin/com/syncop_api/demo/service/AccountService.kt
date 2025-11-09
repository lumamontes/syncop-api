package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.account.AccountCreateDTO
import com.syncop_api.demo.dto.account.AccountResponseDTO
import com.syncop_api.demo.dto.account.AccountUpdateDTO
import com.syncop_api.demo.entity.Account
import com.syncop_api.demo.repository.AccountRepository
import com.syncop_api.demo.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class AccountService(
    private val accountRepository: AccountRepository,
    private val userRepository: UserRepository
) {

    fun createAccount(dto: AccountCreateDTO): AccountResponseDTO {
        // Verify user exists
        if (!userRepository.existsById(dto.userId)) {
            throw ResourceNotFoundException("User not found with id: ${dto.userId}")
        }

        val account = Account(
            userId = dto.userId,
            institutionId = dto.institutionId,
            accountTypeId = dto.accountTypeId,
            accountNumber = dto.accountNumber,
            accountName = dto.accountName,
            currencyCode = dto.currencyCode,
            currentBalance = dto.currentBalance,
            availableBalance = dto.availableBalance,
            creditLimit = dto.creditLimit,
            interestRate = dto.interestRate,
            openingDate = dto.openingDate,
            closingDate = dto.closingDate,
            isDefault = dto.isDefault,
            syncEnabled = dto.syncEnabled,
            notes = dto.notes
        )

        val savedAccount = accountRepository.save(account)
        return toResponseDTO(savedAccount)
    }

    @Transactional(readOnly = true)
    fun getAccountById(id: Long): AccountResponseDTO {
        val account = accountRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Account not found with id: $id") }
        return toResponseDTO(account)
    }

    @Transactional(readOnly = true)
    fun getAccountsByUserId(userId: Long): List<AccountResponseDTO> {
        return accountRepository.findByUserId(userId).map { toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun getAllAccounts(): List<AccountResponseDTO> {
        return accountRepository.findAll().map { toResponseDTO(it) }
    }

    fun updateAccount(id: Long, dto: AccountUpdateDTO): AccountResponseDTO {
        val account = accountRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Account not found with id: $id") }

        val updatedAccount = account.copy(
            accountName = dto.accountName ?: account.accountName,
            currencyCode = dto.currencyCode ?: account.currencyCode,
            currentBalance = dto.currentBalance ?: account.currentBalance,
            availableBalance = dto.availableBalance ?: account.availableBalance,
            creditLimit = dto.creditLimit ?: account.creditLimit,
            interestRate = dto.interestRate ?: account.interestRate,
            openingDate = dto.openingDate ?: account.openingDate,
            closingDate = dto.closingDate ?: account.closingDate,
            isActive = dto.isActive ?: account.isActive,
            isDefault = dto.isDefault ?: account.isDefault,
            syncEnabled = dto.syncEnabled ?: account.syncEnabled,
            notes = dto.notes ?: account.notes,
            updatedAt = LocalDateTime.now()
        )

        val savedAccount = accountRepository.save(updatedAccount)
        return toResponseDTO(savedAccount)
    }

    fun deleteAccount(id: Long) {
        val account = accountRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Account not found with id: $id") }
        accountRepository.delete(account)
    }

    private fun toResponseDTO(account: Account): AccountResponseDTO {
        return AccountResponseDTO(
            id = account.id,
            userId = account.userId,
            institutionId = account.institutionId,
            accountTypeId = account.accountTypeId,
            accountNumber = account.accountNumber,
            accountName = account.accountName,
            currencyCode = account.currencyCode,
            currentBalance = account.currentBalance,
            availableBalance = account.availableBalance,
            creditLimit = account.creditLimit,
            interestRate = account.interestRate,
            openingDate = account.openingDate,
            closingDate = account.closingDate,
            isActive = account.isActive,
            isDefault = account.isDefault,
            syncEnabled = account.syncEnabled,
            lastSyncAt = account.lastSyncAt,
            notes = account.notes,
            createdAt = account.createdAt,
            updatedAt = account.updatedAt
        )
    }
}

