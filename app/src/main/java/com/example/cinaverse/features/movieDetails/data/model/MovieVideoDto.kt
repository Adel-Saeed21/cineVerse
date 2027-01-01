package com.example.cinaverse.features.movieDetails.data.model

import com.google.gson.annotations.SerializedName

data class MovieVideoDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("iso_639_1")
    val languageCode: String?,

    @SerializedName("iso_3166_1")
    val countryCode: String?,

    @SerializedName("name")
    val name: String,

    @SerializedName("key")
    val key: String,

    @SerializedName("site")
    val site: String,

    @SerializedName("size")
    val size: Int,

    @SerializedName("type")
    val type: String,

    @SerializedName("official")
    val official: Boolean,

    @SerializedName("published_at")
    val publishedAt: String?
)
