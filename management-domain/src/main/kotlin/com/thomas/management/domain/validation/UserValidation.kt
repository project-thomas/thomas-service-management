package com.thomas.management.domain.validation

import com.thomas.core.model.entity.DeferredEntityValidation
import com.thomas.core.model.entity.EntityValidationScope.Companion.IO
import com.thomas.management.entity.data.UserCompleteEntity
import com.thomas.management.entity.data.UserEntity
import com.thomas.management.entity.repository.UserRepository
import com.thomas.management.domain.i18n.ManagementDomainMessageI18N.managementUserValidationGroupDataNotFound
import com.thomas.management.domain.i18n.ManagementDomainMessageI18N.managementUserValidationUserDataDuplicatedDocument
import com.thomas.management.domain.i18n.ManagementDomainMessageI18N.managementUserValidationUserDataDuplicatedEmail
import com.thomas.management.domain.i18n.ManagementDomainMessageI18N.managementUserValidationUserDataInvalidPassword
import java.util.UUID
import kotlin.reflect.KProperty1

private const val PASSWORD_LENGTH = 8
private val PASSWORD_UPPER = ".*[A-Z].*".toRegex()
private val PASSWORD_LOWER = ".*[a-z].*".toRegex()
private val PASSWORD_SYMBOLS = "\"'!@#$%&*()_-+=§`´[]{}^~,.<>;:/?|\\".toSet()
private val PASSWORD_NUMBERS = ".*[0-9].*".toRegex()

private fun String.isValidPassword(): Boolean = length >= PASSWORD_LENGTH &&
    PASSWORD_UPPER.matches(this) &&
    PASSWORD_LOWER.matches(this) &&
    PASSWORD_NUMBERS.matches(this) &&
    this.toList().intersect(PASSWORD_SYMBOLS).isNotEmpty()

fun UserRepository.sameEmailSignup() = DeferredEntityValidation(
    field = UserEntity::mainEmail,
    message = { managementUserValidationUserDataDuplicatedEmail() },
    validate = { !this.hasAnotherWithEmail(it.id, it.mainEmail) },
    scope = IO,
)

fun UserRepository.sameEmail() = DeferredEntityValidation(
    field = UserEntity::mainEmail,
    message = { managementUserValidationUserDataDuplicatedEmail() },
    validate = { !this.hasAnotherWithEmail(it.id, it.mainEmail) },
    scope = IO,
)

fun UserRepository.sameDocument() = DeferredEntityValidation<UserEntity>(
    field = UserEntity::documentNumber,
    message = { managementUserValidationUserDataDuplicatedDocument() },
    validate = { !this.hasAnotherWithDocument(it.id, it.documentNumber) },
    scope = IO,
)

fun userGroupsFound(
    userGroups: Set<UUID>,
) = DeferredEntityValidation<UserEntity>(
    field = UserCompleteEntity::userGroups as KProperty1<UserEntity, *>,
    message = { entity ->
        managementUserValidationGroupDataNotFound(
            userGroups.subtract((entity as UserCompleteEntity).userGroups.map { it.id }.toSet())
        )
    },
    validate = { (it as UserCompleteEntity).userGroups.size == userGroups.size },
)

fun validPassword(password: String) = DeferredEntityValidation<UserEntity>(
    field = UserEntity::passwordHash,
    message = { managementUserValidationUserDataInvalidPassword() },
    validate = { password.isValidPassword() },
)

