package com.example.cinaverse.features.movieDetails.data.repository

import com.example.cinaverse.core.networking.safeCall
import com.example.cinaverse.features.home.data.mapper.toDomain
import com.example.cinaverse.features.movieDetails.data.datasource.MovieDetailsRemoteDataSource
import com.example.cinaverse.features.movieDetails.data.mapper.toDomain
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import javax.inject.Inject

class MovieDetailsRepoImpl @Inject constructor(
    private val remoteDataSource: MovieDetailsRemoteDataSource
) : MovieDetailsRepo {

    override suspend fun getMovieDetails(movieId: Int) =
        safeCall { remoteDataSource.getMovieDetails(movieId).toDomain() }

    override suspend fun getSimilarMovie(movieId: Int) =
        safeCall { remoteDataSource.getSimilarMovies(movieId).results.toDomain() }

    override suspend fun getRecommendations(movieId: Int) =
        safeCall { remoteDataSource.getRecommendationMovies(movieId).results.toDomain() }


    override suspend fun getTrailers(movieId: Int) =
        safeCall { remoteDataSource.getTrailer(movieId).results.toDomain() }

    override suspend fun getCast(movieId: Int) =
        safeCall { remoteDataSource.getCredits(movieId).cast.map { it.toDomain() } }
}
