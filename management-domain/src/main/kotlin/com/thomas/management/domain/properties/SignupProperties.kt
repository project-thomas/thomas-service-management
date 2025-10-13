package com.thomas.management.domain.properties

import com.thomas.core.model.general.UserType
import com.thomas.core.model.security.SecurityRole

data class SignupProperties(
    val signupEnabled: Boolean,
    val defaultType: UserType,
    val defaultRoles: Set<SecurityRole>,
)
