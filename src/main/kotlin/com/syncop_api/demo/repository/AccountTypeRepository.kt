package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.AccountType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AccountTypeRepository : JpaRepository<AccountType, Int> {
    fun findByIsActive(isActive: Boolean): List<AccountType>
    fun findByTypeCode(typeCode: String): AccountType?
}

