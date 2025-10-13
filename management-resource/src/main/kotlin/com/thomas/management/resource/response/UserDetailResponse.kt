package com.thomas.management.resource.response

import com.thomas.core.aspect.MaskField
import com.thomas.core.model.general.AddressState
import com.thomas.core.model.general.Gender
import com.thomas.core.model.general.Race
import com.thomas.core.model.general.UserType
import com.thomas.core.model.security.SecurityRole
import java.time.LocalDate
import java.time.ZonedDateTime
import java.util.UUID

data class UserDetailResponse(
    val id: UUID,
    val firstName: String,
    val lastName: String,
    @field:MaskField val documentNumber: String,
    val profilePhoto: String?,
    val userGender: Gender?,
    val userRace: Race?,
    val userType: UserType,
    val birthDate: LocalDate?,
    val securityRoles: Set<SecurityRole>,
    val mainEmail: String,
    val mainPhone: String,
    val addressZipcode: String,
    val addressStreet: String,
    val addressNumber: String,
    val addressComplement: String?,
    val addressNeighborhood: String,
    val addressCity: String,
    val addressState: AddressState,
    val isActive: Boolean,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime,
    val userGroups: Set<UUID>,
)
