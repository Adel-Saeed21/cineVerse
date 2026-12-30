package com.example.cinaverse.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.HomeHeader
import com.example.cinaverse.features.home.presentation.componenets.MoviePosterCard
import com.example.cinaverse.features.home.presentation.componenets.PosterRowSkeleton
import com.example.cinaverse.features.home.presentation.componenets.SearchBar
import com.example.cinaverse.features.home.presentation.componenets.SectionError
import com.example.cinaverse.features.home.presentation.componenets.SectionHeader
import com.example.cinaverse.features.home.presentation.componenets.TopRatedList
import com.example.cinaverse.features.home.presentation.componenets.TopRatedListSkeleton
import com.example.cinaverse.features.home.presentation.componenets.TopTrendCard
import com.example.cinaverse.features.home.presentation.componenets.TopTrendCardSkeleton
import com.example.cinaverse.features.home.presentation.componenets.TrendingMovieCard
import com.example.cinaverse.features.home.presentation.componenets.UpcomingMovieCard
import com.example.cinaverse.features.home.presentation.componenets.UpcomingRowSkeleton
import com.example.cinaverse.features.home.presentation.componenets.backdropUrl
import com.example.cinaverse.features.home.presentation.componenets.formattedReleaseDate
import com.example.cinaverse.features.home.presentation.componenets.genresText
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.home.presentation.componenets.toTopRatedItem
import com.example.cinaverse.features.home.presentation.componenets.year
import com.example.cinaverse.ui.theme.CineBlack

private val ScreenPadding = 24.dp
private val SidePadding = Modifier.padding(horizontal = ScreenPadding)
private val RowPadding = PaddingValues(horizontal = ScreenPadding)

// The big rank number behind each poster only has room for a single digit.
private const val TRENDING_COUNT = 9
private const val TOP_RATED_COUNT = 5

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onMovieClick: (Int) -> Unit = {},
    onFavoriteClick: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeContent(
        uiState = uiState,
        onMovieClick = onMovieClick,
        onFavoriteClick = onFavoriteClick,
        onRetryTrending = { viewModel.loadTrending() },
        onRetryPopular = { viewModel.loadPopular() },
        onRetryTopRated = { viewModel.loadTopRated() },
        onRetryUpcoming = { viewModel.loadUpcoming() },
        onRetryNowPlaying = { viewModel.loadNowPlaying() },
        modifier = modifier
    )
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onMovieClick: (Int) -> Unit,
    onFavoriteClick: () -> Unit,
    onRetryTrending: () -> Unit,
    onRetryPopular: () -> Unit,
    onRetryTopRated: () -> Unit,
    onRetryUpcoming: () -> Unit,
    onRetryNowPlaying: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack),
        contentPadding = PaddingValues(top = 24.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            HomeHeader(modifier = SidePadding, onFavoriteClick = onFavoriteClick)
        }

        item {
            SearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                modifier = SidePadding
            )
        }

        featuredItem(state = uiState.trending, onMovieClick = onMovieClick)

        movieSection(
            title = "Trending This Week",
            state = uiState.trending,
            onRetry = onRetryTrending,
            skeleton = {
                PosterRowSkeleton(
                    contentPadding = RowPadding,
                    spacing = 4.dp,
                    itemStartPadding = 36.dp
                )
            }
        ) { movies ->
            TrendingRow(movies = movies.take(TRENDING_COUNT), onMovieClick = onMovieClick)
        }

        movieSection(
            title = "Popular Movies",
            state = uiState.popular,
            onRetry = onRetryPopular,
            skeleton = { PosterRowSkeleton(contentPadding = RowPadding) }
        ) { movies ->
            PosterRow(movies = movies, onMovieClick = onMovieClick)
        }

        movieSection(
            title = "Top Rated",
            state = uiState.topRated,
            onRetry = onRetryTopRated,
            skeleton = { TopRatedListSkeleton(itemCount = TOP_RATED_COUNT, modifier = SidePadding) }
        ) { movies ->
            TopRatedList(
                items = movies.take(TOP_RATED_COUNT).map { it.toTopRatedItem() },
                onItemClick = onMovieClick,
                modifier = SidePadding
            )
        }

        movieSection(
            title = "Upcoming Movies",
            state = uiState.upcoming,
            onRetry = onRetryUpcoming,
            skeleton = { UpcomingRowSkeleton(contentPadding = RowPadding) }
        ) { movies ->
            UpcomingRow(movies = movies, onMovieClick = onMovieClick)
        }

        movieSection(
            title = "Now Playing",
            state = uiState.nowPlaying,
            onRetry = onRetryNowPlaying,
            skeleton = { PosterRowSkeleton(contentPadding = RowPadding) }
        ) { movies ->
            PosterRow(movies = movies, onMovieClick = onMovieClick)
        }
    }
}

/** Highlights the #1 trending movie. Errors are reported by the trending section below it. */
private fun LazyListScope.featuredItem(
    state: SectionState<List<Movie>>,
    onMovieClick: (Int) -> Unit
) {
    when (state) {
        SectionState.Loading -> item(key = "featured") {
            TopTrendCardSkeleton(modifier = SidePadding)
        }

        is SectionState.Success -> state.data.firstOrNull()?.let { movie ->
            item(key = "featured") {
                TopTrendCard(
                    title = movie.title,
                    rating = movie.rating,
                    year = movie.year,
                    genres = movie.genresText(limit = 2),
                    imageUrl = movie.backdropUrl ?: movie.posterUrl,
                    onDetailsClick = { onMovieClick(movie.id) },
                    onBookmarkClick = { },
                    modifier = SidePadding
                )
            }
        }

        is SectionState.Error -> Unit
    }
}

/** Renders a titled section as a skeleton, an error with retry, or its movies (hidden if empty). */
private fun LazyListScope.movieSection(
    title: String,
    state: SectionState<List<Movie>>,
    onRetry: () -> Unit,
    skeleton: @Composable () -> Unit,
    content: @Composable (List<Movie>) -> Unit
) {
    if (state is SectionState.Success && state.data.isEmpty()) return

    item(key = title) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeader(title = title, onSeeAllClick = {}, modifier = SidePadding)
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
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        itemsIndexed(movies, key = { _, movie -> movie.id }) { index, movie ->
            TrendingMovieCard(
                rank = index + 1,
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

@Composable
private fun PosterRow(movies: List<Movie>, onMovieClick: (Int) -> Unit) {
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

@Composable
private fun UpcomingRow(movies: List<Movie>, onMovieClick: (Int) -> Unit) {
    LazyRow(
        contentPadding = RowPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies, key = { it.id }) { movie ->
            UpcomingMovieCard(
                title = movie.title,
                releaseDate = movie.formattedReleaseDate,
                genre = movie.genresText(),
                imageUrl = movie.backdropUrl ?: movie.posterUrl,
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}

private val previewMovies = List(5) { index ->
    Movie(
        id = index,
        title = "The Last Meridian",
        originalTitle = "The Last Meridian",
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
private fun HomePreview(uiState: HomeUiState) {
    HomeContent(
        uiState = uiState,
        onMovieClick = {},
        onFavoriteClick = {},
        onRetryTrending = {},
        onRetryPopular = {},
        onRetryTopRated = {},
        onRetryUpcoming = {},
        onRetryNowPlaying = {}
    )
}

@Preview(name = "Loaded", showBackground = true, backgroundColor = 0xFF080808, heightDp = 2300)
@Composable
private fun HomeScreenPreview() {
    val movies = SectionState.Success(previewMovies)
    HomePreview(HomeUiState(movies, movies, movies, movies, movies))
}

@Preview(name = "Loading", showBackground = true, backgroundColor = 0xFF080808, heightDp = 2300)
@Composable
private fun HomeScreenLoadingPreview() {
    HomePreview(HomeUiState())
}
