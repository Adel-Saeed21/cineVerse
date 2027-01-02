package com.example.cinaverse.features.favorites.presentation

/** What the favorites screen needs to draw one movie. */
data class FavoriteItem(
    val id: Int,
    val title: String,
    val rating: Double,
    val year: String,
    val posterUrl: String?
)
