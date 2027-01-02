package com.example.cinaverse.features.search.domain.usecase

import com.example.cinaverse.features.search.domain.model.MoviePage
import com.example.cinaverse.features.search.domain.repository.SearchRepository
import javax.inject.Inject

class SearchMovies @Inject constructor(
    private val repository: SearchRepository
) {
    suspend operator fun invoke(query: String, page: Int = 1): Result<MoviePage> =
        repository.searchMovies(query, page)
}
