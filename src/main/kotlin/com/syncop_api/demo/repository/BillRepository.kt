package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Bill
import com.syncop_api.demo.entity.BillStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface BillRepository : JpaRepository<Bill, Long> {
    fun findByUserId(userId: Long): List<Bill>
    fun findByUserIdAndStatus(userId: Long, status: BillStatus): List<Bill>
    fun findByDueDateBetween(startDate: LocalDate, endDate: LocalDate): List<Bill>
    fun findByDueDateLessThanAndStatus(date: LocalDate, status: BillStatus): List<Bill>
}

