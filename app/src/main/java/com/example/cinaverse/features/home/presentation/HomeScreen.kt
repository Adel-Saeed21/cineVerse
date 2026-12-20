package com.example.cinaverse.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.cinaverse.R
import com.example.cinaverse.features.home.presentation.componenets.HomeHeader
import com.example.cinaverse.features.home.presentation.componenets.MoviePosterCard
import com.example.cinaverse.features.home.presentation.componenets.SearchBar
import com.example.cinaverse.features.home.presentation.componenets.SectionHeader
import com.example.cinaverse.features.home.presentation.componenets.TopRatedItemUi
import com.example.cinaverse.features.home.presentation.componenets.TopRatedList
import com.example.cinaverse.features.home.presentation.componenets.TopTrendCard
import com.example.cinaverse.features.home.presentation.componenets.TrendingMovieCard
import com.example.cinaverse.features.home.presentation.componenets.UpcomingMovieCard
import com.example.cinaverse.ui.theme.CineBlack

private val ScreenPadding = 24.dp


private data class SampleMovie(
    val id: Int,
    val title: String,
    val year: String,
    val genre: String,
    val rating: Double
)

private val trendingMovies = listOf(
    SampleMovie(1, "The Last Meridian", "2026", "Sci-Fi", 8.4),
    SampleMovie(2, "Ashfall", "2026", "Action", 7.6),
    SampleMovie(3, "Paper Kingdoms", "2026", "Drama", 8.1),
    SampleMovie(4, "Velvet Static", "2025", "Mystery", 7.2),
    SampleMovie(5, "Northern Hollow", "2025", "Thriller", 7.9)
)

private val popularMovies = listOf(
    SampleMovie(6, "Northern Hollow", "2025", "Thriller", 7.9),
    SampleMovie(7, "Wild Acre", "2025", "Adventure", 7.4),
    SampleMovie(8, "Lantern Year", "2024", "Animation", 8.3),
    SampleMovie(9, "Glasshouse", "2026", "Horror", 6.9),
    SampleMovie(10, "Midnight Ledger", "2025", "Crime", 8.0)
)

private val topRatedMovies = listOf(
    TopRatedItemUi(11, "The Quiet Hours", "1998 · Drama", "24,118 votes", 8.7, R.drawable.cinaverse),
    TopRatedItemUi(12, "Harbor of Lights", "2011 · Romance, Drama", "18,902 votes", 8.6, R.drawable.cinaverse),
    TopRatedItemUi(13, "A Sparrow in Winter", "2004 · War, Drama", "15,377 votes", 8.5, R.drawable.cinaverse)
)

private data class SampleUpcoming(val id: Int, val title: String, val date: String, val genre: String)

private val upcomingMovies = listOf(
    SampleUpcoming(14, "Halcyon Drift", "JAN 15, 2027", "Sci-Fi"),
    SampleUpcoming(15, "Iron Lullaby", "FEB 12, 2027", "Action"),
    SampleUpcoming(16, "Cold Open", "MAR 5, 2027", "Thriller")
)

private val nowPlayingMovies = listOf(
    SampleMovie(17, "Ashfall", "2026", "Action", 7.6),
    SampleMovie(18, "Paper Kingdoms", "2026", "Drama", 8.1),
    SampleMovie(19, "Glasshouse", "2026", "Horror", 6.9),
    SampleMovie(20, "Wild Acre", "2025", "Adventure", 7.4)
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onMovieClick: (Int) -> Unit = {},
    onFavoriteClick: () -> Unit = {}
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val sidePadding = Modifier.padding(horizontal = ScreenPadding)
    val rowPadding = PaddingValues(horizontal = ScreenPadding)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack),
        contentPadding = PaddingValues(top = 24.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            HomeHeader(modifier = sidePadding, onFavoriteClick = onFavoriteClick)
        }

        item {
            SearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                modifier = sidePadding
            )
        }

        // ===== Featured =====
        item {
            TopTrendCard(
                title = "The Last Meridian",
                rating = 8.4,
                year = "2026",
                genres = "Sci-Fi, Drama",
                imageRes = R.drawable.cinaverse,
                onDetailsClick = { onMovieClick(1) },
                onBookmarkClick = { },
                modifier = sidePadding
            )
        }

        // ===== Trending =====
        item {
            HomeSection(title = "Trending This Week") {
                LazyRow(
                    contentPadding = rowPadding,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    itemsIndexed(trendingMovies, key = { _, m -> m.id }) { index, movie ->
                        TrendingMovieCard(
                            rank = index + 1,
                            title = movie.title,
                            rating = movie.rating,
                            year = movie.year,
                            genre = movie.genre,
                            imageRes = R.drawable.cinaverse,
                            onClick = { onMovieClick(movie.id) }
                        )
                    }
                }
            }
        }

        // ===== Popular =====
        item {
            HomeSection(title = "Popular Movies") {
                PosterRow(movies = popularMovies, contentPadding = rowPadding, onMovieClick = onMovieClick)
            }
        }

        // ===== Top Rated =====
        item {
            HomeSection(title = "Top Rated") {
                TopRatedList(
                    items = topRatedMovies,
                    onItemClick = onMovieClick,
                    modifier = sidePadding
                )
            }
        }

        // ===== Upcoming =====
        item {
            HomeSection(title = "Upcoming Movies") {
                LazyRow(
                    contentPadding = rowPadding,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(upcomingMovies, key = { it.id }) { movie ->
                        UpcomingMovieCard(
                            title = movie.title,
                            releaseDate = movie.date,
                            genre = movie.genre,
                            imageRes = R.drawable.cinaverse,
                            onClick = { onMovieClick(movie.id) }
                        )
                    }
                }
            }
        }

        // ===== Now Playing =====
        item {
            HomeSection(title = "Now Playing") {
                PosterRow(movies = nowPlayingMovies, contentPadding = rowPadding, onMovieClick = onMovieClick)
            }
        }
    }
}


@Composable
private fun HomeSection(
    title: String,
    onSeeAllClick: () -> Unit = {},
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SectionHeader(
            title = title,
            onSeeAllClick = onSeeAllClick,
            modifier = Modifier.padding(horizontal = ScreenPadding)
        )
        content()
    }
}

@Composable
private fun PosterRow(
    movies: List<SampleMovie>,
    contentPadding: PaddingValues,
    onMovieClick: (Int) -> Unit
) {
    LazyRow(
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies, key = { it.id }) { movie ->
            MoviePosterCard(
                title = movie.title,
                rating = movie.rating,
                year = movie.year,
                genre = movie.genre,
                imageRes = R.drawable.cinaverse,
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF080808, heightDp = 2300)
@Composable
private fun HomeScreenPreview() {
    HomeScreen()
}