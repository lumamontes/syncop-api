package com.syncop_api.demo.dto.auth

data class LoginResponseDTO(
    val token: String,
    val type: String = "Bearer",
    val userId: Long,
    val username: String,
    val email: String
)

