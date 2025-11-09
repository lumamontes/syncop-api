package com.syncop_api.demo.dto.user

import java.time.LocalDateTime

data class UserResponseDTO(
    val id: Long,
    val email: String,
    val username: String,
    val firstName: String?,
    val lastName: String?,
    val phone: String?,
    val currencyCode: String,
    val timezone: String,
    val locale: String,
    val isActive: Boolean,
    val emailVerified: Boolean,
    val twoFactorEnabled: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val lastLoginAt: LocalDateTime?
)

