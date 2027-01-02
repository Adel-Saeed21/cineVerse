package com.example.cinaverse.features.search.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.components.LoadErrorState
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.search.presentation.components.InitialSearchContent
import com.example.cinaverse.features.search.presentation.components.MovieRowsSkeleton
import com.example.cinaverse.features.search.presentation.components.NoMatches
import com.example.cinaverse.features.search.presentation.components.ResultsGrid
import com.example.cinaverse.features.search.presentation.components.ResultsGridSkeleton
import com.example.cinaverse.features.search.presentation.components.SearchField
import com.example.cinaverse.features.search.presentation.components.TOP_MATCH_COUNT
import com.example.cinaverse.features.search.presentation.components.TopMatches
import com.example.cinaverse.features.search.presentation.components.TopMatchesTitle
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineWhite

private val ScreenPadding = 24.dp
private val SidePadding = Modifier.padding(horizontal = ScreenPadding)
private val ListPadding =
    PaddingValues(start = ScreenPadding, top = 20.dp, end = ScreenPadding, bottom = 24.dp)

@Composable
fun SearchScreen(
    onMovieClick: (Int) -> Unit,
    onWatchlistClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SearchViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current

    // Back first returns to the recent searches, then leaves the tab.
    BackHandler(enabled = viewModel.query.isNotEmpty()) { viewModel.onQueryChange("") }

    SearchContent(
        query = viewModel.query,
        uiState = uiState,
        onQueryChange = viewModel::onQueryChange,
        onSubmit = {
            focusManager.clearFocus() // also hides the keyboard
            viewModel.onSubmit()
        },
        onRecentClick = {
            focusManager.clearFocus()
            viewModel.onRecentSearchClick(it)
        },
        onRemoveRecentClick = viewModel::onRemoveRecentClick,
        onClearRecentClick = viewModel::onClearRecentClick,
        onMovieClick = {
            viewModel.onMovieOpened()
            onMovieClick(it)
        },
        onLoadMore = viewModel::loadMore,
        onRetryTrending = viewModel::loadTrending,
        onWatchlistClick = onWatchlistClick,
        modifier = modifier
    )
}

@Composable
private fun SearchContent(
    query: String,
    uiState: SearchUiState,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onRecentClick: (String) -> Unit,
    onRemoveRecentClick: (String) -> Unit,
    onClearRecentClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onLoadMore: () -> Unit,
    onRetryTrending: () -> Unit,
    onWatchlistClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
            .statusBarsPadding()
            .imePadding()
    ) {
        Text(
            text = "Search",
            color = CineWhite,
            fontSize = 30.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Black,
            modifier = SidePadding.padding(top = 16.dp, bottom = 14.dp)
        )
        SearchField(
            query = query,
            onQueryChange = onQueryChange,
            onSubmit = onSubmit,
            modifier = SidePadding
        )

        if (query.isBlank()) {
            InitialSearchContent(
                recentSearches = uiState.recentSearches,
                trending = uiState.trending,
                onRecentClick = onRecentClick,
                onRemoveRecentClick = onRemoveRecentClick,
                onClearRecentClick = onClearRecentClick,
                onMovieClick = onMovieClick,
                onRetryTrending = onRetryTrending,
                contentPadding = ListPadding
            )
            return@Column
        }

        when (val results = uiState.results) {
            SectionState.Loading -> if (uiState.isSubmitted) {
                ResultsGridSkeleton(contentPadding = ListPadding)
            } else {
                Column(modifier = Modifier.padding(ListPadding)) {
                    TopMatchesTitle()
                    MovieRowsSkeleton(itemCount = TOP_MATCH_COUNT)
                }
            }

            is SectionState.Error -> LoadErrorState(
                message = results.message,
                onRetry = onSubmit,
                onWatchlistClick = onWatchlistClick,
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenPadding, vertical = 56.dp)
            )

            is SectionState.Success -> when {
                results.data.movies.isEmpty() -> NoMatches(
                    query = results.data.query,
                    popular = uiState.popular,
                    onMovieClick = onMovieClick,
                    sidePadding = ScreenPadding
                )

                // A new search starts again at the top of the grid.
                uiState.isSubmitted -> key(results.data.query) {
                    ResultsGrid(
                        results = results.data,
                        onMovieClick = onMovieClick,
                        onLoadMore = onLoadMore,
                        contentPadding = ListPadding
                    )
                }

                else -> TopMatches(
                    movies = results.data.movies,
                    matchedQuery = results.data.query,
                    typedQuery = query.trim(),
                    onMovieClick = onMovieClick,
                    onSeeAllClick = onSubmit,
                    contentPadding = ListPadding
                )
            }
        }
    }
}

private val previewMovies = listOf(
    "Midnight Ledger", "Night Ferry", "Nightjar", "The Long Night Shift", "Nights in Lisbon"
).mapIndexed { index, title ->
    Movie(
        id = index,
        title = title,
        originalTitle = title,
        originalLanguage = "en",
        overview = "",
        posterPath = null,
        backdropPath = null,
        releaseDate = "2025-10-03",
        genreIds = listOf(53),
        popularity = 0.0,
        voteAverage = 8.0,
        voteCount = 950,
        adult = false,
        video = false,
        mediaType = null
    )
}

private val previewState = SearchUiState(
    recentSearches = listOf("the last meridian", "quiet signal", "harbor of lights"),
    trending = SectionState.Success(previewMovies),
    popular = SectionState.Success(previewMovies),
    results = SectionState.Success(SearchResults("night", previewMovies, 1, 1, 5))
)

@Composable
private fun SearchPreview(query: String, uiState: SearchUiState) {
    SearchContent(
        query = query,
        uiState = uiState,
        onQueryChange = {},
        onSubmit = {},
        onRecentClick = {},
        onRemoveRecentClick = {},
        onClearRecentClick = {},
        onMovieClick = {},
        onLoadMore = {},
        onRetryTrending = {},
        onWatchlistClick = {}
    )
}

@Preview(name = "Initial", widthDp = 360, heightDp = 740)
@Composable
private fun SearchInitialPreview() {
    SearchPreview(query = "", uiState = previewState)
}

@Preview(name = "Typing", widthDp = 360, heightDp = 740)
@Composable
private fun SearchTypingPreview() {
    SearchPreview(query = "night", uiState = previewState)
}

@Preview(name = "Results", widthDp = 360, heightDp = 740)
@Composable
private fun SearchResultsPreview() {
    SearchPreview(query = "night", uiState = previewState.copy(isSubmitted = true))
}

@Preview(name = "No results", widthDp = 360, heightDp = 740)
@Composable
private fun SearchNoResultsPreview() {
    val noResults = SearchResults("zxqv lumen", emptyList(), 1, 1, 0)
    SearchPreview(
        query = "zxqv lumen",
        uiState = previewState.copy(results = SectionState.Success(noResults))
    )
}

@Preview(name = "Error", widthDp = 360, heightDp = 740)
@Composable
private fun SearchErrorPreview() {
    SearchPreview(
        query = "night",
        uiState = previewState.copy(
            results = SectionState.Error("Check your internet connection and try again")
        )
    )
}
