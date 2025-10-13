package com.thomas.management.domain

import com.thomas.core.model.pagination.PageRequestPeriod
import com.thomas.core.model.pagination.PageResponse
import com.thomas.management.resource.request.UserCreateRequest
import com.thomas.management.resource.request.UserUpdateRequest
import com.thomas.management.resource.response.UserDetailResponse
import com.thomas.management.resource.response.UserSimpleResponse
import java.util.UUID

interface UserService {

    suspend fun page(keywordText: String?, isActive: Boolean?, pageable: PageRequestPeriod): PageResponse<UserSimpleResponse>

    suspend fun one(id: UUID): UserDetailResponse

    suspend fun create(request: UserCreateRequest): UserDetailResponse

    suspend fun update(id: UUID, request: UserUpdateRequest): UserDetailResponse

}
