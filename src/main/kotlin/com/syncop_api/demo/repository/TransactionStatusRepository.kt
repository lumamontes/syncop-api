package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.TransactionStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TransactionStatusRepository : JpaRepository<TransactionStatus, Int> {
    fun findByStatusCode(statusCode: String): TransactionStatus?
}

