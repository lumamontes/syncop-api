package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.user.UserCreateDTO
import com.syncop_api.demo.dto.user.UserResponseDTO
import com.syncop_api.demo.dto.user.UserUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userService: UserService
) {

    @PostMapping
    fun createUser(@Valid @RequestBody dto: UserCreateDTO): ResponseEntity<ApiResponse<UserResponseDTO>> {
        val user = userService.createUser(dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(user, "User created successfully"))
    }

    @GetMapping("/{id}")
    fun getUserById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<UserResponseDTO>> {
        // Users can only view their own profile unless they're admin (future enhancement)
        if (currentUser.getId() != id) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only view your own profile"))
        }
        val user = userService.getUserById(id)
        return ResponseEntity.ok(ApiResponse.success(user))
    }

    @GetMapping("/me")
    fun getCurrentUser(@CurrentUser currentUser: CustomUserPrincipal): ResponseEntity<ApiResponse<UserResponseDTO>> {
        val user = userService.getUserById(currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(user))
    }

    @GetMapping
    fun getAllUsers(@CurrentUser currentUser: CustomUserPrincipal): ResponseEntity<ApiResponse<List<UserResponseDTO>>> {
        // For now, only return current user. In future, add admin role check
        val users = listOf(userService.getUserById(currentUser.getId()))
        return ResponseEntity.ok(ApiResponse.success(users))
    }

    @PutMapping("/{id}")
    fun updateUser(
        @PathVariable id: Long,
        @Valid @RequestBody dto: UserUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<UserResponseDTO>> {
        // Users can only update their own profile
        if (currentUser.getId() != id) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only update your own profile"))
        }
        val user = userService.updateUser(id, dto)
        return ResponseEntity.ok(ApiResponse.success(user, "User updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteUser(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        // Users can only delete their own account
        if (currentUser.getId() != id) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only delete your own account"))
        }
        userService.deleteUser(id)
        return ResponseEntity.ok(ApiResponse.success(Unit, "User deleted successfully"))
    }
}

