package com.halil.ozel.ulkeler

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import java.text.NumberFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val countries = parseCountries(assets.open("countries.json").bufferedReader().use { it.readText() })
        setContent {
            MaterialTheme(if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                var openCode by rememberSaveable { mutableStateOf<String?>(null) }
                BackHandler(enabled = openCode != null) { openCode = null }
                val open = countries.find { it.code == openCode }
                if (open == null) {
                    CountryList(countries, onOpen = { openCode = it.code })
                } else {
                    CountryDetail(open, onClose = { openCode = null })
                }
            }
        }
    }
}

@Composable
private fun currentLocale(): Locale = LocalConfiguration.current.locales[0]

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CountryList(countries: List<Country>, onOpen: (Country) -> Unit) {
    val locale = currentLocale()
    var query by rememberSaveable { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text(stringResource(R.string.search)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            )
            LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(vertical = 8.dp)) {
                items(countries.search(query, locale), key = Country::code) { country ->
                    ListItem(
                        supportingContent = { Text(country.capital.text(locale)) },
                        leadingContent = { Flag(country, Modifier.size(width = 60.dp, height = 40.dp)) },
                        modifier = Modifier.clickable { onOpen(country) },
                    ) {
                        Text(country.name(locale))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CountryDetail(country: Country, onClose: () -> Unit) {
    val locale = currentLocale()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(country.name(locale)) },
                actions = { TextButton(onClick = onClose) { Text(stringResource(R.string.all_countries)) } },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Flag(country, Modifier.fillMaxWidth().height(200.dp))
            Fact(stringResource(R.string.capital), country.capital.text(locale))
            Fact(stringResource(R.string.languages), country.languages.text(locale))
            Fact(
                stringResource(R.string.area),
                stringResource(R.string.square_kilometers, NumberFormat.getIntegerInstance(locale).format(country.area)),
            )
        }
    }
}

@Composable
private fun Fact(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
private fun Flag(country: Country, modifier: Modifier) {
    AsyncImage(model = country.flagUrl, contentDescription = null, contentScale = ContentScale.Fit, modifier = modifier)
}
