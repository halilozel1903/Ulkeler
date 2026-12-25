# Countries (Ülkeler)

[![CI](https://github.com/halilozel1903/Ulkeler/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/Ulkeler/actions/workflows/ci.yml)

An Android app with the capital, languages, area and flag of 15 countries, in English and Turkish. Written in Kotlin with Jetpack Compose.

## Screenshots

| English | Turkish | A country |
| :---: | :---: | :---: |
| <img src="docs/screenshots/countries.png" width="220" alt="English"> | <img src="docs/screenshots/countries-tr.png" width="220" alt="Turkish"> | <img src="docs/screenshots/country.png" width="220" alt="A country"> |

## Features

- Search by country or capital. It follows the rules of the language, so `İ` finds `i` in Turkish
- English and Turkish, chosen by the language of the phone. The names of the countries come from Android itself
- Flags from [flagcdn.com](https://flagcdn.com)

## How it is built

The countries are in [`countries.json`](app/src/main/assets/countries.json), which is read with kotlinx.serialization. To add one, add a line with its two-letter code. The model and the search are in [`Country`](app/src/main/java/com/halil/ozel/ulkeler/Country.kt), the two screens in [`MainActivity`](app/src/main/java/com/halil/ozel/ulkeler/MainActivity.kt), and Coil loads the flags.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/Ulkeler.git
cd Ulkeler
./gradlew installDebug
```
