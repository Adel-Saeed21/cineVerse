package com.example.cinaverse.features.explore.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MoviePosterCard
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.home.presentation.componenets.year

private const val COLUMN_COUNT = 3
private const val POSTER_RATIO = 1.5f
private val ColumnSpacing = 10.dp
private val RowSpacing = 18.dp

@Composable
fun TopRatedGrid(
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    PosterGrid(items = movies, modifier = modifier) { movie, width ->
        MoviePosterCard(
            title = movie.title,
            rating = movie.rating,
            year = movie.year,
            genre = "", // the design shows only the year here
            imageUrl = movie.posterUrl,
            onClick = { onMovieClick(movie.id) },
            posterWidth = width,
            posterHeight = width * POSTER_RATIO
        )
    }
}

@Composable
fun TopRatedGridSkeleton(itemCount: Int, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    PosterGrid(
        items = List(itemCount) { it },
        modifier = modifier.semantics { contentDescription = "Loading" }
    ) { _, width ->
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ShimmerBox(
                progress,
                Modifier.size(width, width * POSTER_RATIO),
                RoundedCornerShape(14.dp)
            )
            ShimmerBox(progress, Modifier.size(width * 0.8f, 14.dp))
            ShimmerBox(progress, Modifier.size(width * 0.4f, 12.dp))
        }
    }
}

/** Not a lazy grid: it has few items and sits inside a list that already scrolls. */
@Composable
private fun <T> PosterGrid(
    items: List<T>,
    modifier: Modifier = Modifier,
    itemContent: @Composable (item: T, width: Dp) -> Unit
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val itemWidth = (maxWidth - ColumnSpacing * (COLUMN_COUNT - 1)) / COLUMN_COUNT
        Column(verticalArrangement = Arrangement.spacedBy(RowSpacing)) {
            items.chunked(COLUMN_COUNT).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(ColumnSpacing)) {
                    row.forEach { itemContent(it, itemWidth) }
                }
            }
        }
    }
}
