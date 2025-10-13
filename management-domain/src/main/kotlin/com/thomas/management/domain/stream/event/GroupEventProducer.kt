package com.thomas.management.domain.stream.event

import com.thomas.core.model.stream.StreamData
import com.thomas.management.domain.model.event.GroupDataEvent
import java.util.UUID

interface GroupEventProducer {

    suspend fun groupCreated(event: StreamData<UUID, GroupDataEvent>)

    suspend fun groupUpdated(event: StreamData<UUID, GroupDataEvent>)

    suspend fun groupDeleted(event: StreamData<UUID, GroupDataEvent>)

}
