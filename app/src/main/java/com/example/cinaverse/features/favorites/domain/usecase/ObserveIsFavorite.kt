package com.example.cinaverse.features.favorites.domain.usecase

import com.example.cinaverse.features.favorites.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveIsFavorite @Inject constructor(
    private val repository: FavoritesRepository
) {
    operator fun invoke(movieId: Int): Flow<Boolean> = repository.observeIsFavorite(movieId)
}
