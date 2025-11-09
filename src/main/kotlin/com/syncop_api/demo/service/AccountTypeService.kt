package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.accounttype.AccountTypeResponseDTO
import com.syncop_api.demo.entity.AccountType
import com.syncop_api.demo.repository.AccountTypeRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class AccountTypeService(
    private val accountTypeRepository: AccountTypeRepository
) {

    fun getAllAccountTypes(): List<AccountTypeResponseDTO> {
        return accountTypeRepository.findAll().map { toResponseDTO(it) }
    }

    fun getActiveAccountTypes(): List<AccountTypeResponseDTO> {
        return accountTypeRepository.findByIsActive(true).map { toResponseDTO(it) }
    }

    fun getAccountTypeById(id: Int): AccountTypeResponseDTO {
        val accountType = accountTypeRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Account type not found with id: $id") }
        return toResponseDTO(accountType)
    }

    fun getAccountTypeByCode(typeCode: String): AccountTypeResponseDTO {
        val accountType = accountTypeRepository.findByTypeCode(typeCode)
            ?: throw ResourceNotFoundException("Account type not found with code: $typeCode")
        return toResponseDTO(accountType)
    }

    private fun toResponseDTO(accountType: AccountType): AccountTypeResponseDTO {
        return AccountTypeResponseDTO(
            id = accountType.id,
            typeCode = accountType.typeCode,
            typeName = accountType.typeName,
            category = accountType.category,
            description = accountType.description,
            isActive = accountType.isActive,
            createdAt = accountType.createdAt
        )
    }
}

