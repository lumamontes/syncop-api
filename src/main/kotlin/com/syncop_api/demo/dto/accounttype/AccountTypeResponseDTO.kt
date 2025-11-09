package com.syncop_api.demo.dto.accounttype

import java.time.LocalDateTime

data class AccountTypeResponseDTO(
    val id: Int,
    val typeCode: String,
    val typeName: String,
    val category: String, // ASSET, LIABILITY, EQUITY
    val description: String?,
    val isActive: Boolean,
    val createdAt: LocalDateTime
)

