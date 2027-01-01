package com.example.cinaverse.features.movieDetails.domain.repository

import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.movieDetails.domain.model.CastMember
import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo

interface MovieDetailsRepo {
    suspend fun getMovieDetails(movieId: Int): Result<MovieDetails>
    suspend fun  getSimilarMovie(movieId:Int): Result<List<Movie>>
    suspend fun getRecommendations(movieId: Int): Result<List<Movie>>
    suspend fun getTrailers(movieId:Int): Result<List<MovieVideo>>
    suspend fun getCast(movieId: Int): Result<List<CastMember>>

}
