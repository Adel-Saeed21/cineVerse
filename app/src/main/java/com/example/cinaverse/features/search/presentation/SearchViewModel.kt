package com.example.cinaverse.features.search.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.loadSection
import com.example.cinaverse.core.ui.toUserMessage
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.usecase.GetPopularMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTrendingMoviesUseCase
import com.example.cinaverse.features.search.domain.usecase.ClearRecentSearches
import com.example.cinaverse.features.search.domain.usecase.ObserveRecentSearches
import com.example.cinaverse.features.search.domain.usecase.RemoveRecentSearch
import com.example.cinaverse.features.search.domain.usecase.SaveRecentSearch
import com.example.cinaverse.features.search.domain.usecase.SearchMovies
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Waits for a pause in typing, instead of sending a request for every letter. */
private const val TYPING_PAUSE_MILLIS = 300L

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchMovies: SearchMovies,
    private val getTrendingMovies: GetTrendingMoviesUseCase,
    private val getPopularMovies: GetPopularMoviesUseCase,
    private val observeRecentSearches: ObserveRecentSearches,
    private val saveRecentSearch: SaveRecentSearch,
    private val removeRecentSearch: RemoveRecentSearch,
    private val clearRecentSearches: ClearRecentSearches
) : ViewModel() {

    /** Kept outside [uiState]: a text field needs its new text immediately, or letters get lost. */
    var query by mutableStateOf("")
        private set

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadTrending()
        loadSection(_uiState, { getPopularMovies() }) { copy(popular = it) }
        viewModelScope.launch {
            observeRecentSearches().collect { searches ->
                _uiState.update { it.copy(recentSearches = searches) }
            }
        }
    }

    fun onQueryChange(newQuery: String) {
        if (newQuery == query) return
        query = newQuery
        cancelSearch()
        _uiState.update { it.copy(isSubmitted = false) }

        val text = newQuery.trim()
        when {
            text.isEmpty() -> _uiState.update { it.copy(results = SectionState.Loading) }
            text != loadedResults?.query -> searchJob = viewModelScope.launch {
                // The previous matches stay on screen until the new ones arrive.
                if (loadedResults == null) {
                    _uiState.update { it.copy(results = SectionState.Loading) }
                }
                delay(TYPING_PAUSE_MILLIS)
                loadFirstPage(text)
            }
        }
    }

    /** Shows all results for the current text. Also used to try again after an error. */
    fun onSubmit() {
        val text = query.trim()
        if (text.isEmpty()) return
        saveAsRecent(text)
        _uiState.update { it.copy(isSubmitted = true) }
        if (text == loadedResults?.query) return

        cancelSearch()
        _uiState.update { it.copy(results = SectionState.Loading) }
        searchJob = viewModelScope.launch { loadFirstPage(text) }
    }

    fun onRecentSearchClick(search: String) {
        onQueryChange(search)
        onSubmit()
    }

    /** Opening one of the top matches counts as a search too. */
    fun onMovieOpened() {
        val text = query.trim()
        if (text.isNotEmpty()) saveAsRecent(text)
    }

    fun onRemoveRecentClick(search: String) {
        viewModelScope.launch { removeRecentSearch(search) }
    }

    fun onClearRecentClick() {
        viewModelScope.launch { clearRecentSearches() }
    }

    fun loadTrending() {
        loadSection(_uiState, { getTrendingMovies(TimeWindow.DAY) }) { copy(trending = it) }
    }

    fun loadMore() {
        val current = loadedResults ?: return
        if (current.isLoadingMore || !current.hasMore) return
        updateResults { copy(isLoadingMore = true, hasLoadMoreFailed = false) }

        searchJob = viewModelScope.launch {
            searchMovies(current.query, current.page + 1)
                .onSuccess { next ->
                    updateResults {
                        copy(
                            // A movie can move to the next page between two requests.
                            movies = (movies + next.movies).distinctBy { it.id },
                            page = next.page,
                            totalPages = next.totalPages,
                            isLoadingMore = false
                        )
                    }
                }
                .onFailure {
                    updateResults { copy(isLoadingMore = false, hasLoadMoreFailed = true) }
                }
        }
    }

    private val loadedResults: SearchResults?
        get() = (_uiState.value.results as? SectionState.Success)?.data

    private suspend fun loadFirstPage(text: String) {
        val results = searchMovies(text).fold(
            onSuccess = {
                SectionState.Success(
                    SearchResults(
                        query = text,
                        movies = it.movies.distinctBy { movie -> movie.id },
                        page = it.page,
                        totalPages = it.totalPages,
                        totalResults = it.totalResults
                    )
                )
            },
            onFailure = { SectionState.Error(it.toUserMessage()) }
        )
        _uiState.update { it.copy(results = results) }
    }

    /** Stops the running request, so a late answer cannot replace newer results. */
    private fun cancelSearch() {
        searchJob?.cancel()
        updateResults { copy(isLoadingMore = false) }
    }

    private fun updateResults(change: SearchResults.() -> SearchResults) {
        _uiState.update { state ->
            val results = (state.results as? SectionState.Success)?.data ?: return@update state
            state.copy(results = SectionState.Success(results.change()))
        }
    }

    private fun saveAsRecent(text: String) {
        viewModelScope.launch { saveRecentSearch(text) }
    }
}
