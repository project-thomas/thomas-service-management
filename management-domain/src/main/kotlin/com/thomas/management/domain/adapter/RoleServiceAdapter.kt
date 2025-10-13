package com.thomas.management.domain.adapter

import com.thomas.core.authorization.authorized
import com.thomas.core.model.security.SecurityRoleGroup
import com.thomas.management.domain.RoleService
import com.thomas.management.resource.response.RoleGroupResponse

class RoleServiceAdapter() : RoleService {

    override suspend fun securityRoles(): Set<RoleGroupResponse> = authorized {
        SecurityRoleGroup.entries.toRoleGroupResponses()
    }


}
