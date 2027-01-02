package com.example.cinaverse.features.watchlist.domain.usecase

import com.example.cinaverse.features.watchlist.domain.model.WatchlistMovie
import com.example.cinaverse.features.watchlist.domain.repository.WatchlistRepository
import javax.inject.Inject

class AddToWatchlist @Inject constructor(
    private val repository: WatchlistRepository
) {
    suspend operator fun invoke(movie: WatchlistMovie) = repository.addToWatchlist(movie)
}
