package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.bill.BillCreateDTO
import com.syncop_api.demo.dto.bill.BillResponseDTO
import com.syncop_api.demo.dto.bill.BillUpdateDTO
import com.syncop_api.demo.entity.Bill
import com.syncop_api.demo.entity.BillStatus
import com.syncop_api.demo.repository.BillRepository
import com.syncop_api.demo.repository.RecurringTransactionRepository
import com.syncop_api.demo.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.time.LocalDateTime

@Service
@Transactional
class BillService(
    private val billRepository: BillRepository,
    private val userRepository: UserRepository,
    private val recurringTransactionRepository: RecurringTransactionRepository
) {

    fun createBill(userId: Long, dto: BillCreateDTO): BillResponseDTO {
        if (!userRepository.existsById(userId)) {
            throw ResourceNotFoundException("User not found with id: $userId")
        }

        if (dto.recurringTransactionId != null && !recurringTransactionRepository.existsById(dto.recurringTransactionId)) {
            throw ResourceNotFoundException("Recurring transaction not found with id: ${dto.recurringTransactionId}")
        }

        val bill = Bill(
            userId = userId,
            recurringTransactionId = dto.recurringTransactionId,
            billName = dto.billName,
            payee = dto.payee,
            amountDue = dto.amountDue,
            minimumPayment = dto.minimumPayment,
            dueDate = dto.dueDate,
            status = dto.status,
            notes = dto.notes
        )

        val savedBill = billRepository.save(bill)
        return toResponseDTO(savedBill)
    }

    @Transactional(readOnly = true)
    fun getBillById(id: Long): BillResponseDTO {
        val bill = billRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Bill not found with id: $id") }
        return toResponseDTO(bill)
    }

    @Transactional(readOnly = true)
    fun getBillsByUserId(userId: Long, status: BillStatus? = null): List<BillResponseDTO> {
        val bills = if (status != null) {
            billRepository.findByUserIdAndStatus(userId, status)
        } else {
            billRepository.findByUserId(userId)
        }
        return bills.map { toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun getOverdueBills(userId: Long): List<BillResponseDTO> {
        val today = LocalDate.now()
        val overdueBills = billRepository.findByDueDateLessThanAndStatus(today, BillStatus.PENDING)
        return overdueBills
            .filter { it.userId == userId }
            .map { toResponseDTO(it) }
    }

    fun updateBill(id: Long, userId: Long, dto: BillUpdateDTO): BillResponseDTO {
        val bill = billRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Bill not found with id: $id") }

        if (bill.userId != userId) {
            throw IllegalArgumentException("You can only update your own bills")
        }

        // Auto-update status based on paid date/amount
        val status = when {
            dto.paidDate != null && dto.paidAmount != null -> BillStatus.PAID
            dto.status != null -> dto.status
            bill.dueDate.isBefore(LocalDate.now()) && bill.status == BillStatus.PENDING -> BillStatus.OVERDUE
            else -> bill.status
        }

        val updatedBill = bill.copy(
            billName = dto.billName ?: bill.billName,
            payee = dto.payee ?: bill.payee,
            amountDue = dto.amountDue ?: bill.amountDue,
            minimumPayment = dto.minimumPayment ?: bill.minimumPayment,
            dueDate = dto.dueDate ?: bill.dueDate,
            paidDate = dto.paidDate ?: bill.paidDate,
            paidAmount = dto.paidAmount ?: bill.paidAmount,
            status = status,
            notes = dto.notes ?: bill.notes,
            updatedAt = LocalDateTime.now()
        )

        val savedBill = billRepository.save(updatedBill)
        return toResponseDTO(savedBill)
    }

    fun deleteBill(id: Long, userId: Long) {
        val bill = billRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Bill not found with id: $id") }

        if (bill.userId != userId) {
            throw IllegalArgumentException("You can only delete your own bills")
        }

        billRepository.delete(bill)
    }

    private fun toResponseDTO(bill: Bill): BillResponseDTO {
        val isOverdue = bill.status == BillStatus.PENDING && bill.dueDate.isBefore(LocalDate.now())
        return BillResponseDTO(
            id = bill.id,
            userId = bill.userId,
            recurringTransactionId = bill.recurringTransactionId,
            billName = bill.billName,
            payee = bill.payee,
            amountDue = bill.amountDue,
            minimumPayment = bill.minimumPayment,
            dueDate = bill.dueDate,
            paidDate = bill.paidDate,
            paidAmount = bill.paidAmount,
            status = bill.status,
            notes = bill.notes,
            createdAt = bill.createdAt,
            updatedAt = bill.updatedAt,
            isOverdue = isOverdue
        )
    }
}

