package com.thomas.management.domain.stream.command

import com.thomas.core.model.stream.StreamData
import com.thomas.management.domain.model.command.SendEmailCommand
import java.util.UUID

interface NotificationCommandProducer {

    suspend fun sendEmail(command: StreamData<UUID, SendEmailCommand>)

}
