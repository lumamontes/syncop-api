package com.syncop_api.demo.dto.category

import com.syncop_api.demo.entity.CategoryType
import java.time.LocalDateTime

data class CategoryResponseDTO(
    val id: Long,
    val userId: Long?,
    val parentCategoryId: Long?,
    val categoryName: String,
    val categoryType: CategoryType,
    val icon: String?,
    val color: String?,
    val isSystem: Boolean,
    val isActive: Boolean,
    val displayOrder: Int,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

