package com.example.cinaverse.features.favorites.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinaverse.core.ui.components.SavedMovieCard
import com.example.cinaverse.features.favorites.presentation.components.FavoritesHeader
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite

private val ScreenPadding = 24.dp
private const val COLUMN_COUNT = 3

@Composable
fun FavoritesScreen(
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val movies by viewModel.movies.collectAsStateWithLifecycle()

    FavoritesContent(
        movies = movies,
        onBackClick = onBackClick,
        onMovieClick = onMovieClick,
        onRemoveClick = viewModel::onRemoveClick,
        modifier = modifier
    )
}

/** [movies] is null while the saved list is still being read. */
@Composable
private fun FavoritesContent(
    movies: List<FavoriteItem>?,
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onRemoveClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // This screen opens without the bottom bar, so it handles the navigation bar itself.
    val navigationBarHeight =
        WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
            .statusBarsPadding()
    ) {
        FavoritesHeader(
            movieCount = movies?.size,
            onBackClick = onBackClick,
            modifier = Modifier.padding(
                start = ScreenPadding,
                top = 16.dp,
                end = ScreenPadding,
                bottom = 8.dp
            )
        )

        if (movies != null && movies.isEmpty()) {
            EmptyFavorites()
        } else if (movies != null) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(COLUMN_COUNT),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = ScreenPadding,
                    top = 12.dp,
                    end = ScreenPadding,
                    bottom = 24.dp + navigationBarHeight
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
                        removeDescription = "Remove ${movie.title} from favorites",
                        onClick = { onMovieClick(movie.id) },
                        onRemoveClick = { onRemoveClick(movie.id) },
                        modifier = Modifier.animateItem(),
                        removeIcon = Icons.Filled.Favorite,
                        removeIconTint = CineRed
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyFavorites() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(ScreenPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Icon(
            imageVector = Icons.Filled.FavoriteBorder,
            contentDescription = null,
            tint = CineRed,
            modifier = Modifier.size(56.dp)
        )
        Text(
            text = "No favorites yet",
            color = CineWhite,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Movies you love will show up here.",
            color = CineTextSecondary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )
    }
}

private val previewMovies = listOf(
    FavoriteItem(1, "The Last Meridian", 8.4, "2026", null),
    FavoriteItem(2, "Northern Hollow", 7.9, "2025", null),
    FavoriteItem(3, "Paper Kingdoms", 8.1, "2026", null),
    FavoriteItem(4, "Lantern Year", 8.3, "2024", null)
)

@Preview(name = "Favorites", widthDp = 360, heightDp = 740)
@Composable
private fun FavoritesScreenPreview() {
    FavoritesContent(
        movies = previewMovies,
        onBackClick = {},
        onMovieClick = {},
        onRemoveClick = {}
    )
}

@Preview(name = "Empty", widthDp = 360, heightDp = 740)
@Composable
private fun FavoritesScreenEmptyPreview() {
    FavoritesContent(
        movies = emptyList(),
        onBackClick = {},
        onMovieClick = {},
        onRemoveClick = {}
    )
}
