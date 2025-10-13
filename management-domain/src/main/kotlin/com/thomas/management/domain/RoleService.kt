package com.thomas.management.domain

import com.thomas.management.resource.response.RoleGroupResponse


interface RoleService {

    suspend fun securityRoles(): Set<RoleGroupResponse>

}
