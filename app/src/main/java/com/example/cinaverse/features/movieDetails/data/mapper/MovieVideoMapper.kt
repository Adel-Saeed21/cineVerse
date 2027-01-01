package com.example.cinaverse.features.movieDetails.data.mapper

import com.example.cinaverse.features.movieDetails.data.model.MovieVideoDto
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo

fun MovieVideoDto.toDomain(): MovieVideo = MovieVideo(
    id = id,
    name = name,
    key = key,
    site = site,
    type = type,
    size = size,
    official = official,
    publishedAt = publishedAt.orEmpty(),
    languageCode = languageCode.orEmpty(),
    countryCode = countryCode.orEmpty()
)

fun List<MovieVideoDto>.toDomain(): List<MovieVideo> = map { it.toDomain() }
