package com.thomas.management.domain.model.event

import com.thomas.core.model.security.SecurityRole
import java.time.ZonedDateTime
import java.util.UUID

data class GroupDataEvent(
    val id: UUID,
    val groupName: String,
    val groupDescription: String?,
    val securityRoles: Set<SecurityRole>,
    val isActive: Boolean,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime,
)
