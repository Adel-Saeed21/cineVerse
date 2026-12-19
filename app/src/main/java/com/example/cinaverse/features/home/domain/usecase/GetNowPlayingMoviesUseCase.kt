package com.example.cinaverse.features.home.domain.usecase

import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.domain.repository.HomeIRepository

class GetNowPlayingMoviesUseCase(
    private val repository: HomeIRepository
) {
    suspend operator fun invoke(): Result<List<Movie>> = repository.getNowPlayingMovies()
}