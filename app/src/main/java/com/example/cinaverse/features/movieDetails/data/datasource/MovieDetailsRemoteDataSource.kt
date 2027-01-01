package com.example.cinaverse.features.movieDetails.data.datasource

import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import com.example.cinaverse.features.movieDetails.data.model.MovieCreditsResponseDto
import com.example.cinaverse.features.movieDetails.data.model.MovieDetailsDto
import com.example.cinaverse.features.movieDetails.data.model.MovieVideosResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieDetailsRemoteDataSource {
    // Movie Details
    @GET(ApiConstants.MOVIE_DETAILS)
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int
    ): MovieDetailsDto

    @GET(ApiConstants.SIMILAR_MOVIES)
    suspend fun getSimilarMovies(
        @Path("movie_id")movieId:Int
    ) : MovieListResponseDto

    @GET(ApiConstants.RECOMMENDATION)
    suspend fun getRecommendationMovies(
        @Path("movie_id")movieId:Int
    ) : MovieListResponseDto

    @GET(ApiConstants.VIDEO_TRAILER)
    suspend fun getTrailer(
        @Path("movie_id")movieId:Int
    ): MovieVideosResponseDto

    @GET(ApiConstants.MOVIE_CREDITS)
    suspend fun getCredits(
        @Path("movie_id") movieId: Int
    ): MovieCreditsResponseDto

}



