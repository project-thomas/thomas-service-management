package com.thomas.management.domain.model.mapper

import com.thomas.management.domain.model.event.UserDataEvent
import com.thomas.management.entity.data.GroupEntity
import com.thomas.management.entity.data.UserCompleteEntity
import com.thomas.management.entity.data.UserEntity
import com.thomas.management.entity.data.UserSimpleEntity
import com.thomas.management.resource.request.UserCreateRequest
import com.thomas.management.resource.request.UserUpdateRequest
import com.thomas.management.resource.response.UserDetailResponse
import com.thomas.management.resource.response.UserSimpleResponse
import java.time.ZoneOffset.UTC
import java.time.ZonedDateTime.now
import java.util.UUID
import kotlinx.coroutines.coroutineScope

suspend fun UserCreateRequest.toUserCompleteEntity(
    passwordSalt: String,
    passwordHash: String,
    userGroups: Set<GroupEntity>,
) = coroutineScope {
    UserCompleteEntity(
        firstName = this@toUserCompleteEntity.firstName,
        lastName = this@toUserCompleteEntity.lastName,
        documentNumber = this@toUserCompleteEntity.documentNumber,
        userGender = this@toUserCompleteEntity.userGender,
        userRace = this@toUserCompleteEntity.userRace,
        birthDate = this@toUserCompleteEntity.birthDate,
        passwordSalt = passwordSalt,
        passwordHash = passwordHash,
        securityRoles = this@toUserCompleteEntity.securityRoles,
        mainEmail = this@toUserCompleteEntity.mainEmail,
        mainPhone = this@toUserCompleteEntity.mainPhone,
        addressZipcode = this@toUserCompleteEntity.addressZipcode,
        addressStreet = this@toUserCompleteEntity.addressStreet,
        addressNumber = this@toUserCompleteEntity.addressNumber,
        addressComplement = this@toUserCompleteEntity.addressComplement,
        addressNeighborhood = this@toUserCompleteEntity.addressNeighborhood,
        addressCity = this@toUserCompleteEntity.addressCity,
        addressState = this@toUserCompleteEntity.addressState,
        isActive = this@toUserCompleteEntity.isActive,
        userGroups = userGroups,
    )
}

suspend fun UserCompleteEntity.updateFromRequest(
    request: UserUpdateRequest,
    userGroups: Set<GroupEntity>,
) = coroutineScope {
    this@updateFromRequest.copy(
        firstName = request.firstName,
        lastName = request.lastName,
        documentNumber = request.documentNumber,
        userGender = request.userGender,
        userRace = request.userRace,
        userType = request.userType,
        birthDate = request.birthDate,
        securityRoles = request.securityRoles,
        mainPhone = request.mainPhone,
        addressZipcode = request.addressZipcode,
        addressStreet = request.addressStreet,
        addressNumber = request.addressNumber,
        addressComplement = request.addressComplement,
        addressNeighborhood = request.addressNeighborhood,
        addressCity = request.addressCity,
        addressState = request.addressState,
        isActive = request.isActive,
        userGroups = userGroups,
        updatedAt = now(UTC),
    )
}

suspend fun UserSimpleEntity.toUserSimpleResponse() = coroutineScope {
    UserSimpleResponse(
        id = this@toUserSimpleResponse.id,
        firstName = this@toUserSimpleResponse.firstName,
        lastName = this@toUserSimpleResponse.lastName,
        documentNumber = this@toUserSimpleResponse.documentNumber,
        profilePhoto = this@toUserSimpleResponse.profilePhoto,
        userGender = this@toUserSimpleResponse.userGender,
        userRace = this@toUserSimpleResponse.userRace,
        birthDate = this@toUserSimpleResponse.birthDate,
        mainEmail = this@toUserSimpleResponse.mainEmail,
        mainPhone = this@toUserSimpleResponse.mainPhone,
        isActive = this@toUserSimpleResponse.isActive,
        createdAt = this@toUserSimpleResponse.createdAt,
        updatedAt = this@toUserSimpleResponse.updatedAt,
    )
}

suspend fun UserCompleteEntity.toUserDetailResponse() = coroutineScope {
    UserDetailResponse(
        id = this@toUserDetailResponse.id,
        firstName = this@toUserDetailResponse.firstName,
        lastName = this@toUserDetailResponse.lastName,
        documentNumber = this@toUserDetailResponse.documentNumber,
        profilePhoto = this@toUserDetailResponse.profilePhoto,
        userGender = this@toUserDetailResponse.userGender,
        userRace = this@toUserDetailResponse.userRace,
        userType = this@toUserDetailResponse.userType,
        birthDate = this@toUserDetailResponse.birthDate,
        securityRoles = this@toUserDetailResponse.securityRoles,
        mainEmail = this@toUserDetailResponse.mainEmail,
        mainPhone = this@toUserDetailResponse.mainPhone,
        addressZipcode = this@toUserDetailResponse.addressZipcode,
        addressStreet = this@toUserDetailResponse.addressStreet,
        addressNumber = this@toUserDetailResponse.addressNumber,
        addressComplement = this@toUserDetailResponse.addressComplement,
        addressNeighborhood = this@toUserDetailResponse.addressNeighborhood,
        addressCity = this@toUserDetailResponse.addressCity,
        addressState = this@toUserDetailResponse.addressState,
        isActive = this@toUserDetailResponse.isActive,
        createdAt = this@toUserDetailResponse.createdAt,
        updatedAt = this@toUserDetailResponse.updatedAt,
        userGroups = this@toUserDetailResponse.userGroups.map { it.id }.toSet(),
    )
}

suspend fun UserEntity.toUserDataEvent(
    groupsIds: Set<UUID>,
) = coroutineScope {
    UserDataEvent(
        id = this@toUserDataEvent.id,
        firstName = this@toUserDataEvent.firstName,
        lastName = this@toUserDataEvent.lastName,
        documentNumber = this@toUserDataEvent.documentNumber,
        profilePhoto = this@toUserDataEvent.profilePhoto,
        userGender = this@toUserDataEvent.userGender,
        userRace = this@toUserDataEvent.userRace,
        userType = this@toUserDataEvent.userType,
        birthDate = this@toUserDataEvent.birthDate,
        securityRoles = this@toUserDataEvent.securityRoles,
        mainEmail = this@toUserDataEvent.mainEmail,
        mainPhone = this@toUserDataEvent.mainPhone,
        addressZipcode = this@toUserDataEvent.addressZipcode,
        addressStreet = this@toUserDataEvent.addressStreet,
        addressNumber = this@toUserDataEvent.addressNumber,
        addressComplement = this@toUserDataEvent.addressComplement,
        addressNeighborhood = this@toUserDataEvent.addressNeighborhood,
        addressCity = this@toUserDataEvent.addressCity,
        addressState = this@toUserDataEvent.addressState,
        isActive = this@toUserDataEvent.isActive,
        createdAt = this@toUserDataEvent.createdAt,
        updatedAt = this@toUserDataEvent.updatedAt,
        userGroups = groupsIds,
    )
}

suspend fun UserSimpleEntity.toUserDataEvent() = this.toUserDataEvent(emptySet())

suspend fun UserCompleteEntity.toUserDataEvent() = this.toUserDataEvent(this.userGroups.map { it.id }.toSet())

suspend fun UserSimpleEntity.toStreamEvent() = coroutineScope {

}

//suspend fun UserCompleteEntity.toUserManagementEvent(type: ApplicationEventType) = coroutineScope {
//    UserManagementEvent(
//        eventType = type,
//        eventTimestamp = now(UTC),
//        eventKey = this@toUserManagementEvent.id,
//        eventData = this@toUserManagementEvent.toUserDataEvent(),
//    )
//}
//
//suspend fun UserCompleteEntity.toUserDataEvent() = coroutineScope {
//    UserDataEvent(
//        id = this@toUserDataEvent.id,
//        firstName = this@toUserDataEvent.firstName,
//        lastName = this@toUserDataEvent.lastName,
//        documentNumber = this@toUserDataEvent.documentNumber,
//        profilePhoto = this@toUserDataEvent.profilePhoto,
//        userGender = this@toUserDataEvent.userGender,
//        userRace = this@toUserDataEvent.userRace,
//        userType = this@toUserDataEvent.userType,
//        birthDate = this@toUserDataEvent.birthDate,
//        userOrganization = this@toUserDataEvent.userOrganization.id,
//        organizationRoles = this@toUserDataEvent.organizationRoles,
//        mainEmail = this@toUserDataEvent.mainEmail,
//        mainPhone = this@toUserDataEvent.mainPhone,
//        isActive = this@toUserDataEvent.isActive,
//        userGroups = this@toUserDataEvent.userGroups.toUserGroupsEvent(),
//        userUnits = this@toUserDataEvent.userUnits.toUserUnitsEvent(),
//        createdAt = this@toUserDataEvent.createdAt,
//        updatedAt = this@toUserDataEvent.updatedAt,
//    )
//}
//
//private suspend fun Set<GroupCompleteEntity>.toUserGroupsEvent() = coroutineScope {
//    this@toUserGroupsEvent.map { it.id }.toSet()
//}
//
//private suspend fun Set<UnitRoleEntity>.toUserUnitsEvent() = coroutineScope {
//    this@toUserUnitsEvent.associate { it.roleUnit.id to it.roleList }
//}
