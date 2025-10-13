package com.thomas.management.entity.repository

import com.thomas.core.model.pagination.PageRequestPeriod
import com.thomas.core.model.pagination.PageResponse
import com.thomas.management.entity.data.GroupEntity
import java.util.UUID

interface GroupRepository {

    suspend fun page(keywordText: String?, isActive: Boolean?, pageable: PageRequestPeriod): PageResponse<GroupEntity>

    suspend fun one(id: UUID): GroupEntity?

    suspend fun create(entity: GroupEntity): GroupEntity

    suspend fun update(entity: GroupEntity): GroupEntity

    suspend fun delete(id: UUID)

    suspend fun allByIds(ids: Set<UUID>): Set<GroupEntity>

    suspend fun hasAnotherWithName(id: UUID, groupName: String): Boolean

}
