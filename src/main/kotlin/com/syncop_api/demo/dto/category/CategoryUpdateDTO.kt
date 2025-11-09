package com.syncop_api.demo.dto.category

import com.syncop_api.demo.entity.CategoryType

data class CategoryUpdateDTO(
    val categoryName: String? = null,
    val categoryType: CategoryType? = null,
    val icon: String? = null,
    val color: String? = null,
    val isActive: Boolean? = null,
    val displayOrder: Int? = null
)

