package com.example.cinaverse.features.home.presentation.componenets

import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.home.domain.model.Movie
import java.util.Locale
import kotlin.math.roundToInt

private val MovieGenres = mapOf(
    28 to "Action", 12 to "Adventure", 16 to "Animation", 35 to "Comedy",
    80 to "Crime", 99 to "Documentary", 18 to "Drama", 10751 to "Family",
    14 to "Fantasy", 36 to "History", 27 to "Horror", 10402 to "Music",
    9648 to "Mystery", 10749 to "Romance", 878 to "Sci-Fi", 10770 to "TV Movie",
    53 to "Thriller", 10752 to "War", 37 to "Western"
)

private val Months = listOf(
    "JAN", "FEB", "MAR", "APR", "MAY", "JUN",
    "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"
)

val Movie.posterUrl: String?
    get() = posterPath?.let { ApiConstants.POSTER_BASE_URL + it }

val Movie.backdropUrl: String?
    get() = backdropPath?.let { ApiConstants.BACKDROP_BASE_URL + it }

val Movie.year: String
    get() = releaseDate.take(4)

val Movie.rating: Double
    get() = (voteAverage * 10).roundToInt() / 10.0

fun Movie.genresText(limit: Int = 1): String =
    genreIds.mapNotNull { MovieGenres[it] }
        .take(limit)
        .joinToString(", ")

val Movie.formattedReleaseDate: String
    get() {
        val parts = releaseDate.split("-")
        if (parts.size != 3) return releaseDate
        val month = parts[1].toIntOrNull()?.let { Months.getOrNull(it - 1) } ?: return releaseDate
        return "$month ${parts[2].toInt()}, ${parts[0]}"
    }


val Movie.votesText: String
    get() = String.format(Locale.US, "%,d votes", voteCount)

fun Movie.toTopRatedItem() = TopRatedItemUi(
    id = id,
    title = title,
    subtitle = listOf(year, genresText(limit = 2)).filter { it.isNotBlank() }.joinToString(" · "),
    votes = votesText,
    rating = rating,
    imageUrl = posterUrl
)
