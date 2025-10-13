package com.thomas.management.entity.data

import com.thomas.core.aspect.MaskField
import com.thomas.core.extension.randomUUIDv7
import com.thomas.core.model.general.AddressState
import com.thomas.core.model.general.Gender
import com.thomas.core.model.general.Race
import com.thomas.core.model.general.UserType
import com.thomas.core.model.general.UserType.COMMON
import com.thomas.core.model.security.SecurityRole
import com.thomas.management.entity.data.info.AddressInfo
import com.thomas.management.entity.data.info.BasicInfo
import com.thomas.management.entity.data.info.ContactInfo
import java.time.LocalDate
import java.time.ZoneOffset.UTC
import java.time.ZonedDateTime
import java.time.ZonedDateTime.now
import java.util.UUID

data class UserCompleteEntity(
    override val id: UUID = randomUUIDv7(),
    override val firstName: String,
    override val lastName: String,
    @field:MaskField override val documentNumber: String,
    override val profilePhoto: String? = null,
    override val userGender: Gender? = null,
    override val userRace: Race? = null,
    override val userType: UserType = COMMON,
    override val birthDate: LocalDate? = null,
    @field:MaskField override val passwordSalt: String,
    @field:MaskField override val passwordHash: String,
    override val securityRoles: Set<SecurityRole>,
    override val mainEmail: String,
    override val mainPhone: String,
    override val addressZipcode: String,
    override val addressStreet: String,
    override val addressNumber: String,
    override val addressComplement: String? = null,
    override val addressNeighborhood: String,
    override val addressCity: String,
    override val addressState: AddressState,
    override val isActive: Boolean = true,
    override val createdAt: ZonedDateTime = now(UTC),
    override val updatedAt: ZonedDateTime = now(UTC),
    val userGroups: Set<GroupEntity> = emptySet(),
) : UserEntity(), ContactInfo, AddressInfo, BasicInfo {

    init {
        validate()
    }

}
