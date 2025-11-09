package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Budget
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface BudgetRepository : JpaRepository<Budget, Long> {
    fun findByUserId(userId: Long): List<Budget>
    fun findByUserIdAndIsActive(userId: Long, isActive: Boolean): List<Budget>
    fun findByUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
        userId: Long,
        date: LocalDate,
        date2: LocalDate
    ): List<Budget>
}

