package com.thomas.management.entity.extension

import com.thomas.core.extension.LETTERS_ONLY_REGEX_VALUE
import com.thomas.core.extension.onlyNumbers

internal val NATURAL_NAME_REGEX = "[$LETTERS_ONLY_REGEX_VALUE\\- ]+".toRegex()
internal val LEGAL_NAME_REGEX = "[${LETTERS_ONLY_REGEX_VALUE}0-9\\-. ]+".toRegex()

@Suppress("MagicNumber")
internal fun String.isValidDocumentNumber(): Boolean = this.isValidDocument(
    requiredLength = 11,
    weights = (10 downTo 2).toList(),
)

private fun String.isValidDocument(
    requiredLength: Int,
    weights: List<Int>,
) = this.onlyNumbers().let {
    it.hasValidLength(requiredLength) && it.hasValidVerificationDigits(weights)
}

private fun String.hasValidLength(
    requiredLength: Int,
) = this.length == requiredLength && this.toSet().size != 1

@Suppress("MagicNumber")
private fun String.hasValidVerificationDigits(
    weights: List<Int>,
): Boolean {
    val firstDigits = this.substring(0..this.length - 3)
    val digits = substring(this.length - 2..<this.length)

    return firstDigits.calculateDigits(weights) == digits
}

private fun String.calculateDigits(
    weights: List<Int>,
): String {
    val numbers = map { it.toString().toInt() }
    val firstDigit = numbers.digits(weights)
    val secondDigit = (numbers + firstDigit).digits(listOf(weights[0] + 1) + weights)

    return "$firstDigit$secondDigit"
}

private fun List<Int>.digits(
    weights: List<Int>,
): Int = this.withIndex().sumOf { (index, element) ->
    weights[index] * element
}.let {
    it % 11
}.takeIf {
    it > 1
}?.let {
    11 - it
} ?: 0
