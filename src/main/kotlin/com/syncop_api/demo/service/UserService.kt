package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.user.UserCreateDTO
import com.syncop_api.demo.dto.user.UserResponseDTO
import com.syncop_api.demo.dto.user.UserUpdateDTO
import com.syncop_api.demo.entity.User
import com.syncop_api.demo.repository.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {

    fun createUser(dto: UserCreateDTO): UserResponseDTO {
        if (userRepository.existsByEmail(dto.email)) {
            throw IllegalArgumentException("Email already exists")
        }
        if (userRepository.existsByUsername(dto.username)) {
            throw IllegalArgumentException("Username already exists")
        }

        val user = User(
            email = dto.email,
            username = dto.username,
            passwordHash = passwordEncoder.encode(dto.password),
            firstName = dto.firstName,
            lastName = dto.lastName,
            phone = dto.phone,
            currencyCode = dto.currencyCode,
            timezone = dto.timezone,
            locale = dto.locale
        )

        val savedUser = userRepository.save(user)
        return toResponseDTO(savedUser)
    }

    @Transactional(readOnly = true)
    fun getUserById(id: Long): UserResponseDTO {
        val user = userRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("User not found with id: $id") }
        return toResponseDTO(user)
    }

    @Transactional(readOnly = true)
    fun getAllUsers(): List<UserResponseDTO> {
        return userRepository.findAll().map { toResponseDTO(it) }
    }

    fun updateUser(id: Long, dto: UserUpdateDTO): UserResponseDTO {
        val user = userRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("User not found with id: $id") }

        val updatedUser = user.copy(
            email = dto.email ?: user.email,
            username = dto.username ?: user.username,
            firstName = dto.firstName ?: user.firstName,
            lastName = dto.lastName ?: user.lastName,
            phone = dto.phone ?: user.phone,
            currencyCode = dto.currencyCode ?: user.currencyCode,
            timezone = dto.timezone ?: user.timezone,
            locale = dto.locale ?: user.locale,
            isActive = dto.isActive ?: user.isActive,
            updatedAt = LocalDateTime.now()
        )

        val savedUser = userRepository.save(updatedUser)
        return toResponseDTO(savedUser)
    }

    fun deleteUser(id: Long) {
        val user = userRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("User not found with id: $id") }
        userRepository.delete(user)
    }

    private fun toResponseDTO(user: User): UserResponseDTO {
        return UserResponseDTO(
            id = user.id,
            email = user.email,
            username = user.username,
            firstName = user.firstName,
            lastName = user.lastName,
            phone = user.phone,
            currencyCode = user.currencyCode,
            timezone = user.timezone,
            locale = user.locale,
            isActive = user.isActive,
            emailVerified = user.emailVerified,
            twoFactorEnabled = user.twoFactorEnabled,
            createdAt = user.createdAt,
            updatedAt = user.updatedAt,
            lastLoginAt = user.lastLoginAt
        )
    }
}

