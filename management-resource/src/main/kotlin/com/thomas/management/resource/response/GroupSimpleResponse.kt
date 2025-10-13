package com.thomas.management.resource.response

import java.time.ZonedDateTime
import java.util.UUID

data class GroupSimpleResponse(
    val id: UUID,
    val groupName: String,
    val groupDescription: String?,
    val isActive: Boolean,
    val createdAt: ZonedDateTime,
    val updatedAt: ZonedDateTime,
)
