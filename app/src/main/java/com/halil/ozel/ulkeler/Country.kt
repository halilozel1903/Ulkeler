package com.halil.ozel.ulkeler

import java.util.Locale
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** A country in the file `countries.json`. The names come from Android, in the language of the phone. */
@Serializable
data class Country(
    val code: String,
    val area: Long,
    val capital: LocalText,
    val languages: LocalText,
) {
    val flagUrl: String get() = "https://flagcdn.com/w640/$code.png"

    fun name(locale: Locale): String = Locale.Builder().setRegion(code).build().getDisplayCountry(locale)
}

/** A text in the two languages of the app. */
@Serializable
data class LocalText(val en: String, val tr: String) {
    fun text(locale: Locale): String = if (locale.language == "tr") tr else en
}

fun parseCountries(json: String): List<Country> = Json.decodeFromString(json)

/** Finds countries by name or capital. Upper and lower case follow the language, so "İ" finds "i" in Turkish. */
fun List<Country>.search(text: String, locale: Locale): List<Country> {
    val wanted = text.trim().lowercase(locale)
    return filter { country ->
        listOf(country.name(locale), country.capital.text(locale)).any { wanted in it.lowercase(locale) }
    }
}
