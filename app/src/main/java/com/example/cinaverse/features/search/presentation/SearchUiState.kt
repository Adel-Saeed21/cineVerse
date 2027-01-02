package com.example.cinaverse.features.search.presentation

import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.features.home.domain.model.Movie

data class SearchUiState(
    val recentSearches: List<String> = emptyList(),
    val trending: SectionState<List<Movie>> = SectionState.Loading,
    val popular: SectionState<List<Movie>> = SectionState.Loading,
    val results: SectionState<SearchResults> = SectionState.Loading,
    /** False while typing (a few top matches), true once the user asks for all results. */
    val isSubmitted: Boolean = false
)

/** All pages loaded so far for [query]. */
data class SearchResults(
    val query: String,
    val movies: List<Movie>,
    val page: Int,
    val totalPages: Int,
    val totalResults: Int,
    val isLoadingMore: Boolean = false,
    val hasLoadMoreFailed: Boolean = false
) {
    val hasMore: Boolean get() = page < totalPages
}
