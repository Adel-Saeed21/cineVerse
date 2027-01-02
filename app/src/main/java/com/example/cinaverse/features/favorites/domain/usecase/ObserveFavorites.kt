package com.example.cinaverse.features.favorites.domain.usecase

import com.example.cinaverse.features.favorites.domain.model.FavoriteMovie
import com.example.cinaverse.features.favorites.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveFavorites @Inject constructor(
    private val repository: FavoritesRepository
) {
    operator fun invoke(): Flow<List<FavoriteMovie>> = repository.observeFavorites()
}
