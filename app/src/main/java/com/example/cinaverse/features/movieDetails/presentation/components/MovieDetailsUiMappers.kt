package com.example.cinaverse.features.movieDetails.presentation.components

import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.movieDetails.domain.model.CastMember
import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo
import java.util.Locale

// Shown when TMDB has no value.
private const val NO_VALUE = "–"

private val Months = listOf(
    "Jan", "Feb", "Mar", "Apr", "May", "Jun",
    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
)

val MovieDetails.posterUrl: String?
    get() = posterPath?.let { ApiConstants.POSTER_BASE_URL + it }

val MovieDetails.backdropUrl: String?
    get() = backdropPath?.let { ApiConstants.BACKDROP_BASE_URL + it }

val MovieDetails.ratingText: String
    get() = if (voteCount == 0) NO_VALUE else String.format(Locale.US, "%.1f", voteAverage)

/** "950 votes" or "12.4K votes" */
val MovieDetails.votesText: String
    get() = if (voteCount < 1000) {
        "$voteCount votes"
    } else {
        String.format(Locale.US, "%.1fK votes", voteCount / 1000.0)
    }

/** "2h 28m" */
val MovieDetails.runtimeText: String
    get() {
        val hours = runtimeMinutes / 60
        val minutes = runtimeMinutes % 60
        return when {
            runtimeMinutes <= 0 -> NO_VALUE
            hours == 0 -> "${minutes}m"
            minutes == 0 -> "${hours}h"
            else -> "${hours}h ${minutes}m"
        }
    }

/** "Mar 13", from "2026-03-13" */
val MovieDetails.releaseDay: String
    get() {
        val parts = releaseDate.split("-").mapNotNull { it.toIntOrNull() }
        if (parts.size != 3) return NO_VALUE
        val month = Months.getOrNull(parts[1] - 1) ?: return NO_VALUE
        return "$month ${parts[2]}"
    }

val MovieDetails.releaseYear: String
    get() = releaseDate.take(4).ifBlank { "Release" }

val MovieDetails.languageCode: String
    get() = originalLanguage.uppercase(Locale.US)

val MovieDetails.languageName: String
    get() = Locale.forLanguageTag(originalLanguage).getDisplayLanguage(Locale.ENGLISH)

val CastMember.profileUrl: String?
    get() = profilePath?.let { ApiConstants.PROFILE_BASE_URL + it }

/** "MO", from "Maya Okafor" */
val CastMember.initials: String
    get() = name.split(" ")
        .filter { it.isNotBlank() }
        .let { if (it.size > 2) listOf(it.first(), it.last()) else it }
        .joinToString("") { it.take(1).uppercase() }

val MovieVideo.youtubeUrl: String
    get() = "https://www.youtube.com/watch?v=$key"

val MovieVideo.thumbnailUrl: String
    get() = "https://img.youtube.com/vi/$key/hqdefault.jpg"
