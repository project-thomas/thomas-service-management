package com.thomas.management.domain.model.mapper

import com.thomas.core.model.security.SecurityGroup
import com.thomas.core.model.security.SecurityUser
import com.thomas.management.entity.data.GroupEntity
import com.thomas.management.entity.data.UserCompleteEntity
import kotlinx.coroutines.coroutineScope

suspend fun UserCompleteEntity.toSecurityUser() = coroutineScope {
    this@toSecurityUser.let { user ->
        SecurityUser(
            userId = user.id,
            firstName = user.firstName,
            lastName = user.lastName,
            mainEmail = user.mainEmail,
            phoneNumber = user.mainPhone,
            profilePhoto = user.profilePhoto,
            birthDate = user.birthDate,
            userGender = user.userGender,
            userRace = user.userRace,
            userType = user.userType,
            isActive = user.isActive,
            userGroups = user.userGroups.map { it.toSecurityGroup() }.toSet(),
            userRoles = user.securityRoles,
        )
    }
}

private suspend fun GroupEntity.toSecurityGroup() = coroutineScope {
    SecurityGroup(
        groupId = this@toSecurityGroup.id,
        groupName = this@toSecurityGroup.groupName,
        securityRoles = this@toSecurityGroup.securityRoles
    )
}
