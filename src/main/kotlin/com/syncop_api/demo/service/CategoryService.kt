package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.category.CategoryCreateDTO
import com.syncop_api.demo.dto.category.CategoryResponseDTO
import com.syncop_api.demo.dto.category.CategoryUpdateDTO
import com.syncop_api.demo.entity.Category
import com.syncop_api.demo.repository.CategoryRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class CategoryService(
    private val categoryRepository: CategoryRepository
) {

    fun createCategory(userId: Long, dto: CategoryCreateDTO): CategoryResponseDTO {
        // Verify parent category exists if provided
        if (dto.parentCategoryId != null) {
            categoryRepository.findById(dto.parentCategoryId)
                .orElseThrow { ResourceNotFoundException("Parent category not found with id: ${dto.parentCategoryId}") }
        }

        val category = Category(
            userId = userId,
            parentCategoryId = dto.parentCategoryId,
            categoryName = dto.categoryName,
            categoryType = dto.categoryType,
            icon = dto.icon,
            color = dto.color,
            isSystem = false,
            displayOrder = dto.displayOrder
        )

        val savedCategory = categoryRepository.save(category)
        return toResponseDTO(savedCategory)
    }

    @Transactional(readOnly = true)
    fun getCategoryById(id: Long): CategoryResponseDTO {
        val category = categoryRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Category not found with id: $id") }
        return toResponseDTO(category)
    }

    @Transactional(readOnly = true)
    fun getCategoriesByUserId(userId: Long): List<CategoryResponseDTO> {
        // Get both user categories and system categories
        val userCategories = categoryRepository.findByUserIdAndIsActive(userId, true)
        val systemCategories = categoryRepository.findByUserIdAndIsActive(null, true)
        return (userCategories + systemCategories).map { toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun getSystemCategories(): List<CategoryResponseDTO> {
        return categoryRepository.findByIsSystem(true).map { toResponseDTO(it) }
    }

    @Transactional(readOnly = true)
    fun getCategoriesByType(categoryType: com.syncop_api.demo.entity.CategoryType): List<CategoryResponseDTO> {
        return categoryRepository.findByCategoryType(categoryType).map { toResponseDTO(it) }
    }

    fun updateCategory(id: Long, userId: Long, dto: CategoryUpdateDTO): CategoryResponseDTO {
        val category = categoryRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Category not found with id: $id") }

        // Users can only update their own categories, not system categories
        if (category.isSystem) {
            throw IllegalArgumentException("Cannot update system categories")
        }
        if (category.userId != userId) {
            throw IllegalArgumentException("You can only update your own categories")
        }

        val updatedCategory = category.copy(
            categoryName = dto.categoryName ?: category.categoryName,
            categoryType = dto.categoryType ?: category.categoryType,
            icon = dto.icon ?: category.icon,
            color = dto.color ?: category.color,
            isActive = dto.isActive ?: category.isActive,
            displayOrder = dto.displayOrder ?: category.displayOrder,
            updatedAt = LocalDateTime.now()
        )

        val savedCategory = categoryRepository.save(updatedCategory)
        return toResponseDTO(savedCategory)
    }

    fun deleteCategory(id: Long, userId: Long) {
        val category = categoryRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Category not found with id: $id") }

        if (category.isSystem) {
            throw IllegalArgumentException("Cannot delete system categories")
        }
        if (category.userId != userId) {
            throw IllegalArgumentException("You can only delete your own categories")
        }

        categoryRepository.delete(category)
    }

    private fun toResponseDTO(category: Category): CategoryResponseDTO {
        return CategoryResponseDTO(
            id = category.id,
            userId = category.userId,
            parentCategoryId = category.parentCategoryId,
            categoryName = category.categoryName,
            categoryType = category.categoryType,
            icon = category.icon,
            color = category.color,
            isSystem = category.isSystem,
            isActive = category.isActive,
            displayOrder = category.displayOrder,
            createdAt = category.createdAt,
            updatedAt = category.updatedAt
        )
    }
}

