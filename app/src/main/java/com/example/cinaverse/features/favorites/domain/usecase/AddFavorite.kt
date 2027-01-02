package com.example.cinaverse.features.favorites.domain.usecase

import com.example.cinaverse.features.favorites.domain.model.FavoriteMovie
import com.example.cinaverse.features.favorites.domain.repository.FavoritesRepository
import javax.inject.Inject

class AddFavorite @Inject constructor(
    private val repository: FavoritesRepository
) {
    suspend operator fun invoke(movie: FavoriteMovie) = repository.addFavorite(movie)
}
