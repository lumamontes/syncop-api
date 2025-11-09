package com.syncop_api.demo.repository

import com.syncop_api.demo.entity.Institution
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface InstitutionRepository : JpaRepository<Institution, Long> {
    fun findByIsActive(isActive: Boolean): List<Institution>
    fun findByInstitutionCode(institutionCode: String): Institution?
    fun findByCountryCode(countryCode: String): List<Institution>
}

