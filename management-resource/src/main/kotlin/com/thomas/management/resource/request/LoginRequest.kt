package com.thomas.management.resource.request

import com.thomas.core.aspect.MaskField

data class LoginRequest(
    val username: String,
    @field:MaskField val password: String,
)
