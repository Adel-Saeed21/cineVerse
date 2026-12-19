package com.example.cinaverse.features.home.domain.usecase

import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.domain.repository.HomeIRepository

class GetTrendingMoviesUseCase(
    private val repository: HomeIRepository
) {
    suspend operator fun invoke(
        timeWindow: TimeWindow = TimeWindow.WEEK
    ): Result<List<Movie>> = repository.getTrendingMovies(timeWindow)
}