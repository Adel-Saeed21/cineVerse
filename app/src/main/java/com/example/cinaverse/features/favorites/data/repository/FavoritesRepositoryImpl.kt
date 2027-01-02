package com.example.cinaverse.features.favorites.data.repository

import com.example.cinaverse.features.favorites.data.local.FavoriteDao
import com.example.cinaverse.features.favorites.data.local.toDomain
import com.example.cinaverse.features.favorites.data.local.toEntity
import com.example.cinaverse.features.favorites.domain.model.FavoriteMovie
import com.example.cinaverse.features.favorites.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FavoritesRepositoryImpl @Inject constructor(
    private val dao: FavoriteDao
) : FavoritesRepository {

    override fun observeFavorites(): Flow<List<FavoriteMovie>> =
        dao.observeAll().map { favorites -> favorites.map { it.toDomain() } }

    override fun observeIsFavorite(movieId: Int): Flow<Boolean> =
        dao.observeExists(movieId).distinctUntilChanged()

    override suspend fun addFavorite(movie: FavoriteMovie) =
        dao.save(movie.toEntity(addedAt = System.currentTimeMillis()))

    override suspend fun removeFavorite(movieId: Int) = dao.delete(movieId)
}
