package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Goal
import com.syncop_api.demo.entity.GoalType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface GoalRepository : JpaRepository<Goal, Long> {
    fun findByUserId(userId: Long): List<Goal>
    fun findByUserIdAndIsActive(userId: Long, isActive: Boolean): List<Goal>
    fun findByGoalType(goalType: GoalType): List<Goal>
    fun findByIsAchieved(isAchieved: Boolean): List<Goal>
}

