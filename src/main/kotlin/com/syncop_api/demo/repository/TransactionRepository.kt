package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Transaction
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface TransactionRepository : JpaRepository<Transaction, Long> {
    fun findByUserId(userId: Long): List<Transaction>
    fun findByAccountId(accountId: Long): List<Transaction>
    fun findByUserIdAndTransactionDateBetween(
        userId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    ): List<Transaction>
    fun findByAccountIdAndTransactionDateBetween(
        accountId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    ): List<Transaction>
    fun findByCategoryId(categoryId: Long): List<Transaction>
    fun findByIsDeleted(isDeleted: Boolean): List<Transaction>
}

