package com.syncop_api.demo.controller

import com.syncop_api.demo.common.annotation.CurrentUser
import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.goal.GoalCreateDTO
import com.syncop_api.demo.dto.goal.GoalResponseDTO
import com.syncop_api.demo.dto.goal.GoalUpdateDTO
import com.syncop_api.demo.security.CustomUserPrincipal
import com.syncop_api.demo.service.GoalService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/goals")
class GoalController(
    private val goalService: GoalService
) {

    @PostMapping
    fun createGoal(
        @Valid @RequestBody dto: GoalCreateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<GoalResponseDTO>> {
        val goal = goalService.createGoal(currentUser.getId(), dto)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(goal, "Goal created successfully"))
    }

    @GetMapping("/{id}")
    fun getGoalById(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<GoalResponseDTO>> {
        val goal = goalService.getGoalById(id)
        if (goal.userId != currentUser.getId()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error("You can only access your own goals"))
        }
        return ResponseEntity.ok(ApiResponse.success(goal))
    }

    @GetMapping
    fun getGoals(
        @RequestParam(required = false, defaultValue = "false") activeOnly: Boolean,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<List<GoalResponseDTO>>> {
        val goals = goalService.getGoalsByUserId(currentUser.getId(), activeOnly)
        return ResponseEntity.ok(ApiResponse.success(goals))
    }

    @PutMapping("/{id}")
    fun updateGoal(
        @PathVariable id: Long,
        @Valid @RequestBody dto: GoalUpdateDTO,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<GoalResponseDTO>> {
        val goal = goalService.updateGoal(id, currentUser.getId(), dto)
        return ResponseEntity.ok(ApiResponse.success(goal, "Goal updated successfully"))
    }

    @DeleteMapping("/{id}")
    fun deleteGoal(
        @PathVariable id: Long,
        @CurrentUser currentUser: CustomUserPrincipal
    ): ResponseEntity<ApiResponse<Unit>> {
        goalService.deleteGoal(id, currentUser.getId())
        return ResponseEntity.ok(ApiResponse.success(Unit, "Goal deleted successfully"))
    }
}

