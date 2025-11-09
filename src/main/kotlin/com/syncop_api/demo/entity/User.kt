package com.syncop_api.demo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, unique = true, length = 255)
    val email: String,

    @Column(nullable = false, unique = true, length = 100)
    val username: String,

    @Column(name = "password_hash", nullable = false, length = 255)
    val passwordHash: String,

    @Column(name = "first_name", length = 100)
    val firstName: String? = null,

    @Column(name = "last_name", length = 100)
    val lastName: String? = null,

    @Column(length = 20)
    val phone: String? = null,

    @Column(name = "date_of_birth")
    val dateOfBirth: java.time.LocalDate? = null,

    @Column(name = "currency_code", length = 3)
    val currencyCode: String = "USD",

    @Column(length = 50)
    val timezone: String = "UTC",

    @Column(length = 10)
    val locale: String = "en_US",

    @Column(name = "is_active")
    val isActive: Boolean = true,

    @Column(name = "email_verified")
    val emailVerified: Boolean = false,

    @Column(name = "two_factor_enabled")
    val twoFactorEnabled: Boolean = false,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "last_login_at")
    val lastLoginAt: LocalDateTime? = null
) {
    @PreUpdate
    fun onUpdate() {
        // This will be handled by JPA automatically with @Column(updatable = false)
    }
}

