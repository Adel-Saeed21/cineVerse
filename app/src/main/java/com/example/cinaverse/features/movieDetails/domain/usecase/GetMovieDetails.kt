package com.example.cinaverse.features.movieDetails.domain.usecase

import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import javax.inject.Inject

class GetMovieDetails @Inject constructor(
    private val movieDetailsRepo: MovieDetailsRepo
) {
    suspend operator fun invoke(movieId: Int): Result<MovieDetails> =
        movieDetailsRepo.getMovieDetails(movieId)
}
