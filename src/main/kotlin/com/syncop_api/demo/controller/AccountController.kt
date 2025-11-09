package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.account.AccountCreateDTO
import com.syncop_api.demo.dto.account.AccountResponseDTO
import com.syncop_api.demo.dto.account.AccountUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.AccountService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/accounts")
class AccountController(
    private val accountService: AccountService
) {

    @PostMapping
    fun createAccount(
        @Valid @RequestBody dto: AccountCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<AccountResponseDTO>> {
        // Ensure user can only create accounts for themselves
        val accountDto = dto.copy(userId = currentUser.getId())
        val account = accountService.createAccount(accountDto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(account, "Account created successfully"))
    }

    @GetMapping("/{id}")
    fun getAccountById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<AccountResponseDTO>> {
        val account = accountService.getAccountById(id)
        // Ensure user can only access their own accounts
        if (account.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only access your own accounts"))
        }
        return ResponseEntity.ok(ApiResponse.success(account))
    }

    @GetMapping
    fun getAllAccounts(
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<AccountResponseDTO>>> {
        // Users can only see their own accounts
        val accounts = accountService.getAccountsByUserId(currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(accounts))
    }

    @PutMapping("/{id}")
    fun updateAccount(
        @PathVariable id: Long,
        @Valid @RequestBody dto: AccountUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<AccountResponseDTO>> {
        val account = accountService.getAccountById(id)
        // Ensure user can only update their own accounts
        if (account.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only update your own accounts"))
        }
        val updatedAccount = accountService.updateAccount(id, dto)
        return ResponseEntity.ok(ApiResponse.success(updatedAccount, "Account updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteAccount(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        val account = accountService.getAccountById(id)
        // Ensure user can only delete their own accounts
        if (account.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only delete your own accounts"))
        }
        accountService.deleteAccount(id)
        return ResponseEntity.ok(ApiResponse.success(Unit, "Account deleted successfully"))
    }
}

