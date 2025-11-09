package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "institutions")
data class Institution(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "institution_code", length = 50, unique = true)
    val institutionCode: String? = null,

    @Column(nullable = false, length = 255)
    val name: String,

    @Column(name = "country_code", length = 2)
    val countryCode: String? = null,

    @Column(length = 255)
    val website: String? = null,

    @Column(name = "logo_url", length = 500)
    val logoUrl: String? = null,

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

