package com.thomas.management.domain

import com.thomas.management.resource.request.LoginRequest
import com.thomas.management.resource.request.RefreshTokenRequest
import com.thomas.management.resource.response.AccessTokenResponse


interface LoginService {

    suspend fun login(request: LoginRequest): AccessTokenResponse

    suspend fun refresh(request: RefreshTokenRequest): AccessTokenResponse

}
