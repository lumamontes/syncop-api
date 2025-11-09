package com.syncop_api.demo.controller

import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.accounttype.AccountTypeResponseDTO
import com.syncop_api.demo.service.AccountTypeService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/account-types")
class AccountTypeController(
    private val accountTypeService: AccountTypeService
) {

    @GetMapping
    fun getAllAccountTypes(
        @RequestParam(required = false, defaultValue = "false") activeOnly: Boolean
    ): ResponseEntity<ApiResponse<List<AccountTypeResponseDTO>>> {
        val accountTypes = if (activeOnly) {
            accountTypeService.getActiveAccountTypes()
        } else {
            accountTypeService.getAllAccountTypes()
        }
        return ResponseEntity.ok(ApiResponse.success(accountTypes))
    }

    @GetMapping("/{id}")
    fun getAccountTypeById(@PathVariable id: Int): ResponseEntity<ApiResponse<AccountTypeResponseDTO>> {
        val accountType = accountTypeService.getAccountTypeById(id)
        return ResponseEntity.ok(ApiResponse.success(accountType))
    }

    @GetMapping("/code/{typeCode}")
    fun getAccountTypeByCode(@PathVariable typeCode: String): ResponseEntity<ApiResponse<AccountTypeResponseDTO>> {
        val accountType = accountTypeService.getAccountTypeByCode(typeCode)
        return ResponseEntity.ok(ApiResponse.success(accountType))
    }
}

