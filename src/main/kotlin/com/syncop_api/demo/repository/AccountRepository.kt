package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Account
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AccountRepository : JpaRepository<Account, Long> {
    fun findByUserId(userId: Long): List<Account>
    fun findByUserIdAndIsActive(userId: Long, isActive: Boolean): List<Account>
    fun findByAccountTypeId(accountTypeId: Int): List<Account>
}

