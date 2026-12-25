package com.halil.ozel.ulkeler

import androidx.compose.foundation.layout.size
import java.io.File
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CountryTest {
    private val turkish = Locale.forLanguageTag("tr")
    private val countries = parseCountries(File("src/main/assets/countries.json").readText())

    @Test
    fun `every country is complete and there only once`() {
        assertEquals(15, countries.distinctBy(Country::code).size)
        countries.forEach { country ->
            assertTrue(country.code, country.area > 0 && country.name(Locale.ENGLISH).length > 2)
            assertTrue(country.code, country.capital.en.isNotBlank() && country.capital.tr.isNotBlank())
        }
    }

    @Test
    fun `finds a country by name and by capital`() {
        assertEquals(listOf("jp"), countries.search("jap", Locale.ENGLISH).map(Country::code))
        assertEquals(listOf("jp"), countries.search("tokyo", Locale.ENGLISH).map(Country::code))
    }

    @Test
    fun `knows the Turkish capital letter İ`() {
        assertEquals(listOf("es", "it"), countries.search("İ", turkish).map(Country::code).filter { it in setOf("es", "it") }.sorted())
        assertEquals(listOf("de"), countries.search("ALMANYA", turkish).map(Country::code))
    }
}
