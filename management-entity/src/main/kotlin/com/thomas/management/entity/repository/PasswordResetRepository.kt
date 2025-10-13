package com.thomas.management.entity.repository

import com.thomas.management.entity.data.PasswordResetEntity

interface PasswordResetRepository {

    suspend fun upsertToken(entity: PasswordResetEntity): PasswordResetEntity

    suspend fun findByToken(resetToken: String): PasswordResetEntity?

    suspend fun deleteToken(resetToken: String)

}
