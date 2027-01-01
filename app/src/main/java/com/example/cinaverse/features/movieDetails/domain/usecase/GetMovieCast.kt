package com.example.cinaverse.features.movieDetails.domain.usecase

import com.example.cinaverse.features.movieDetails.domain.model.CastMember
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import javax.inject.Inject

class GetMovieCast @Inject constructor(
    private val movieDetailsRepo: MovieDetailsRepo
) {
    suspend operator fun invoke(movieId: Int): Result<List<CastMember>> =
        movieDetailsRepo.getCast(movieId)
}
