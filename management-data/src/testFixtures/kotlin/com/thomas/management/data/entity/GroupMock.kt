package com.thomas.management.data.entity

import com.thomas.core.model.security.SecurityRole
import com.thomas.core.model.security.SecurityRole.ADMINISTRATOR_USER
import com.thomas.core.model.security.SecurityRole.MASTER_USER
import com.thomas.core.util.StringUtils.randomString

val groupEntity: GroupEntity
    get() = GroupEntity(
        groupName = randomString(),
        groupDescription = null,
        securityRoles = setOf(),
    )

val groupEntityMaster: GroupEntity
    get() = groupEntity.copy(
        securityRoles = setOf(MASTER_USER)
    )

val groupEntityAdministrator: GroupEntity
    get() = groupEntity.copy(
        securityRoles = setOf(ADMINISTRATOR_USER)
    )

val groupEntityWithRoles: GroupEntity
    get() = groupEntity.copy(
        securityRoles = randomRoles,
    )
