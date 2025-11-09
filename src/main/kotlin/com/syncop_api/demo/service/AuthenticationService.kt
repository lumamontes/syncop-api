package com.syncop_api.demo.service

import com.syncop_api.demo.dto.auth.LoginRequestDTO
import com.syncop_api.demo.dto.auth.LoginResponseDTO
import com.syncop_api.demo.repository.UserRepository
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.security.JwtTokenProvider
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class AuthenticationService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider
) {

    fun login(loginRequest: LoginRequestDTO): LoginResponseDTO {
        // Try to find user by username or email
        val user = userRepository.findByUsername(loginRequest.username)
            .orElseGet {
                userRepository.findByEmail(loginRequest.username)
                    .orElseThrow { BadCredentialsException("Invalid username or password") }
            }

        if (!user.isActive) {
            throw BadCredentialsException("Account is disabled")
        }

        if (!passwordEncoder.matches(loginRequest.password, user.passwordHash)) {
            throw BadCredentialsException("Invalid username or password")
        }

        // Update last login
        val updatedUser = user.copy(
            lastLoginAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        userRepository.save(updatedUser)

        // Generate JWT token
        val token = jwtTokenProvider.generateToken(user.username, user.id)

        return LoginResponseDTO(
            token = token,
            userId = user.id,
            username = user.username,
            email = user.email
        )
    }
}

