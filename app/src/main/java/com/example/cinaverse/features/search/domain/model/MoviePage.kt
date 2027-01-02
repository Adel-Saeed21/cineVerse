package com.example.cinaverse.features.search.domain.model

import com.example.cinaverse.features.home.domain.model.Movie

/** One page of search results. */
data class MoviePage(
    val movies: List<Movie>,
    val page: Int,
    val totalPages: Int,
    val totalResults: Int
)
