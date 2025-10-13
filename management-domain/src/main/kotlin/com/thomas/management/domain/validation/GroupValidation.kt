package com.thomas.management.domain.validation

import com.thomas.core.model.entity.DeferredEntityValidation
import com.thomas.core.model.entity.EntityValidationScope.Companion.IO
import com.thomas.management.entity.data.GroupEntity
import com.thomas.management.entity.repository.GroupRepository
import com.thomas.management.domain.i18n.ManagementDomainMessageI18N.managementGroupValidationGroupDataDuplicatedName

fun GroupRepository.sameName() = DeferredEntityValidation<GroupEntity>(
    field = GroupEntity::groupName,
    message = { managementGroupValidationGroupDataDuplicatedName() },
    validate = { !this.hasAnotherWithName(it.id, it.groupName) },
    scope = IO,
)
