package com.thomas.management.domain

import com.thomas.management.resource.request.ChangePasswordRequest
import com.thomas.management.resource.request.ForgotPasswordRequest
import com.thomas.management.resource.request.ResetPasswordRequest
import com.thomas.management.resource.response.UserSimpleResponse

interface PasswordService {

    suspend fun changePassword(request: ChangePasswordRequest): UserSimpleResponse

    suspend fun forgotPassword(request: ForgotPasswordRequest)

    suspend fun resetPassword(request: ResetPasswordRequest)

}
