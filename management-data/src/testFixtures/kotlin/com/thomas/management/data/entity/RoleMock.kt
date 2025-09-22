package com.thomas.management.data.entity

import com.thomas.core.model.security.SecurityRole
import com.thomas.core.model.security.SecurityRole.ADMINISTRATOR_USER
import com.thomas.core.model.security.SecurityRole.MASTER_USER

val randomRoles = SecurityRole.entries.filter {
    it != MASTER_USER && it != ADMINISTRATOR_USER
}.shuffled().subList(0, 3).toSet()
