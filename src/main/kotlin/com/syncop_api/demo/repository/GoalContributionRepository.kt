package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.GoalContribution
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface GoalContributionRepository : JpaRepository<GoalContribution, Long> {
    fun findByGoalId(goalId: Long): List<GoalContribution>
    fun findByGoalIdAndContributionDateBetween(
        goalId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    ): List<GoalContribution>
}

