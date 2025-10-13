package com.thomas.management.domain.model.mapper

import com.thomas.core.model.security.SecurityRole
import com.thomas.core.model.security.SecurityRoleCategory
import com.thomas.core.model.security.SecurityRoleGroup
import com.thomas.management.resource.response.RoleCategoryResponse
import com.thomas.management.resource.response.RoleGroupResponse
import com.thomas.management.resource.response.RoleResponse


fun Collection<SecurityRoleGroup>.toRoleGroupResponses(): Set<RoleGroupResponse> =
    this.map { it.toRoleGroupResponse() }.filterEmptyCategories().toSet()

fun Collection<RoleGroupResponse>.filterEmptyCategories(): Set<RoleGroupResponse> = this.filter {
    it.groupCategories.isNotEmpty()
}.toSet()

fun SecurityRoleGroup.toRoleGroupResponse(): RoleGroupResponse =
    RoleGroupResponse(
        groupName = this.groupName,
        groupLabel = this.name,
        groupDescription = this.groupDescription,
        groupOrder = this.groupOrder,
        groupCategories = this.categories.toRoleSubgroupResponses().filterEmptyRoles()
    )

fun Set<RoleCategoryResponse>.filterEmptyRoles(): Set<RoleCategoryResponse> = this.filter {
    it.subgroupRoles.isNotEmpty()
}.toSet()

fun Set<SecurityRoleCategory>.toRoleSubgroupResponses(): Set<RoleCategoryResponse> =
    this.map { it.toRoleSubgroupResponse() }.toSet()

fun SecurityRoleCategory.toRoleSubgroupResponse(): RoleCategoryResponse =
    RoleCategoryResponse(
        subgroupName = this.categoryName,
        subgroupLabel = this.name,
        subgroupDescription = this.categoryDescription,
        subgroupOrder = this.categoryOrder,
        subgroupRoles = this.roles.toRoleResponses()
    )

fun Set<SecurityRole>.toRoleResponses(): Set<RoleResponse> =
    this.filter { it.roleDisplayable }.map { it.toRoleResponse() }.toSet()

fun SecurityRole.toRoleResponse(): RoleResponse =
    RoleResponse(
        roleName = this.roleName,
        roleLabel = this.name,
        roleDescription = this.roleDescription,
        roleCode = this.roleCode,
        roleOrder = this.roleOrder
    )
