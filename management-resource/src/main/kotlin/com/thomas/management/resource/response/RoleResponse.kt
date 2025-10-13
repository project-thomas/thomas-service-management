package com.thomas.management.resource.response

data class RoleResponse(
    val roleName: String,
    val roleLabel: String,
    val roleDescription: String,
    val roleCode: Int,
    val roleOrder: Int,
)
