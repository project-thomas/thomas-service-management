package com.thomas.management.domain.model.command

data class SendEmailCommand(
    val emailRecipients: Set<String>,
    val copyRecipients: Set<String>,
    val blindRecipients: Set<String>,
    val attachmentLocations: Set<String>,
    val emailSubject: String,
    val emailModel: String,
    val emailValues: Map<String, String>,
)
