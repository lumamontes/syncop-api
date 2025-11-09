package com.syncop_api.demo.service

import com.syncop_api.demo.common.exception.ResourceNotFoundException
import com.syncop_api.demo.dto.institution.InstitutionResponseDTO
import com.syncop_api.demo.entity.Institution
import com.syncop_api.demo.repository.InstitutionRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class InstitutionService(
    private val institutionRepository: InstitutionRepository
) {

    fun getAllInstitutions(): List<InstitutionResponseDTO> {
        return institutionRepository.findAll().map { toResponseDTO(it) }
    }

    fun getActiveInstitutions(): List<InstitutionResponseDTO> {
        return institutionRepository.findByIsActive(true).map { toResponseDTO(it) }
    }

    fun getInstitutionById(id: Long): InstitutionResponseDTO {
        val institution = institutionRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Institution not found with id: $id") }
        return toResponseDTO(institution)
    }

    fun getInstitutionByCode(institutionCode: String): InstitutionResponseDTO {
        val institution = institutionRepository.findByInstitutionCode(institutionCode)
            ?: throw ResourceNotFoundException("Institution not found with code: $institutionCode")
        return toResponseDTO(institution)
    }

    fun getInstitutionsByCountry(countryCode: String): List<InstitutionResponseDTO> {
        return institutionRepository.findByCountryCode(countryCode).map { toResponseDTO(it) }
    }

    private fun toResponseDTO(institution: Institution): InstitutionResponseDTO {
        return InstitutionResponseDTO(
            id = institution.id,
            institutionCode = institution.institutionCode,
            name = institution.name,
            countryCode = institution.countryCode,
            website = institution.website,
            logoUrl = institution.logoUrl,
            isActive = institution.isActive,
            createdAt = institution.createdAt,
            updatedAt = institution.updatedAt
        )
    }
}

