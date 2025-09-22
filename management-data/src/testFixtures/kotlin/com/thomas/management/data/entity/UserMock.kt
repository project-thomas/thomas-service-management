package com.thomas.management.data.entity

import com.thomas.core.model.general.AddressState
import com.thomas.core.model.general.UserType.ADMINISTRATOR
import com.thomas.core.model.general.UserType.MASTER
import com.thomas.core.model.security.SecurityRole.ADMINISTRATOR_USER
import com.thomas.core.model.security.SecurityRole.MASTER_USER
import com.thomas.core.util.StringUtils.randomDocumentNumber
import com.thomas.core.util.StringUtils.randomEmail
import com.thomas.core.util.StringUtils.randomPhone
import com.thomas.core.util.StringUtils.randomString
import com.thomas.core.util.StringUtils.randomZipcode

val userEntity: UserSimpleEntity
    get() = UserSimpleEntity(
        firstName = randomString(numbers = false),
        lastName = randomString(numbers = false),
        documentNumber = randomDocumentNumber(),
        passwordSalt = randomString(),
        passwordHash = randomString(),
        securityRoles = setOf(),
        mainEmail = randomEmail(),
        mainPhone = randomPhone(),
        addressZipcode = randomZipcode(),
        addressStreet = randomString(),
        addressNumber = randomString(),
        addressNeighborhood = randomString(),
        addressCity = randomString(numbers = false),
        addressState = AddressState.entries.random(),
    )

val userEntityMaster: UserSimpleEntity
    get() = userEntity.copy(
        userType = MASTER,
        securityRoles = setOf(MASTER_USER),
    )

val userEntityAdministrator: UserSimpleEntity
    get() = userEntity.copy(
        userType = ADMINISTRATOR,
        securityRoles = setOf(ADMINISTRATOR_USER),
    )

val userEntityWithRoles: UserSimpleEntity
    get() = userEntity.copy(
        securityRoles = randomRoles,
    )

val userCompleteEntity: UserCompleteEntity
    get() = UserCompleteEntity(
        firstName = randomString(numbers = false),
        lastName = randomString(numbers = false),
        documentNumber = randomDocumentNumber(),
        passwordSalt = randomString(),
        passwordHash = randomString(),
        securityRoles = setOf(),
        mainEmail = randomEmail(),
        mainPhone = randomPhone(),
        addressZipcode = randomZipcode(),
        addressStreet = randomString(),
        addressNumber = randomString(),
        addressNeighborhood = randomString(),
        addressCity = randomString(numbers = false),
        addressState = AddressState.entries.random(),
        userGroups = setOf(),
    )

val userCompleteEntityMaster: UserCompleteEntity
    get() = userCompleteEntity.copy(
        userType = MASTER,
        securityRoles = setOf(MASTER_USER),
    )

val userCompleteEntityAdministrator: UserCompleteEntity
    get() = userCompleteEntity.copy(
        userType = ADMINISTRATOR,
        securityRoles = setOf(ADMINISTRATOR_USER),
    )

val userCompleteEntityWithRoles: UserCompleteEntity
    get() = userCompleteEntity.copy(
        securityRoles = randomRoles,
    )

val userCompleteEntityWithGroups: UserCompleteEntity
    get() = userCompleteEntity.copy(
        securityRoles = randomRoles,
        userGroups = (1..3).map { groupEntityWithRoles }.toSet(),
    )
