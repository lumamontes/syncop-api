package com.syncop_api.demo.controller

import com.syncop_api.demo.common.response.ApiResponse
import com.syncop_api.demo.dto.institution.InstitutionResponseDTO
import com.syncop_api.demo.service.InstitutionService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/institutions")
class InstitutionController(
    private val institutionService: InstitutionService
) {

    @GetMapping
    fun getAllInstitutions(
        @RequestParam(required = false, defaultValue = "false") activeOnly: Boolean
    ): ResponseEntity<ApiResponse<List<InstitutionResponseDTO>>> {
        val institutions = if (activeOnly) {
            institutionService.getActiveInstitutions()
        } else {
            institutionService.getAllInstitutions()
        }
        return ResponseEntity.ok(ApiResponse.success(institutions))
    }

    @GetMapping("/{id}")
    fun getInstitutionById(@PathVariable id: Long): ResponseEntity<ApiResponse<InstitutionResponseDTO>> {
        val institution = institutionService.getInstitutionById(id)
        return ResponseEntity.ok(ApiResponse.success(institution))
    }

    @GetMapping("/code/{institutionCode}")
    fun getInstitutionByCode(@PathVariable institutionCode: String): ResponseEntity<ApiResponse<InstitutionResponseDTO>> {
        val institution = institutionService.getInstitutionByCode(institutionCode)
        return ResponseEntity.ok(ApiResponse.success(institution))
    }

    @GetMapping("/country/{countryCode}")
    fun getInstitutionsByCountry(@PathVariable countryCode: String): ResponseEntity<ApiResponse<List<InstitutionResponseDTO>>> {
        val institutions = institutionService.getInstitutionsByCountry(countryCode)
        return ResponseEntity.ok(ApiResponse.success(institutions))
    }
}

