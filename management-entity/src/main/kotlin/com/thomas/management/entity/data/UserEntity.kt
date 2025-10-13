package com.thomas.management.entity.data

import com.thomas.core.extension.isBetween
import com.thomas.core.model.entity.BaseEntity
import com.thomas.core.model.entity.EntityValidation
import com.thomas.core.model.general.Gender
import com.thomas.core.model.general.Race
import com.thomas.core.model.general.UserType
import com.thomas.core.model.general.UserType.ADMINISTRATOR
import com.thomas.core.model.general.UserType.MASTER
import com.thomas.core.model.security.SecurityRole
import com.thomas.core.model.security.SecurityRole.ADMINISTRATOR_USER
import com.thomas.core.model.security.SecurityRole.MASTER_USER
import com.thomas.management.entity.data.info.AddressInfo
import com.thomas.management.entity.data.info.BasicInfo
import com.thomas.management.entity.data.info.ContactInfo
import com.thomas.management.entity.extension.NATURAL_NAME_REGEX
import com.thomas.management.entity.extension.isValidDocumentNumber
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationDocumentNumberInvalidValue
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationFirstNameInvalidLength
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationFirstNameInvalidValue
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationInvalidEntityErrorMessage
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationLastNameInvalidLength
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationLastNameInvalidValue
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationUserTypeAdministratorUser
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementUserValidationUserTypeMasterUser
import java.time.LocalDate

abstract class UserEntity : BaseEntity<UserEntity>(), ContactInfo, AddressInfo, BasicInfo {

    abstract val firstName: String
    abstract val lastName: String
    abstract val documentNumber: String
    abstract val profilePhoto: String?
    abstract val userGender: Gender?
    abstract val userRace: Race?
    abstract val userType: UserType
    abstract val birthDate: LocalDate?
    abstract val passwordSalt: String
    abstract val passwordHash: String
    abstract val securityRoles: Set<SecurityRole>

    companion object {
        internal const val MIN_NAME_SIZE = 2
        internal const val MAX_NAME_SIZE = 250
    }

    override fun errorMessage(): String = managementUserValidationInvalidEntityErrorMessage()

    override fun validations(): List<EntityValidation<UserEntity>> = listOf<EntityValidation<UserEntity>>(
        EntityValidation(
            UserEntity::firstName,
            { managementUserValidationFirstNameInvalidLength(MIN_NAME_SIZE, MAX_NAME_SIZE) },
            { it.firstName.length.isBetween(MIN_NAME_SIZE, MAX_NAME_SIZE) }
        ),
        EntityValidation(
            UserEntity::firstName,
            { managementUserValidationFirstNameInvalidValue() },
            { NATURAL_NAME_REGEX.matches(it.firstName) }
        ),
        EntityValidation(
            UserEntity::lastName,
            { managementUserValidationLastNameInvalidLength(MIN_NAME_SIZE, MAX_NAME_SIZE) },
            { it.lastName.length.isBetween(MIN_NAME_SIZE, MAX_NAME_SIZE) }
        ),
        EntityValidation(
            UserEntity::lastName,
            { managementUserValidationLastNameInvalidValue() },
            { NATURAL_NAME_REGEX.matches(it.lastName) }
        ),
        EntityValidation(
            UserEntity::documentNumber,
            { managementUserValidationDocumentNumberInvalidValue() },
            { it.documentNumber.isValidDocumentNumber() }
        ),
        EntityValidation(
            UserEntity::userType,
            { managementUserValidationUserTypeMasterUser() },
            { (it.userType == MASTER) == it.securityRoles.contains(MASTER_USER) }
        ),
        EntityValidation(
            UserEntity::userType,
            { managementUserValidationUserTypeAdministratorUser() },
            { (it.userType == ADMINISTRATOR) == it.securityRoles.contains(ADMINISTRATOR_USER) }
        ),
    ) + contactInfoValidations<UserEntity>() + addressInfoValidations<UserEntity>()

}
