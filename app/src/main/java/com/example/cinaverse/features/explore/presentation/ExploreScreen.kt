package com.example.cinaverse.features.explore.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MoviePosterCard
import com.example.cinaverse.core.ui.components.PosterRowSkeleton
import com.example.cinaverse.core.ui.components.SectionError
import com.example.cinaverse.core.ui.components.SectionHeader
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.features.explore.presentation.components.GenreGrid
import com.example.cinaverse.features.explore.presentation.components.TimeWindowToggle
import com.example.cinaverse.features.explore.presentation.components.TopRatedGrid
import com.example.cinaverse.features.explore.presentation.components.TopRatedGridSkeleton
import com.example.cinaverse.features.explore.presentation.components.TrendingCardHeight
import com.example.cinaverse.features.explore.presentation.components.TrendingCardShape
import com.example.cinaverse.features.explore.presentation.components.TrendingCardWidth
import com.example.cinaverse.features.explore.presentation.components.TrendingWideCard
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.backdropUrl
import com.example.cinaverse.features.home.presentation.componenets.genresText
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.home.presentation.componenets.year
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

private val ScreenPadding = 24.dp
private val SidePadding = Modifier.padding(horizontal = ScreenPadding)
private val RowPadding = PaddingValues(horizontal = ScreenPadding)

private const val TRENDING_COUNT = 10
private const val TOP_RATED_COUNT = 6

@Composable
fun ExploreScreen(
    onMovieClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    fun showComingSoon(feature: String) {
        Toast.makeText(context, "$feature coming soon", Toast.LENGTH_SHORT).show()
    }

    ExploreContent(
        uiState = uiState,
        onTimeWindowClick = viewModel::onTimeWindowClick,
        onMovieClick = onMovieClick,
        onGenreClick = { showComingSoon("Genre pages") },
        onSeeAllClick = { showComingSoon("Full lists") },
        onRetryTrending = viewModel::loadTrending,
        onRetryTopRated = viewModel::loadTopRated,
        onRetryPopular = viewModel::loadPopular,
        modifier = modifier
    )
}

@Composable
private fun ExploreContent(
    uiState: ExploreUiState,
    onTimeWindowClick: (TimeWindow) -> Unit,
    onMovieClick: (Int) -> Unit,
    onGenreClick: (Int) -> Unit,
    onSeeAllClick: () -> Unit,
    onRetryTrending: () -> Unit,
    onRetryTopRated: () -> Unit,
    onRetryPopular: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item(key = "header") { ExploreHeader(modifier = SidePadding) }

        exploreSection(
            key = "trending",
            header = {
                Row(modifier = SidePadding, verticalAlignment = Alignment.CenterVertically) {
                    SectionHeader(title = "Trending", modifier = Modifier.weight(1f))
                    TimeWindowToggle(selected = uiState.timeWindow, onSelect = onTimeWindowClick)
                }
            },
            state = uiState.trending,
            onRetry = onRetryTrending,
            skeleton = { TrendingRowSkeleton() }
        ) { movies ->
            TrendingRow(movies = movies.take(TRENDING_COUNT), onMovieClick = onMovieClick)
        }

        item(key = "genres") {
            Column(modifier = SidePadding, verticalArrangement = Arrangement.spacedBy(14.dp)) {
                SectionHeader(title = "Browse by Genre")
                GenreGrid(onGenreClick = onGenreClick)
            }
        }

        exploreSection(
            key = "top rated",
            header = {
                SectionHeader(
                    title = "Top Rated of All Time",
                    onSeeAllClick = onSeeAllClick,
                    modifier = SidePadding
                )
            },
            state = uiState.topRated,
            onRetry = onRetryTopRated,
            skeleton = { TopRatedGridSkeleton(itemCount = TOP_RATED_COUNT, modifier = SidePadding) }
        ) { movies ->
            TopRatedGrid(
                movies = movies.take(TOP_RATED_COUNT),
                onMovieClick = onMovieClick,
                modifier = SidePadding
            )
        }

        exploreSection(
            key = "popular",
            header = {
                SectionHeader(
                    title = "Popular Right Now",
                    onSeeAllClick = onSeeAllClick,
                    modifier = SidePadding
                )
            },
            state = uiState.popular,
            onRetry = onRetryPopular,
            skeleton = { PosterRowSkeleton(contentPadding = RowPadding) }
        ) { movies ->
            PopularRow(movies = movies, onMovieClick = onMovieClick)
        }
    }
}

@Composable
private fun ExploreHeader(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = "Explore",
            color = CineWhite,
            fontSize = 30.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Black
        )
        Text(
            text = "What's hot, what's loved, and what's next.",
            color = CineTextHint,
            fontSize = 13.sp
        )
    }
}

/** Renders a section as a skeleton, an error with retry, or its movies (hidden if empty). */
private fun LazyListScope.exploreSection(
    key: String,
    header: @Composable () -> Unit,
    state: SectionState<List<Movie>>,
    onRetry: () -> Unit,
    skeleton: @Composable () -> Unit,
    content: @Composable (List<Movie>) -> Unit
) {
    if (state is SectionState.Success && state.data.isEmpty()) return

    item(key = key) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            header()
            when (state) {
                SectionState.Loading -> skeleton()
                is SectionState.Success -> content(state.data)
                is SectionState.Error -> SectionError(
                    message = state.message,
                    onRetry = onRetry,
                    modifier = SidePadding
                )
            }
        }
    }
}

@Composable
private fun TrendingRow(movies: List<Movie>, onMovieClick: (Int) -> Unit) {
    LazyRow(
        contentPadding = RowPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(movies, key = { _, movie -> movie.id }) { index, movie ->
            TrendingWideCard(
                rank = index + 1,
                title = movie.title,
                rating = movie.rating,
                year = movie.year,
                genres = movie.genresText(limit = 2),
                imageUrl = movie.backdropUrl ?: movie.posterUrl,
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}

// Mirrors TrendingWideCard so the content does not jump when it replaces the skeleton.
@Composable
private fun TrendingRowSkeleton() {
    val progress = rememberShimmerProgress()
    LazyRow(
        modifier = Modifier.semantics { contentDescription = "Loading" },
        contentPadding = RowPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        userScrollEnabled = false
    ) {
        items(2) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ShimmerBox(
                    progress,
                    Modifier.size(TrendingCardWidth, TrendingCardHeight),
                    TrendingCardShape
                )
                ShimmerBox(progress, Modifier.size(140.dp, 13.dp))
            }
        }
    }
}

@Composable
private fun PopularRow(movies: List<Movie>, onMovieClick: (Int) -> Unit) {
    LazyRow(
        contentPadding = RowPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies, key = { it.id }) { movie ->
            MoviePosterCard(
                title = movie.title,
                rating = movie.rating,
                year = movie.year,
                genre = movie.genresText(),
                imageUrl = movie.posterUrl,
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}

private val previewMovies = listOf(
    "The Last Meridian", "Harbor of Lights", "A Sparrow in Winter",
    "Lantern Year", "Midnight Ledger", "Wild Acre"
).mapIndexed { index, title ->
    Movie(
        id = index,
        title = title,
        originalTitle = title,
        originalLanguage = "en",
        overview = "",
        posterPath = null,
        backdropPath = null,
        releaseDate = "2026-01-15",
        genreIds = listOf(878, 18),
        popularity = 0.0,
        voteAverage = 8.4,
        voteCount = 24118,
        adult = false,
        video = false,
        mediaType = null
    )
}

@Composable
private fun ExplorePreview(uiState: ExploreUiState) {
    ExploreContent(
        uiState = uiState,
        onTimeWindowClick = {},
        onMovieClick = {},
        onGenreClick = {},
        onSeeAllClick = {},
        onRetryTrending = {},
        onRetryTopRated = {},
        onRetryPopular = {}
    )
}

@Preview(name = "Loaded", widthDp = 380, heightDp = 1700)
@Composable
private fun ExploreScreenPreview() {
    val movies = SectionState.Success(previewMovies)
    ExplorePreview(ExploreUiState(trending = movies, topRated = movies, popular = movies))
}

@Preview(name = "Loading", widthDp = 380, heightDp = 1700)
@Composable
private fun ExploreScreenLoadingPreview() {
    ExplorePreview(ExploreUiState())
}
