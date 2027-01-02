package com.example.cinaverse.features.search.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.components.SectionError
import com.example.cinaverse.core.ui.components.SectionHeader
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.genresText
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.year
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite
import com.example.cinaverse.ui.theme.CondensedFont

private const val TRENDING_COUNT = 5

/** Before anything is typed: recent searches, then what is trending. */
@Composable
fun InitialSearchContent(
    recentSearches: List<String>,
    trending: SectionState<List<Movie>>,
    onRecentClick: (String) -> Unit,
    onRemoveRecentClick: (String) -> Unit,
    onClearRecentClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onRetryTrending: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = contentPadding) {
        if (recentSearches.isNotEmpty()) {
            item(key = "recent header") { RecentHeader(onClearClick = onClearRecentClick) }
            items(recentSearches, key = { "recent $it" }) { search ->
                RecentSearchRow(
                    search = search,
                    onClick = { onRecentClick(search) },
                    onRemoveClick = { onRemoveRecentClick(search) },
                    modifier = Modifier.animateItem()
                )
            }
        }

        if (trending is SectionState.Success && trending.data.isEmpty()) return@LazyColumn

        item(key = "trending header") {
            SectionHeader(
                title = "Trending searches",
                modifier = Modifier.padding(
                    top = if (recentSearches.isEmpty()) 0.dp else 24.dp,
                    bottom = 8.dp
                )
            )
        }
        when (trending) {
            SectionState.Loading -> item(key = "trending loading") {
                MovieRowsSkeleton(itemCount = TRENDING_COUNT)
            }

            is SectionState.Error -> item(key = "trending error") {
                SectionError(message = trending.message, onRetry = onRetryTrending)
            }

            is SectionState.Success -> itemsIndexed(
                trending.data.take(TRENDING_COUNT),
                key = { _, movie -> movie.id }
            ) { index, movie ->
                TrendingRow(rank = index + 1, movie = movie, onClick = { onMovieClick(movie.id) })
            }
        }
    }
}

@Composable
private fun RecentHeader(onClearClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        SectionHeader(title = "Recent searches", modifier = Modifier.weight(1f))
        Text(
            text = "Clear all",
            color = CineTextHint,
            fontSize = 13.sp,
            modifier = Modifier
                .clickable(onClick = onClearClick)
                .padding(4.dp)
        )
    }
}

@Composable
private fun RecentSearchRow(
    search: String,
    onClick: () -> Unit,
    onRemoveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.History,
                contentDescription = null,
                tint = CineTextHint,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = search,
                color = CineTextSecondary,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onRemoveClick) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Remove $search",
                    tint = CineTextHint,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
        HorizontalDivider(color = RowDivider)
    }
}

@Composable
private fun TrendingRow(rank: Int, movie: Movie, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = rank.toString(),
            color = if (rank == 1) CineRed else Color(0xFF5A5A5A),
            fontFamily = CondensedFont,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.width(32.dp)
        )
        PosterThumbnail(url = movie.posterUrl)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 14.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = movie.title,
                color = CineWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = listOf(movie.genresText(), movie.year)
                    .filter { it.isNotBlank() }
                    .joinToString(" · "),
                color = CineTextHint,
                fontSize = 12.sp
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
            contentDescription = null,
            tint = CineTextHint,
            modifier = Modifier.size(18.dp)
        )
    }
}
