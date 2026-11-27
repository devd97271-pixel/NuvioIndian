package com.nuvio.app.features.tmdb

// Age rating always comes from India (IN).
// If TMDB has no India certification for a title, no rating is shown.
internal fun preferredAgeRatingRegions(normalizedLanguage: String): List<String> = listOf("IN")
