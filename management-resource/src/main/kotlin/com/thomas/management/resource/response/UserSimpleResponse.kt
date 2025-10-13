package com.thomas.management.resource.response

import com.thomas.core.aspect.MaskField
import com.thomas.core.model.general.Gender
import com.thomas.core.model.general.Race
import java.time.LocalDate
import java.time.ZonedDateTime
import java.util.UUID

data class UserSimpleResponse(
    val id: UUID,
    val firstName: String,
    val lastName: String,
    @field:MaskField val documentNumber: String,
    val profilePhoto: String?,
    val userGender: Gender?,
    val userRace: Race?,
    val birthDate: LocalDate?,
    val mainEmail: String,
    val mainPhone: String,
    val isActive: Boolean,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime,
)
