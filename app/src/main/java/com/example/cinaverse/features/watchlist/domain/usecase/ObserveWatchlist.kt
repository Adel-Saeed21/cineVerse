package com.example.cinaverse.features.watchlist.domain.usecase

import com.example.cinaverse.features.watchlist.domain.model.WatchlistMovie
import com.example.cinaverse.features.watchlist.domain.repository.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveWatchlist @Inject constructor(
    private val repository: WatchlistRepository
) {
    operator fun invoke(): Flow<List<WatchlistMovie>> = repository.observeWatchlist()
}
