package com.example.cinaverse.features.movieDetails.data.mapper

import com.example.cinaverse.features.movieDetails.data.model.MovieDetailsDto
import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails

fun MovieDetailsDto.toDomain(): MovieDetails = MovieDetails(
    id = id,
    title = title,
    tagline = tagline.orEmpty(),
    overview = overview.orEmpty(),
    posterPath = posterPath,
    backdropPath = backdropPath,
    releaseDate = releaseDate.orEmpty(),
    runtimeMinutes = runtime ?: 0,
    genres = genres.orEmpty().map { it.name },
    originalLanguage = originalLanguage,
    voteAverage = voteAverage,
    voteCount = voteCount
)
