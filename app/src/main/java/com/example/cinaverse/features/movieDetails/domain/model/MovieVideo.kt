package com.example.cinaverse.features.movieDetails.domain.model

data class MovieVideo(
    val id: String,
    val name: String,
    val key: String,
    val site: String,
    val type: String,
    val size: Int,
    val official: Boolean,
    val publishedAt: String,
    val languageCode: String,
    val countryCode: String
)
