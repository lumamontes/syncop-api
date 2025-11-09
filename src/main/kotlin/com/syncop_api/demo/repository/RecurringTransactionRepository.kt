package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.RecurringTransaction
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface RecurringTransactionRepository : JpaRepository<RecurringTransaction, Long> {
    fun findByUserId(userId: Long): List<RecurringTransaction>
    fun findByUserIdAndIsActive(userId: Long, isActive: Boolean): List<RecurringTransaction>
    fun findByNextDueDateLessThanEqualAndIsActive(date: LocalDate, isActive: Boolean): List<RecurringTransaction>
}

