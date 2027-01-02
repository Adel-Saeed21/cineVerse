package com.example.cinaverse.features.explore.presentation

import androidx.lifecycle.ViewModel
import com.example.cinaverse.core.ui.loadSection
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.usecase.GetPopularMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTopRatedMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTrendingMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/** Shows the same movie lists as Home, so it shares Home's use cases and their cache. */
@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val getTrendingMovies: GetTrendingMoviesUseCase,
    private val getTopRatedMovies: GetTopRatedMoviesUseCase,
    private val getPopularMovies: GetPopularMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState = _uiState.asStateFlow()

    private var trendingJob: Job? = null

    init {
        loadTrending()
        loadTopRated()
        loadPopular()
    }

    fun onTimeWindowClick(timeWindow: TimeWindow) {
        if (timeWindow == _uiState.value.timeWindow) return
        _uiState.update { it.copy(timeWindow = timeWindow) }
        loadTrending()
    }

    fun loadTrending() {
        val timeWindow = _uiState.value.timeWindow
        // Otherwise a slow answer for the previous choice could replace this one.
        trendingJob?.cancel()
        trendingJob = loadSection(_uiState, { getTrendingMovies(timeWindow) }) {
            copy(trending = it)
        }
    }

    fun loadTopRated() {
        loadSection(_uiState, { getTopRatedMovies() }) { copy(topRated = it) }
    }

    fun loadPopular() {
        loadSection(_uiState, { getPopularMovies() }) { copy(popular = it) }
    }
}
