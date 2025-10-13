package com.thomas.management.entity.data.info

import com.thomas.core.extension.EMAIL_REGEX
import com.thomas.core.model.entity.BaseEntity
import com.thomas.core.model.entity.EntityValidation
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementContactValidationMainEmailInvalidValue
import com.thomas.management.entity.i18n.ManagementDataMessageI18N.managementContactValidationMainPhoneInvalidValue
import kotlin.reflect.KProperty1

interface ContactInfo {

    companion object {
        private val PHONE_NUMBER_REGEX = "[0-9]{10,11}".toRegex()
    }

    val mainEmail: String
    val mainPhone: String

    fun <T> contactInfoValidations(): List<EntityValidation<T>> where T : ContactInfo, T : BaseEntity<T> = listOf(
        EntityValidation(
            ContactInfo::mainEmail as KProperty1<T, String>,
            { managementContactValidationMainEmailInvalidValue() },
            { EMAIL_REGEX.matches(it.mainEmail) }
        ),
        EntityValidation(
            ContactInfo::mainPhone as KProperty1<T, String>,
            { managementContactValidationMainPhoneInvalidValue() },
            { PHONE_NUMBER_REGEX.matches(it.mainPhone) }
        ),
    )

}
