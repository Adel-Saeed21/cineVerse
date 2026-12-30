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
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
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

    fun loadPopular() = loadSection({ getPopularMovies() }) { copy(popular = it) }

    fun loadTopRated() = loadSection({ getTopRatedMovies() }) { copy(topRated = it) }

    fun loadUpcoming() = loadSection({ getUpcomingMovies() }) { copy(upcoming = it) }

    fun loadNowPlaying() = loadSection({ getNowPlayingMovies() }) { copy(nowPlaying = it) }

    fun loadTrending(timeWindow: TimeWindow = _uiState.value.timeWindow) {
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
                onFailure = { SectionState.Error(it.toUserMessage()) }
            )
            _uiState.update { it.reduce(result) }
        }
    }

    private fun Throwable.toUserMessage(): String = when (this) {
        is IOException -> "Check your internet connection and try again"
        else -> "Something went wrong"
    }
}
