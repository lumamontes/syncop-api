package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.category.CategoryCreateDTO
import com.syncop_api.demo.dto.category.CategoryResponseDTO
import com.syncop_api.demo.dto.category.CategoryUpdateDTO
import com.syncop_api.demo.entity.CategoryType
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.CategoryService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/categories")
class CategoryController(
    private val categoryService: CategoryService
) {

    @PostMapping
    fun createCategory(
        @Valid @RequestBody dto: CategoryCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<CategoryResponseDTO>> {
        val category = categoryService.createCategory(currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(category, "Category created successfully"))
    }

    @GetMapping("/{id}")
    fun getCategoryById(@PathVariable id: Long): ResponseEntity<ApiResponse<CategoryResponseDTO>> {
        val category = categoryService.getCategoryById(id)
        return ResponseEntity.ok(ApiResponse.success(category))
    }

    @GetMapping
    fun getCategories(
        @RequestParam(required = false) type: CategoryType?,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<CategoryResponseDTO>>> {
        val categories = if (type != null) {
            categoryService.getCategoriesByType(type)
        } else {
            categoryService.getCategoriesByUserId(currentUser.getId())
        }
        return ResponseEntity.ok(ApiResponse.success(categories))
    }

    @GetMapping("/system")
    fun getSystemCategories(): ResponseEntity<ApiResponse<List<CategoryResponseDTO>>> {
        val categories = categoryService.getSystemCategories()
        return ResponseEntity.ok(ApiResponse.success(categories))
    }

    @PutMapping("/{id}")
    fun updateCategory(
        @PathVariable id: Long,
        @Valid @RequestBody dto: CategoryUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<CategoryResponseDTO>> {
        val category = categoryService.updateCategory(id, currentUser.getId(), dto)
        return ResponseEntity.ok(ApiResponse.success(category, "Category updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteCategory(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        categoryService.deleteCategory(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Category deleted successfully"))
    }
}

