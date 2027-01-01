package com.example.cinaverse.features.movieDetails.data.model

import com.google.gson.annotations.SerializedName

data class MovieCreditsResponseDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("cast")
    val cast: List<CastMemberDto>
)

data class CastMemberDto(
    // Unique per role, unlike the person's id.
    @SerializedName("credit_id")
    val creditId: String,

    @SerializedName("name")
    val name: String,

    @SerializedName("character")
    val character: String?,

    @SerializedName("profile_path")
    val profilePath: String?
)
