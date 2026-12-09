package com.norbertotaveras.rm_android.presentation.ui.extensions

import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.FormatStyle
import java.util.Locale

fun String.toDisplayCreatedDate(
    locale: Locale = Locale.getDefault(),
): String? {
    return try {
        DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)
            .withLocale(locale)
            .withZone(ZoneOffset.UTC)
            .format(Instant.parse(this))
    } catch (ex: DateTimeParseException) {
        null
    }
}
