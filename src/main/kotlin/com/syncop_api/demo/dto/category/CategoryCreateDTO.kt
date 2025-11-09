package com.syncop_api.demo.dto.category

import com.syncop_api.demo.entity.CategoryType
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class CategoryCreateDTO(
    val parentCategoryId: Long? = null,

    @field:NotBlank(message = "Category name is required")
    val categoryName: String,

    @field:NotNull(message = "Category type is required")
    val categoryType: CategoryType,

    val icon: String? = null,
    val color: String? = null,
    val displayOrder: Int = 0
)

