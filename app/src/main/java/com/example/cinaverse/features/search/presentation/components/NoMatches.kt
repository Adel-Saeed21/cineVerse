package com.example.cinaverse.features.search.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.components.MoviePosterCard
import com.example.cinaverse.core.ui.components.PosterRowSkeleton
import com.example.cinaverse.core.ui.components.SectionHeader
import com.example.cinaverse.core.ui.components.StateIcon
import com.example.cinaverse.core.ui.components.StateMessage
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.home.presentation.componenets.year

private val PosterWidth = 112.dp
private val PosterHeight = 168.dp

/** Nothing was found: says so, and offers popular movies instead. */
@Composable
fun NoMatches(
    query: String,
    popular: SectionState<List<Movie>>,
    onMovieClick: (Int) -> Unit,
    sidePadding: Dp,
    modifier: Modifier = Modifier
) {
    val rowPadding = PaddingValues(horizontal = sidePadding)
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(top = 24.dp, bottom = 24.dp)
    ) {
        StateMessage(
            title = "No matches for “$query”",
            message = "Check the spelling, or try searching a different movie title.",
            picture = { StateIcon(icon = Icons.Filled.SearchOff) },
            modifier = Modifier.padding(rowPadding)
        )

        // Only an extra, so it is left out if it could not be loaded.
        if (popular is SectionState.Error) return@Column
        if (popular is SectionState.Success && popular.data.isEmpty()) return@Column

        SectionHeader(
            title = "Popular right now",
            modifier = Modifier
                .padding(rowPadding)
                .padding(top = 32.dp, bottom = 14.dp)
        )
        if (popular is SectionState.Success) {
            LazyRow(
                contentPadding = rowPadding,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(popular.data, key = { it.id }) { movie ->
                    MoviePosterCard(
                        title = movie.title,
                        rating = movie.rating,
                        year = movie.year,
                        genre = "", // the design shows only the year here
                        imageUrl = movie.posterUrl,
                        onClick = { onMovieClick(movie.id) },
                        posterWidth = PosterWidth,
                        posterHeight = PosterHeight
                    )
                }
            }
        } else {
            PosterRowSkeleton(
                contentPadding = rowPadding,
                posterWidth = PosterWidth,
                posterHeight = PosterHeight
            )
        }
    }
}
