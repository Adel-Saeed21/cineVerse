package com.example.cinaverse.features.watchlist.domain.usecase

import com.example.cinaverse.features.watchlist.domain.repository.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveIsInWatchlist @Inject constructor(
    private val repository: WatchlistRepository
) {
    operator fun invoke(movieId: Int): Flow<Boolean> = repository.observeIsInWatchlist(movieId)
}
