package com.thomas.management.entity.data

import com.thomas.core.extension.isBetween
import com.thomas.core.extension.randomUUIDv7
import com.thomas.core.model.entity.BaseEntity
import com.thomas.core.model.entity.EntityValidation
import com.thomas.core.model.security.SecurityRole
import com.thomas.management.entity.data.info.BasicInfo
import com.thomas.management.entity.extension.LEGAL_NAME_REGEX
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementGroupValidationGroupDescriptionInvalidLength
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementGroupValidationGroupDescriptionInvalidValue
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementGroupValidationGroupNameInvalidLength
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementGroupValidationGroupNameInvalidValue
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementGroupValidationInvalidEntityErrorMessage
import java.time.ZoneOffset.UTC
import java.time.ZonedDateTime
import java.time.ZonedDateTime.now
import java.util.UUID

data class GroupEntity(
    override val id: UUID = randomUUIDv7(),
    val groupName: String,
    val groupDescription: String?,
    val securityRoles: Set<SecurityRole>,
    override val isActive: Boolean = true,
    override val createdAt: ZonedDateTime = now(UTC),
    override val updatedAt: ZonedDateTime = now(UTC),
) : BaseEntity<GroupEntity>(), BasicInfo {

    companion object {
        private const val MIN_NAME_SIZE = 5
        private const val MAX_NAME_SIZE = 250
        private const val MIN_DESCRIPTION_SIZE = 5
        private const val MAX_DESCRIPTION_SIZE = 1000
    }

    init {
        validate()
    }

    override fun errorMessage(): String = managementGroupValidationInvalidEntityErrorMessage()

    override fun validations(): List<EntityValidation<GroupEntity>> = listOf(
        EntityValidation(
            GroupEntity::groupName,
            { managementGroupValidationGroupNameInvalidLength(MIN_NAME_SIZE, MAX_NAME_SIZE) },
            { it.groupName.length.isBetween(MIN_NAME_SIZE, MAX_NAME_SIZE) }
        ),
        EntityValidation(
            GroupEntity::groupName,
            { managementGroupValidationGroupNameInvalidValue() },
            { LEGAL_NAME_REGEX.matches(it.groupName) }
        ),
        EntityValidation(
            GroupEntity::groupDescription,
            { managementGroupValidationGroupDescriptionInvalidLength(MIN_DESCRIPTION_SIZE, MAX_DESCRIPTION_SIZE) },
            { it.groupDescription == null || it.groupDescription!!.length.isBetween(MIN_DESCRIPTION_SIZE, MAX_DESCRIPTION_SIZE) }
        ),
        EntityValidation(
            GroupEntity::groupDescription,
            { managementGroupValidationGroupDescriptionInvalidValue() },
            { it.groupDescription == null || LEGAL_NAME_REGEX.matches(it.groupDescription!!) }
        ),
    )

}
