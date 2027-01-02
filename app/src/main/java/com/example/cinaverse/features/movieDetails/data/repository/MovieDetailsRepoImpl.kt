package com.example.cinaverse.features.movieDetails.data.repository

import com.example.cinaverse.core.database.cache.CacheFirst
import com.example.cinaverse.core.database.cache.ResponseCache
import com.example.cinaverse.core.networking.safeCall
import com.example.cinaverse.features.home.data.mapper.toDomain
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import com.example.cinaverse.features.movieDetails.data.datasource.MovieDetailsRemoteDataSource
import com.example.cinaverse.features.movieDetails.data.mapper.toDomain
import com.example.cinaverse.features.movieDetails.data.model.MovieCreditsResponseDto
import com.example.cinaverse.features.movieDetails.data.model.MovieDetailsDto
import com.example.cinaverse.features.movieDetails.data.model.MovieVideosResponseDto
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/** Information about a movie rarely changes, so reopening it the same day needs no request. */
private val MovieStrategy = CacheFirst(1, TimeUnit.DAYS)

class MovieDetailsRepoImpl @Inject constructor(
    private val remoteDataSource: MovieDetailsRemoteDataSource,
    private val cache: ResponseCache
) : MovieDetailsRepo {

    override suspend fun getMovieDetails(movieId: Int) =
        safeCall {
            cache.load("movie/$movieId", MovieDetailsDto::class.java, MovieStrategy) {
                remoteDataSource.getMovieDetails(movieId)
            }.toDomain()
        }

    override suspend fun getSimilarMovie(movieId: Int) =
        safeCall {
            cache.load("movie/$movieId/similar", MovieListResponseDto::class.java, MovieStrategy) {
                remoteDataSource.getSimilarMovies(movieId)
            }.results.toDomain()
        }

    override suspend fun getRecommendations(movieId: Int) =
        safeCall {
            cache.load("movie/$movieId/recommendations", MovieListResponseDto::class.java, MovieStrategy) {
                remoteDataSource.getRecommendationMovies(movieId)
            }.results.toDomain()
        }


    override suspend fun getTrailers(movieId: Int) =
        safeCall {
            cache.load("movie/$movieId/videos", MovieVideosResponseDto::class.java, MovieStrategy) {
                remoteDataSource.getTrailer(movieId)
            }.results.toDomain()
        }

    override suspend fun getCast(movieId: Int) =
        safeCall {
            cache.load("movie/$movieId/credits", MovieCreditsResponseDto::class.java, MovieStrategy) {
                remoteDataSource.getCredits(movieId)
            }.cast.map { it.toDomain() }
        }
}
