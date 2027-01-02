package com.example.cinaverse.features.watchlist.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinaverse.core.networking.ApiConstants
import com.example.cinaverse.features.watchlist.domain.model.WatchlistMovie
import com.example.cinaverse.features.watchlist.domain.usecase.ObserveWatchlist
import com.example.cinaverse.features.watchlist.domain.usecase.RemoveFromWatchlist
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class WatchlistViewModel @Inject constructor(
    observeWatchlist: ObserveWatchlist,
    private val removeFromWatchlist: RemoveFromWatchlist
) : ViewModel() {

    /** Null until the database has answered, so the empty message does not flash first. */
    val movies: StateFlow<List<WatchlistItem>?> = observeWatchlist()
        .map { watchlist -> watchlist.map { it.toItem() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun onRemoveClick(movieId: Int) {
        viewModelScope.launch { removeFromWatchlist(movieId) }
    }
}

private fun WatchlistMovie.toItem() = WatchlistItem(
    id = id,
    title = title,
    rating = (voteAverage * 10).roundToInt() / 10.0,
    year = releaseDate.take(4),
    posterUrl = posterPath?.let { ApiConstants.POSTER_BASE_URL + it }
)
