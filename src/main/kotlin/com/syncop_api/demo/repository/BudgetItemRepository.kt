package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.BudgetItem
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BudgetItemRepository : JpaRepository<BudgetItem, Long> {
    fun findByBudgetId(budgetId: Long): List<BudgetItem>
    fun findByCategoryId(categoryId: Long): List<BudgetItem>
    fun findByBudgetIdAndCategoryId(budgetId: Long, categoryId: Long): BudgetItem?
}

