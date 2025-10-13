package com.thomas.management.resource.response

data class AccessTokenResponse(
    val accessToken: String,
    val refreshToken: String,
    val accessDuration: Long,
    val refreshDuration: Long,
)
