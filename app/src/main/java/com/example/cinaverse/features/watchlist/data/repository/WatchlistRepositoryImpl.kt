package com.example.cinaverse.features.watchlist.data.repository

import com.example.cinaverse.features.watchlist.data.local.WatchlistDao
import com.example.cinaverse.features.watchlist.data.local.toDomain
import com.example.cinaverse.features.watchlist.data.local.toEntity
import com.example.cinaverse.features.watchlist.domain.model.WatchlistMovie
import com.example.cinaverse.features.watchlist.domain.repository.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WatchlistRepositoryImpl @Inject constructor(
    private val dao: WatchlistDao
) : WatchlistRepository {

    override fun observeWatchlist(): Flow<List<WatchlistMovie>> =
        dao.observeAll().map { watchlist -> watchlist.map { it.toDomain() } }

    override fun observeIsInWatchlist(movieId: Int): Flow<Boolean> =
        dao.observeExists(movieId).distinctUntilChanged()

    override suspend fun addToWatchlist(movie: WatchlistMovie) =
        dao.save(movie.toEntity(addedAt = System.currentTimeMillis()))

    override suspend fun removeFromWatchlist(movieId: Int) = dao.delete(movieId)
}
