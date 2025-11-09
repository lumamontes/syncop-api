package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "categories")
data class Category(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "user_id")
    val userId: Long? = null, // NULL for system categories

    @Column(name = "parent_category_id")
    val parentCategoryId: Long? = null,

    @Column(name = "category_name", nullable = false, length = 100)
    val categoryName: String,

    @Enumerated(EnumType.STRING)
    @Column(name = "category_type", nullable = false)
    val categoryType: CategoryType,

    @Column(length = 50)
    val icon: String? = null,

    @Column(length = 7)
    val color: String? = null, // Hex color

    @Column(name = "is_system")
    val isSystem: Boolean = false,

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "display_order")
    val displayOrder: Int = 0,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class CategoryType {
    INCOME, EXPENSE, TRANSFER
}

