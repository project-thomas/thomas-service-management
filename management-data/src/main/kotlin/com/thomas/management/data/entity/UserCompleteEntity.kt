package com.thomas.management.data.entity

import com.thomas.core.aspect.MaskField
import com.thomas.core.model.general.AddressState
import com.thomas.core.model.general.Gender
import com.thomas.core.model.general.Race
import com.thomas.core.model.general.UserType
import com.thomas.core.model.general.UserType.COMMON
import com.thomas.core.model.security.SecurityRole
import com.thomas.management.data.entity.info.AddressInfo
import com.thomas.management.data.entity.info.BasicInfo
import com.thomas.management.data.entity.info.ContactInfo
import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.OffsetDateTime.now
import java.time.ZoneOffset.UTC
import java.util.UUID
import java.util.UUID.randomUUID

data class UserCompleteEntity(
    override val id: UUID = randomUUID(),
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
    override val createdAt: OffsetDateTime = now(UTC),
    override val updatedAt: OffsetDateTime = now(UTC),
    val userGroups: Set<GroupEntity> = emptySet(),
) : UserEntity(), ContactInfo, AddressInfo, BasicInfo {

    init {
        validate()
    }

}
