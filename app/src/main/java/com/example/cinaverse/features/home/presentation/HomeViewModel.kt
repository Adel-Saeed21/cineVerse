package com.example.cinaverse.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.domain.usecase.GetNowPlayingMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetPopularMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTopRatedMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetTrendingMoviesUseCase
import com.example.cinaverse.features.home.domain.usecase.GetUpcomingMoviesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(

    private val getTrendingMovies: GetTrendingMoviesUseCase,
    private val getPopularMovies: GetPopularMoviesUseCase,
    private val getTopRatedMovies: GetTopRatedMoviesUseCase,
    private val getUpcomingMovies: GetUpcomingMoviesUseCase,
    private val getNowPlayingMovies: GetNowPlayingMoviesUseCase
) : ViewModel(){
private val _uiState= MutableStateFlow(HomeUiState())
    val uiState=_uiState.asStateFlow()


    init {
        loadHome()
    }

    fun loadHome() {
        loadTrending(_uiState.value.timeWindow)
        loadSection({ getPopularMovies() }) { copy(popular = it) }
        loadSection({ getTopRatedMovies() }) { copy(topRated = it) }
        loadSection({ getUpcomingMovies() }) { copy(upcoming = it) }
        loadSection({ getNowPlayingMovies() }) { copy(nowPlaying = it) }
    }

    fun loadTrending(timeWindow: TimeWindow) {
        _uiState.update { it.copy(timeWindow = timeWindow) }
        loadSection({ getTrendingMovies(timeWindow) }) { copy(trending = it) }
    }

    private fun loadSection(
        fetch: suspend () -> Result<List<Movie>>,
        reduce: HomeUiState.(SectionState<List<Movie>>) -> HomeUiState
    ) {
        viewModelScope.launch {
            _uiState.update { it.reduce(SectionState.Loading) }
            val result = fetch().fold(
                onSuccess = { SectionState.Success(it) },
                onFailure = { SectionState.Error(it.message ?: "Something went wrong") }
            )
            _uiState.update { it.reduce(result) }
        }
    }
}