package com.syncop_api.demo.dto.user

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Size

data class UserUpdateDTO(
    @field:Email(message = "Email must be valid")
    val email: String? = null,

    @field:Size(min = 3, max = 100, message = "Username must be between 3 and 100 characters")
    val username: String? = null,

    val firstName: String? = null,
    val lastName: String? = null,
    val phone: String? = null,
    val currencyCode: String? = null,
    val timezone: String? = null,
    val locale: String? = null,
    val isActive: Boolean? = null
)

