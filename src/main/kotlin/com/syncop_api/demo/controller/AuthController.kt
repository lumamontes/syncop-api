package com.syncop_api.demo.controller

import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.auth.LoginRequestDTO
import com.syncop_api.demo.dto.auth.LoginResponseDTO
import com.syncop_api.demo.service.AuthenticationService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authenticationService: AuthenticationService
) {

    @PostMapping("/login")
    fun login(@Valid @RequestBody loginRequest: LoginRequestDTO): ResponseEntity<ApiResponse<LoginResponseDTO>> {
        val response = authenticationService.login(loginRequest)
        return ResponseEntity.ok(ApiResponse.success(response, "Login successful"))
    }
}

