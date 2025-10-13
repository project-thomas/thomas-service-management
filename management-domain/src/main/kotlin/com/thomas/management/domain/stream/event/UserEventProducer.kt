package com.thomas.management.domain.stream.event

import com.thomas.core.model.stream.StreamData
import com.thomas.management.domain.model.event.UserDataEvent
import java.util.UUID

interface UserEventProducer {

    suspend fun userCreated(event: StreamData<UUID, UserDataEvent>)

    suspend fun userUpdated(event: StreamData<UUID, UserDataEvent>)

}
