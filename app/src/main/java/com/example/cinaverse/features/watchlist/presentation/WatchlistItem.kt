package com.example.cinaverse.features.watchlist.presentation

/** What the watchlist needs to draw one saved movie. */
data class WatchlistItem(
    val id: Int,
    val title: String,
    val rating: Double,
    val year: String,
    val posterUrl: String?
)
