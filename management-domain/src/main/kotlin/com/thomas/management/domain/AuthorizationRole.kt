package com.thomas.management.domain

import com.thomas.core.model.security.SecurityRole.ADMINISTRATOR_USER
import com.thomas.core.model.security.SecurityRole.GROUP_CREATE
import com.thomas.core.model.security.SecurityRole.GROUP_DELETE
import com.thomas.core.model.security.SecurityRole.GROUP_READ
import com.thomas.core.model.security.SecurityRole.GROUP_UPDATE
import com.thomas.core.model.security.SecurityRole.MASTER_USER
import com.thomas.core.model.security.SecurityRole.USER_CREATE
import com.thomas.core.model.security.SecurityRole.USER_READ
import com.thomas.core.model.security.SecurityRole.USER_UPDATE

val userReadRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    USER_READ,
)

val userCreateRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    USER_CREATE,
)

val userUpdateRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    USER_UPDATE,
)

val groupReadRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    GROUP_READ,
)

val groupCreateRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    GROUP_CREATE,
)

val groupUpdateRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    GROUP_UPDATE,
)

val groupDeleteRoles = arrayOf(
    MASTER_USER,
    ADMINISTRATOR_USER,
    GROUP_DELETE,
)
