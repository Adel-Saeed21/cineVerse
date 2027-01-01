package com.example.cinaverse.features.movieDetails.domain.usecase

import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import javax.inject.Inject

/** Returns YouTube trailers, then teasers, with official videos first in each group. */
class GetMovieTrailers @Inject constructor(
    private val movieDetailsRepo: MovieDetailsRepo
) {
    suspend operator fun invoke(movieId: Int): Result<List<MovieVideo>> =
        movieDetailsRepo.getTrailers(movieId).map { videos ->
            videos
                .filter { it.site == "YouTube" && it.type in listOf("Trailer", "Teaser") }
                .sortedWith(
                    compareByDescending<MovieVideo> { it.type == "Trailer" }
                        .thenByDescending { it.official }
                )
        }
}
