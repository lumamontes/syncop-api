package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.goalcontribution.GoalContributionCreateDTO
import com.syncop_api.demo.dto.goalcontribution.GoalContributionResponseDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.GoalContributionService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/goals/{goalId}/contributions")
class GoalContributionController(
    private val goalContributionService: GoalContributionService
) {

    @PostMapping
    fun createContribution(
        @PathVariable goalId: Long,
        @Valid @RequestBody dto: GoalContributionCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<GoalContributionResponseDTO>> {
        val contribution = goalContributionService.createContribution(goalId, currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(contribution, "Contribution added successfully"))
    }

    @GetMapping
    fun getContributions(
        @PathVariable goalId: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<GoalContributionResponseDTO>>> {
        val contributions = goalContributionService.getContributionsByGoalId(goalId)
        return ResponseEntity.ok(ApiResponse.success(contributions))
    }

    @GetMapping("/{id}")
    fun getContributionById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<GoalContributionResponseDTO>> {
        val contribution = goalContributionService.getContributionById(id)
        return ResponseEntity.ok(ApiResponse.success(contribution))
    }

    @DeleteMapping("/{id}")
    fun deleteContribution(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        goalContributionService.deleteContribution(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Contribution deleted successfully"))
    }
}

