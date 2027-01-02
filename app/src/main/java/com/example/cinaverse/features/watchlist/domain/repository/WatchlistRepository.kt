package com.example.cinaverse.features.watchlist.domain.repository

import com.example.cinaverse.features.watchlist.domain.model.WatchlistMovie
import kotlinx.coroutines.flow.Flow

interface WatchlistRepository {
    /** Most recently added first. Emits again whenever the list changes. */
    fun observeWatchlist(): Flow<List<WatchlistMovie>>
    fun observeIsInWatchlist(movieId: Int): Flow<Boolean>
    suspend fun addToWatchlist(movie: WatchlistMovie)
    suspend fun removeFromWatchlist(movieId: Int)
}
