package com.example.cinaverse.features.watchlist.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinaverse.core.ui.components.SavedMovieCard
import com.example.cinaverse.features.watchlist.presentation.components.EmptyWatchlist
import com.example.cinaverse.features.watchlist.presentation.components.WatchlistHeader
import com.example.cinaverse.ui.theme.CineBlack

private val ScreenPadding = 24.dp
private const val COLUMN_COUNT = 3

@Composable
fun WatchlistScreen(
    onMovieClick: (Int) -> Unit,
    onExploreClick: () -> Unit,
    onTrendingClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: WatchlistViewModel = hiltViewModel()
) {
    val movies by viewModel.movies.collectAsStateWithLifecycle()

    WatchlistContent(
        movies = movies,
        onMovieClick = onMovieClick,
        onExploreClick = onExploreClick,
        onTrendingClick = onTrendingClick,
        onRemoveClick = viewModel::onRemoveClick,
        modifier = modifier
    )
}

/** [movies] is null while the saved list is still being read. */
@Composable
private fun WatchlistContent(
    movies: List<WatchlistItem>?,
    onMovieClick: (Int) -> Unit,
    onExploreClick: () -> Unit,
    onTrendingClick: () -> Unit,
    onRemoveClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
            .statusBarsPadding()
    ) {
        WatchlistHeader(
            movieCount = movies?.size,
            modifier = Modifier.padding(
                start = ScreenPadding,
                top = 16.dp,
                end = ScreenPadding,
                bottom = 8.dp
            )
        )

        if (movies != null && movies.isEmpty()) {
            EmptyWatchlist(
                onExploreClick = onExploreClick,
                onTrendingClick = onTrendingClick,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenPadding, vertical = 40.dp)
            )
        } else if (movies != null) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(COLUMN_COUNT),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = ScreenPadding,
                    top = 12.dp,
                    end = ScreenPadding,
                    bottom = 24.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                items(movies, key = { it.id }) { movie ->
                    SavedMovieCard(
                        title = movie.title,
                        rating = movie.rating,
                        year = movie.year,
                        posterUrl = movie.posterUrl,
                        removeDescription = "Remove ${movie.title} from watchlist",
                        onClick = { onMovieClick(movie.id) },
                        onRemoveClick = { onRemoveClick(movie.id) },
                        modifier = Modifier.animateItem()
                    )
                }
            }
        }
    }
}

private val previewMovies = listOf(
    WatchlistItem(1, "The Last Meridian", 8.4, "2026", null),
    WatchlistItem(2, "Northern Hollow", 7.9, "2025", null),
    WatchlistItem(3, "Paper Kingdoms", 8.1, "2026", null),
    WatchlistItem(4, "Lantern Year", 8.3, "2024", null),
    WatchlistItem(5, "Midnight Ledger", 8.0, "2025", null),
    WatchlistItem(6, "A Sparrow in Winter", 8.5, "2004", null)
)

@Composable
private fun WatchlistPreview(movies: List<WatchlistItem>) {
    WatchlistContent(
        movies = movies,
        onMovieClick = {},
        onExploreClick = {},
        onTrendingClick = {},
        onRemoveClick = {}
    )
}

@Preview(name = "Saved movies", widthDp = 360, heightDp = 740)
@Composable
private fun WatchlistScreenPreview() {
    WatchlistPreview(movies = previewMovies)
}

@Preview(name = "Empty", widthDp = 360, heightDp = 740)
@Composable
private fun WatchlistScreenEmptyPreview() {
    WatchlistPreview(movies = emptyList())
}
