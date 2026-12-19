package com.example.cinaverse.features.home.data.datasource.remote

import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface HomeApiService {

    @GET(ApiConstants.TRENDING_MOVIES)
    suspend fun getTrendingMovies(
        @Path("time_window") timeWindow: String,
        @Query("page") page: Int = 1
    ): MovieListResponseDto

    // Popular Movies
    @GET(ApiConstants.POPULAR_MOVIES)
    suspend fun getPopularMovies(
        @Query("page") page: Int = 1
    ): MovieListResponseDto

    // Top Rated Movies
    @GET(ApiConstants.TOP_RATED_MOVIES)
    suspend fun getTopRatedMovies(
        @Query("page") page: Int = 1
    ): MovieListResponseDto

    // Upcoming Movies
    @GET(ApiConstants.UPCOMING_MOVIES)
    suspend fun getUpcomingMovies(
        @Query("page") page: Int = 1
    ):MovieListResponseDto

    // Now Playing Movies
    @GET(ApiConstants.NOW_PLAYING_MOVIES)
    suspend fun getNowPlayingMovies(
        @Query("page") page: Int = 1
    ):MovieListResponseDto
}