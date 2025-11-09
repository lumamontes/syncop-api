package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "account_types")
data class AccountType(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,

    @Column(name = "type_code", nullable = false, unique = true, length = 50)
    val typeCode: String,

    @Column(name = "type_name", nullable = false, length = 100)
    val typeName: String,

    @Column(nullable = false, length = 50)
    val category: String, // ASSET, LIABILITY, EQUITY

    val description: String? = null,

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now()
)

