package com.example.cinaverse.features.search.data.datasource

import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchApiService {

    @GET(ApiConstants.SEARCH_MOVIE)
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("page") page: Int
    ): MovieListResponseDto
}
