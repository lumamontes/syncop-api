package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Category
import com.syncop_api.demo.entity.CategoryType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoryRepository : JpaRepository<Category, Long> {
    fun findByUserId(userId: Long?): List<Category> // NULL for system categories
    fun findByUserIdAndIsActive(userId: Long?, isActive: Boolean): List<Category>
    fun findByCategoryType(categoryType: CategoryType): List<Category>
    fun findByParentCategoryId(parentCategoryId: Long?): List<Category>
    fun findByIsSystem(isSystem: Boolean): List<Category>
}

