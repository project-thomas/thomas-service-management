package com.thomas.management.resource.request

import com.thomas.core.aspect.MaskField

data class ResetPasswordRequest(
    @field:MaskField val newPassword: String,
    @field:MaskField val resetToken: String,
)
