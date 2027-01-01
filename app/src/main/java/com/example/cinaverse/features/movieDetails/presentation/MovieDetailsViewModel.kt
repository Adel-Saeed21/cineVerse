package com.example.cinaverse.features.movieDetails.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.cinaverse.core.ui.loadSection
import com.example.cinaverse.features.movieDetails.domain.usecase.GetMovieCast
import com.example.cinaverse.features.movieDetails.domain.usecase.GetMovieDetails
import com.example.cinaverse.features.movieDetails.domain.usecase.GetMovieTrailers
import com.example.cinaverse.features.movieDetails.domain.usecase.GetRecommendations
import com.example.cinaverse.features.movieDetails.domain.usecase.GetSimilarMovies
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getMovieDetails: GetMovieDetails,
    private val getSimilarMovies: GetSimilarMovies,
    private val getRecommendations: GetRecommendations,
    private val getMovieTrailers: GetMovieTrailers,
    private val getMovieCast: GetMovieCast
) : ViewModel() {

    private val movieId: Int = checkNotNull(savedStateHandle[MOVIE_ID_ARG])

    private val _uiState = MutableStateFlow(MovieDetailsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadMovieDetails()
        loadSimilarMovies()
        loadRecommendation()
        loadTrailers()
        loadCast()
    }

    fun loadMovieDetails() =
        loadSection(_uiState, { getMovieDetails(movieId) }) { copy(movie = it) }

    fun loadSimilarMovies() =
        loadSection(_uiState, { getSimilarMovies(movieId) }) { copy(similar = it) }

    fun loadRecommendation() =
        loadSection(_uiState, { getRecommendations(movieId) }) { copy(recommendation = it) }

    fun loadTrailers() =
        loadSection(_uiState, { getMovieTrailers(movieId) }) { copy(videoTrailers = it) }

    fun loadCast() =
        loadSection(_uiState, { getMovieCast(movieId) }) { copy(cast = it) }

    companion object {
        const val MOVIE_ID_ARG = "movieId"
    }
}
