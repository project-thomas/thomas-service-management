package com.thomas.management.entity.data

import com.thomas.core.extension.randomUUIDv7
import com.thomas.core.model.entity.BaseEntity
import com.thomas.management.entity.data.info.CreationInfo
import java.time.ZoneOffset.UTC
import java.time.ZonedDateTime
import java.time.ZonedDateTime.now
import java.util.UUID

data class PasswordResetEntity(
    override val id: UUID = randomUUIDv7(),
    val userId: UUID,
    val resetToken: String,
    val expiresOn: ZonedDateTime,
    override val createdAt: ZonedDateTime = now(UTC),
    override val updatedAt: ZonedDateTime = now(UTC),
) : BaseEntity<PasswordResetEntity>(), CreationInfo
