package com.example.cinaverse.features.movieDetails.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.loadSection
import com.example.cinaverse.features.favorites.domain.model.FavoriteMovie
import com.example.cinaverse.features.favorites.domain.usecase.AddFavorite
import com.example.cinaverse.features.favorites.domain.usecase.ObserveIsFavorite
import com.example.cinaverse.features.favorites.domain.usecase.RemoveFavorite
import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails
import com.example.cinaverse.features.movieDetails.domain.usecase.GetMovieCast
import com.example.cinaverse.features.movieDetails.domain.usecase.GetMovieDetails
import com.example.cinaverse.features.movieDetails.domain.usecase.GetMovieTrailers
import com.example.cinaverse.features.movieDetails.domain.usecase.GetRecommendations
import com.example.cinaverse.features.movieDetails.domain.usecase.GetSimilarMovies
import com.example.cinaverse.features.watchlist.domain.model.WatchlistMovie
import com.example.cinaverse.features.watchlist.domain.usecase.AddToWatchlist
import com.example.cinaverse.features.watchlist.domain.usecase.ObserveIsInWatchlist
import com.example.cinaverse.features.watchlist.domain.usecase.RemoveFromWatchlist
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getMovieDetails: GetMovieDetails,
    private val getSimilarMovies: GetSimilarMovies,
    private val getRecommendations: GetRecommendations,
    private val getMovieTrailers: GetMovieTrailers,
    private val getMovieCast: GetMovieCast,
    private val observeIsFavorite: ObserveIsFavorite,
    private val addFavorite: AddFavorite,
    private val removeFavorite: RemoveFavorite,
    private val observeIsInWatchlist: ObserveIsInWatchlist,
    private val addToWatchlist: AddToWatchlist,
    private val removeFromWatchlist: RemoveFromWatchlist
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
        viewModelScope.launch {
            observeIsFavorite(movieId).collect { isFavorite ->
                _uiState.update { it.copy(isFavorite = isFavorite) }
            }
        }
        viewModelScope.launch {
            observeIsInWatchlist(movieId).collect { isInWatchlist ->
                _uiState.update { it.copy(isInWatchlist = isInWatchlist) }
            }
        }
    }

    /** The heart updates by itself once the database has changed. */
    fun onFavoriteClick() {
        val state = _uiState.value
        viewModelScope.launch {
            if (state.isFavorite) {
                removeFavorite(movieId)
            } else {
                // Until the details have loaded there is nothing to save.
                val movie = (state.movie as? SectionState.Success)?.data ?: return@launch
                addFavorite(movie.toFavorite())
            }
        }
    }

    /** Like the heart, the button updates by itself once the database has changed. */
    fun onWatchlistClick() {
        val state = _uiState.value
        viewModelScope.launch {
            if (state.isInWatchlist) {
                removeFromWatchlist(movieId)
            } else {
                val movie = (state.movie as? SectionState.Success)?.data ?: return@launch
                addToWatchlist(movie.toWatchlistMovie())
            }
        }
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

private fun MovieDetails.toFavorite() = FavoriteMovie(
    id = id,
    title = title,
    posterPath = posterPath,
    releaseDate = releaseDate,
    voteAverage = voteAverage
)

private fun MovieDetails.toWatchlistMovie() = WatchlistMovie(
    id = id,
    title = title,
    posterPath = posterPath,
    releaseDate = releaseDate,
    voteAverage = voteAverage
)
