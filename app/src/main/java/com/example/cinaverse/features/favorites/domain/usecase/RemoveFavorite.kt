package com.example.cinaverse.features.favorites.domain.usecase

import com.example.cinaverse.features.favorites.domain.repository.FavoritesRepository
import javax.inject.Inject

class RemoveFavorite @Inject constructor(
    private val repository: FavoritesRepository
) {
    suspend operator fun invoke(movieId: Int) = repository.removeFavorite(movieId)
}
