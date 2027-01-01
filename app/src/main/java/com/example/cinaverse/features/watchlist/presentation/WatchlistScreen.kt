package com.example.cinaverse.features.watchlist.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.features.watchlist.presentation.components.WatchlistHeader
import com.example.cinaverse.features.watchlist.presentation.components.WatchlistMovieCard
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite

private val ScreenPadding = 24.dp
private const val COLUMN_COUNT = 3

@Composable
fun WatchlistScreen(
    modifier: Modifier = Modifier,
    movies: List<WatchlistItem> = emptyList(),
    onMovieClick: (Int) -> Unit = {},
    onRemoveClick: (Int) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
            .statusBarsPadding()
    ) {
        WatchlistHeader(
            movieCount = movies.size,
            modifier = Modifier.padding(
                start = ScreenPadding,
                top = 16.dp,
                end = ScreenPadding,
                bottom = 8.dp
            )
        )

        if (movies.isEmpty()) {
            EmptyWatchlist()
        } else {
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
                    WatchlistMovieCard(
                        item = movie,
                        onClick = { onMovieClick(movie.id) },
                        onRemoveClick = { onRemoveClick(movie.id) },
                        modifier = Modifier.animateItem()
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyWatchlist() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(ScreenPadding),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.BookmarkBorder,
                contentDescription = null,
                tint = CineRed,
                modifier = Modifier.size(56.dp)
            )
            Text(
                text = "Nothing saved yet",
                color = CineWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Movies you save will show up here.",
                color = CineTextSecondary,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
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

@Preview(name = "Saved movies", widthDp = 360, heightDp = 740)
@Composable
private fun WatchlistScreenPreview() {
    WatchlistScreen(movies = previewMovies)
}

@Preview(name = "Empty", widthDp = 360, heightDp = 740)
@Composable
private fun WatchlistScreenEmptyPreview() {
    WatchlistScreen()
}
