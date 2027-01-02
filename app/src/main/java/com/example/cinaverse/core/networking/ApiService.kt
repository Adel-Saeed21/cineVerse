
package com.example.cinaverse.core.networking

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // Trending Movies
    @GET(ApiConstants.TRENDING_MOVIES)
    suspend fun getTrendingMovies(
        @Path("time_window") timeWindow: String,
        @Query("page") page: Int = 1
    )

    // Search Movies
    @GET(ApiConstants.SEARCH_MOVIE)
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("page") page: Int = 1
    )

    // Movie Details
    @GET(ApiConstants.MOVIE_DETAILS)
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int
    )
    // Movie Genres
    @GET(ApiConstants.MOVIE_GENRES)
    suspend fun getMovieGenres()

    // Discover Movies
    @GET(ApiConstants.DISCOVER_MOVIES)
    suspend fun discoverMovies(
        @Query("with_genres") genreId: Int,
        @Query("page") page: Int = 1
    )
}
