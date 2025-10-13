package com.thomas.management.resource.request

import com.thomas.core.model.security.SecurityRole

data class GroupUpsertRequest(
    val groupName: String,
    val groupDescription: String?,
    val securityRoles: Set<SecurityRole>,
    val isActive: Boolean,
)
