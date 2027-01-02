package com.example.cinaverse.features.search.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.home.presentation.componenets.year
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite

internal const val TOP_MATCH_COUNT = 5

/** While typing: the best matches, and a button that shows all of them. */
@Composable
fun TopMatches(
    movies: List<Movie>,
    matchedQuery: String,
    typedQuery: String,
    onMovieClick: (Int) -> Unit,
    onSeeAllClick: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = contentPadding) {
        item(key = "title") { TopMatchesTitle() }
        items(movies.take(TOP_MATCH_COUNT), key = { it.id }) { movie ->
            MatchRow(
                movie = movie,
                query = matchedQuery,
                onClick = { onMovieClick(movie.id) }
            )
        }
        item(key = "see all") {
            OutlinedButton(
                onClick = onSeeAllClick,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFF2E2E2E)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = CineWhite),
                modifier = Modifier
                    .padding(top = 20.dp)
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(
                    text = "See all results for “$typedQuery”",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
internal fun TopMatchesTitle() {
    Text(
        text = "TOP MATCHES",
        color = CineTextHint,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
private fun MatchRow(movie: Movie, query: String, onClick: () -> Unit) {
    Column(modifier = Modifier.clickable(onClick = onClick)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PosterThumbnail(url = movie.posterUrl)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = highlightMatch(movie.title, query),
                    color = CineTextSecondary,
                    fontSize = 15.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (movie.year.isNotBlank()) {
                    Text(text = movie.year, color = CineTextHint, fontSize = 12.sp)
                }
            }
            // A movie nobody has voted for would show a misleading 0.0.
            if (movie.voteCount > 0) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = movie.rating.toString(),
                        color = CineWhite,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        HorizontalDivider(color = RowDivider)
    }
}
