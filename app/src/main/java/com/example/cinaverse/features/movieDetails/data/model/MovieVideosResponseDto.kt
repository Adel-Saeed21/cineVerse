package com.example.cinaverse.features.movieDetails.data.model

import com.google.gson.annotations.SerializedName

data class MovieVideosResponseDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("results")
    val results: List<MovieVideoDto>
)
