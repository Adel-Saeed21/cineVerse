package com.example.cinaverse.features.movieDetails.domain.model

data class MovieDetails(
    val id: Int,
    val title: String,
    val tagline: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String,
    val runtimeMinutes: Int,
    val genres: List<String>,
    val originalLanguage: String,
    val voteAverage: Double,
    val voteCount: Int
)
