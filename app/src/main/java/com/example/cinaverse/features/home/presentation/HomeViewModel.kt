package com.example.cinaverse.features.home.presentation

import androidx.lifecycle.ViewModel
import com.example.cinaverse.core.ui.loadSection
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.usecase.GetNowPlayingMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetPopularMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTopRatedMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTrendingMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetUpcomingMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTrendingMovies: GetTrendingMoviesUseCase,
    private val getPopularMovies: GetPopularMoviesUseCase,
    private val getTopRatedMovies: GetTopRatedMoviesUseCase,
    private val getUpcomingMovies: GetUpcomingMoviesUseCase,
    private val getNowPlayingMovies: GetNowPlayingMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadHome()
    }

    fun loadHome() {
        loadTrending()
        loadPopular()
        loadTopRated()
        loadUpcoming()
        loadNowPlaying()
    }

    fun loadPopular() = loadSection(_uiState, { getPopularMovies() }) { copy(popular = it) }

    fun loadTopRated() = loadSection(_uiState, { getTopRatedMovies() }) { copy(topRated = it) }

    fun loadUpcoming() = loadSection(_uiState, { getUpcomingMovies() }) { copy(upcoming = it) }

    fun loadNowPlaying() = loadSection(_uiState, { getNowPlayingMovies() }) { copy(nowPlaying = it) }

    fun loadTrending(timeWindow: TimeWindow = _uiState.value.timeWindow) {
        _uiState.update { it.copy(timeWindow = timeWindow) }
        loadSection(_uiState, { getTrendingMovies(timeWindow) }) { copy(trending = it) }
    }
}
