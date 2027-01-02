package com.example.cinaverse.features.search.domain.repository

import com.example.cinaverse.features.search.domain.model.MoviePage
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    suspend fun searchMovies(query: String, page: Int): Result<MoviePage>

    /** Latest first. Emits again whenever the list changes. */
    fun observeRecentSearches(): Flow<List<String>>
    suspend fun saveRecentSearch(query: String)
    suspend fun removeRecentSearch(query: String)
    suspend fun clearRecentSearches()
}
