package com.thomas.management.resource.response

import com.thomas.core.model.security.SecurityRole
import java.time.ZonedDateTime
import java.util.UUID

data class GroupDetailResponse(
    val id: UUID,
    val groupName: String,
    val groupDescription: String?,
    val securityRoles: Set<SecurityRole>,
    val isActive: Boolean,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime,
)
