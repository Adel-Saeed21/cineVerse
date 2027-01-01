package com.example.cinaverse.features.movieDetails.domain.usecase

import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import javax.inject.Inject

class GetSimilarMovies @Inject constructor(
    private val movieDetailsRepo: MovieDetailsRepo
) {
    suspend operator fun invoke(movieId: Int): Result<List<Movie>> =
        movieDetailsRepo.getSimilarMovie(movieId)
}
