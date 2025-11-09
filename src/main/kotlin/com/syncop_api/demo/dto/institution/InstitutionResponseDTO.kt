package com.syncop_api.demo.dto.institution

import java.time.LocalDateTime

data class InstitutionResponseDTO(
    val id: Long,
    val institutionCode: String?,
    val name: String,
    val countryCode: String?,
    val website: String?,
    val logoUrl: String?,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

