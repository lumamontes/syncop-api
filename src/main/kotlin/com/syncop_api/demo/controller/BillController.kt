package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.bill.BillCreateDTO
import com.syncop_api.demo.dto.bill.BillResponseDTO
import com.syncop_api.demo.dto.bill.BillUpdateDTO
import com.syncop_api.demo.entity.BillStatus
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.BillService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/bills")
class BillController(
    private val billService: BillService
) {

    @PostMapping
    fun createBill(
        @Valid @RequestBody dto: BillCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BillResponseDTO>> {
        val bill = billService.createBill(currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(bill, "Bill created successfully"))
    }

    @GetMapping("/{id}")
    fun getBillById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BillResponseDTO>> {
        val bill = billService.getBillById(id)
        if (bill.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only access your own bills"))
        }
        return ResponseEntity.ok(ApiResponse.success(bill))
    }

    @GetMapping
    fun getBills(
        @RequestParam(required = false) status: BillStatus?,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<BillResponseDTO>>> {
        val bills = billService.getBillsByUserId(currentUser.getId(), status)
        return ResponseEntity.ok(ApiResponse.success(bills))
    }

    @GetMapping("/overdue")
    fun getOverdueBills(@CurrentUser currentUser: CustomUserPrincipal): ResponseEntity<ApiResponse<List<BillResponseDTO>>> {
        val bills = billService.getOverdueBills(currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(bills))
    }

    @PutMapping("/{id}")
    fun updateBill(
        @PathVariable id: Long,
        @Valid @RequestBody dto: BillUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<BillResponseDTO>> {
        val bill = billService.updateBill(id, currentUser.getId(), dto)
        return ResponseEntity.ok(ApiResponse.success(bill, "Bill updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteBill(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        billService.deleteBill(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Bill deleted successfully"))
    }
}

