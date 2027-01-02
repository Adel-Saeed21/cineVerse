package com.example.cinaverse.features.favorites.domain.repository

import com.example.cinaverse.features.favorites.domain.model.FavoriteMovie
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    /** Most recently added first. Emits again whenever the list changes. */
    fun observeFavorites(): Flow<List<FavoriteMovie>>
    fun observeIsFavorite(movieId: Int): Flow<Boolean>
    suspend fun addFavorite(movie: FavoriteMovie)
    suspend fun removeFavorite(movieId: Int)
}
