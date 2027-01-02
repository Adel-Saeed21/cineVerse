package com.example.cinaverse.features.search.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MoviePosterCard
import com.example.cinaverse.core.ui.components.SectionError
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.formattedReleaseDate
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.search.presentation.SearchResults
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextHint

private const val COLUMN_COUNT = 3
private const val POSTER_RATIO = 1.5f
private val ColumnSpacing = Arrangement.spacedBy(10.dp)
private val RowSpacing = Arrangement.spacedBy(18.dp)

/** All results. Loads the next page when its end comes into view. */
@Composable
fun ResultsGrid(
    results: SearchResults,
    onMovieClick: (Int) -> Unit,
    onLoadMore: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(COLUMN_COUNT),
        modifier = modifier.fillMaxSize(),
        contentPadding = contentPadding,
        horizontalArrangement = ColumnSpacing,
        verticalArrangement = RowSpacing
    ) {
        item(key = "count", span = { GridItemSpan(maxLineSpan) }) {
            Text(text = results.countText, color = CineTextHint, fontSize = 13.sp)
        }
        items(results.movies, key = { it.id }) { movie ->
            ResultCard(movie = movie, onClick = { onMovieClick(movie.id) })
        }
        if (results.hasMore) {
            item(key = "more", span = { GridItemSpan(maxLineSpan) }) {
                if (results.hasLoadMoreFailed) {
                    SectionError(message = "Couldn't load more movies", onRetry = onLoadMore)
                } else {
                    LaunchedEffect(results.page) { onLoadMore() }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = CineRed, modifier = Modifier.size(28.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultCard(movie: Movie, onClick: () -> Unit) {
    BoxWithConstraints {
        MoviePosterCard(
            title = movie.title,
            rating = movie.rating,
            year = movie.formattedReleaseDate, // the design shows the full date here
            genre = "",
            imageUrl = movie.posterUrl,
            onClick = onClick,
            posterWidth = maxWidth,
            posterHeight = maxWidth * POSTER_RATIO
        )
    }
}

private val SearchResults.countText: String
    get() = if (totalResults == 1) {
        "1 movie matches “$query”"
    } else {
        "$totalResults movies match “$query”"
    }

@Composable
fun ResultsGridSkeleton(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    LazyVerticalGrid(
        columns = GridCells.Fixed(COLUMN_COUNT),
        modifier = modifier
            .fillMaxSize()
            .semantics { contentDescription = "Loading" },
        contentPadding = contentPadding,
        horizontalArrangement = ColumnSpacing,
        verticalArrangement = RowSpacing,
        userScrollEnabled = false
    ) {
        items(9) {
            ShimmerBox(
                progress,
                Modifier.aspectRatio(1 / POSTER_RATIO),
                RoundedCornerShape(14.dp)
            )
        }
    }
}
