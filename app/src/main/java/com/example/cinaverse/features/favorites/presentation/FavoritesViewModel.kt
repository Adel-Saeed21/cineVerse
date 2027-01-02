package com.example.cinaverse.features.favorites.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.favorites.domain.model.FavoriteMovie
import com.example.cinaverse.features.favorites.domain.usecase.ObserveFavorites
import com.example.cinaverse.features.favorites.domain.usecase.RemoveFavorite
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    observeFavorites: ObserveFavorites,
    private val removeFavorite: RemoveFavorite
) : ViewModel() {

    /** Null until the database has answered, so the empty message does not flash first. */
    val movies: StateFlow<List<FavoriteItem>?> = observeFavorites()
        .map { favorites -> favorites.map { it.toItem() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun onRemoveClick(movieId: Int) {
        viewModelScope.launch { removeFavorite(movieId) }
    }
}

private fun FavoriteMovie.toItem() = FavoriteItem(
    id = id,
    title = title,
    rating = (voteAverage * 10).roundToInt() / 10.0,
    year = releaseDate.take(4),
    posterUrl = posterPath?.let { ApiConstants.POSTER_BASE_URL + it }
)
