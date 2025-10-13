package com.thomas.management.resource.response

data class RoleCategoryResponse(
    val subgroupName: String,
    val subgroupLabel: String,
    val subgroupDescription: String,
    val subgroupOrder: Int,
    val subgroupRoles: Set<RoleResponse>,
)
