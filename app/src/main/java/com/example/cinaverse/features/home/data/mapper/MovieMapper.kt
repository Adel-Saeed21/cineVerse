package com.example.cinaverse.features.home.data.mapper

import com.example.cinaverse.features.home.data.model.MovieDto
import com.example.cinaverse.features.home.domain.model.Movie

fun MovieDto.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        originalTitle = originalTitle,
        originalLanguage = originalLanguage,
        overview = overview,
        posterPath = posterPath,
        backdropPath = backdropPath,
        releaseDate = releaseDate.orEmpty(),
        genreIds = genreIds,
        popularity = popularity,
        voteAverage = voteAverage,
        voteCount = voteCount,
        adult = adult,
        video = video,
        mediaType = mediaType
    )
}

fun List<MovieDto>.toDomain(): List<Movie> = map { it.toDomain() }