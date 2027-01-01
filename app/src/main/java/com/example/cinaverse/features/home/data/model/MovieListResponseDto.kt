package com.example.cinaverse.features.home.data.model

import com.google.gson.annotations.SerializedName


data class MovieListResponseDto(
    @SerializedName("page")
    val page: Int,
    @SerializedName("results")
    val results: List<MovieDto>,
    @SerializedName("total_pages")
    val totalPages: Int,
    @SerializedName("total_results")
    val totalResults: Int
)
