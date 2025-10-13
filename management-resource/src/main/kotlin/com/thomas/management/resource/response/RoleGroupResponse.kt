package com.thomas.management.resource.response

data class RoleGroupResponse(
    val groupName: String,
    val groupLabel: String,
    val groupDescription: String,
    val groupOrder: Int,
    val groupCategories: Set<RoleCategoryResponse>,
)
