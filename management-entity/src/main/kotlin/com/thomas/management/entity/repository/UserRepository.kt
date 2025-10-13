package com.thomas.management.entity.repository

import com.thomas.core.model.general.UserType
import com.thomas.core.model.pagination.PageRequestPeriod
import com.thomas.core.model.pagination.PageResponse
import com.thomas.management.entity.data.UserCompleteEntity
import com.thomas.management.entity.data.UserSimpleEntity
import java.util.UUID

interface UserRepository {

    suspend fun page(
        keywordText: String?,
        isActive: Boolean?,
        userTypes: List<UserType>,
        pageable: PageRequestPeriod
    ): PageResponse<UserSimpleEntity>

    suspend fun one(id: UUID, userTypes: List<UserType>): UserCompleteEntity?

    suspend fun create(entity: UserCompleteEntity): UserCompleteEntity

    suspend fun update(entity: UserCompleteEntity): UserCompleteEntity

    suspend fun updateSimple(entity: UserSimpleEntity): UserSimpleEntity

    suspend fun simpleByEmail(email: String): UserSimpleEntity?

    suspend fun hasAnotherWithDocument(id: UUID, documentNumber: String): Boolean

    suspend fun hasAnotherWithEmail(id: UUID, mainEmail: String): Boolean

    suspend fun byId(id: UUID): UserSimpleEntity?

    suspend fun findByUsername(username: String): UserCompleteEntity?

}
