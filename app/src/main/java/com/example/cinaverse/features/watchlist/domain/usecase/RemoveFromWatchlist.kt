package com.example.cinaverse.features.watchlist.domain.usecase

import com.example.cinaverse.features.watchlist.domain.repository.WatchlistRepository
import javax.inject.Inject

class RemoveFromWatchlist @Inject constructor(
    private val repository: WatchlistRepository
) {
    suspend operator fun invoke(movieId: Int) = repository.removeFromWatchlist(movieId)
}
