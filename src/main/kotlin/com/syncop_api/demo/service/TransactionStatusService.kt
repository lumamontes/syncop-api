package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.transactionstatus.TransactionStatusResponseDTO
import com.syncop_api.demo.entity.TransactionStatus
import com.syncop_api.demo.repository.TransactionStatusRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class TransactionStatusService(
    private val transactionStatusRepository: TransactionStatusRepository
) {

    fun getAllTransactionStatuses(): List<TransactionStatusResponseDTO> {
        return transactionStatusRepository.findAll().map { toResponseDTO(it) }
    }

    fun getTransactionStatusById(id: Int): TransactionStatusResponseDTO {
        val status = transactionStatusRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Transaction status not found with id: $id") }
        return toResponseDTO(status)
    }

    fun getTransactionStatusByCode(statusCode: String): TransactionStatusResponseDTO {
        val status = transactionStatusRepository.findByStatusCode(statusCode)
            ?: throw ResourceNotFoundException("Transaction status not found with code: $statusCode")
        return toResponseDTO(status)
    }

    private fun toResponseDTO(status: TransactionStatus): TransactionStatusResponseDTO {
        return TransactionStatusResponseDTO(
            id = status.id,
            statusCode = status.statusCode,
            statusName = status.statusName,
            description = status.description
        )
    }
}

