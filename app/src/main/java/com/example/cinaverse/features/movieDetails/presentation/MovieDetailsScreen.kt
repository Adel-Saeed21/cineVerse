package com.example.cinaverse.features.movieDetails.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.DeviceFontFamilyName
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MovieImage
import com.example.cinaverse.core.ui.components.MoviePosterCard
import com.example.cinaverse.core.ui.components.PosterRowSkeleton
import com.example.cinaverse.core.ui.components.SectionError
import com.example.cinaverse.core.ui.components.SectionHeader
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.presentation.componenets.posterUrl
import com.example.cinaverse.features.home.presentation.componenets.rating
import com.example.cinaverse.features.home.presentation.componenets.year
import com.example.cinaverse.features.movieDetails.domain.model.CastMember
import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo
import com.example.cinaverse.features.movieDetails.presentation.components.CastRow
import com.example.cinaverse.features.movieDetails.presentation.components.CastRowSkeleton
import com.example.cinaverse.features.movieDetails.presentation.components.DetailsActions
import com.example.cinaverse.features.movieDetails.presentation.components.MovieStatsBar
import com.example.cinaverse.features.movieDetails.presentation.components.OverviewSection
import com.example.cinaverse.features.movieDetails.presentation.components.VideoRow
import com.example.cinaverse.features.movieDetails.presentation.components.VideoRowSkeleton
import com.example.cinaverse.features.movieDetails.presentation.components.backdropUrl
import com.example.cinaverse.features.movieDetails.presentation.components.languageCode
import com.example.cinaverse.features.movieDetails.presentation.components.languageName
import com.example.cinaverse.features.movieDetails.presentation.components.posterUrl
import com.example.cinaverse.features.movieDetails.presentation.components.ratingText
import com.example.cinaverse.features.movieDetails.presentation.components.releaseDay
import com.example.cinaverse.features.movieDetails.presentation.components.releaseYear
import com.example.cinaverse.features.movieDetails.presentation.components.runtimeText
import com.example.cinaverse.features.movieDetails.presentation.components.votesText
import com.example.cinaverse.features.movieDetails.presentation.components.youtubeUrl
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite

private val BackdropHeight = 350.dp
private val PosterTop = 320.dp
private val PosterCardWidth = 112.dp
private val PosterCardHeight = 168.dp

private val ScreenPadding = 24.dp
private val SidePadding = Modifier.padding(horizontal = ScreenPadding)
private val RowPadding = PaddingValues(horizontal = ScreenPadding)

private val CondensedFont = FontFamily(
    Font(DeviceFontFamilyName("sans-serif-condensed"), weight = FontWeight.Bold)
)

@Composable
fun MovieDetailsScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onMovieClick: (Int) -> Unit = {},
    viewModel: MovieDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current

    MovieDetailsContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onMovieClick = onMovieClick,
        onVideoClick = { video ->
            runCatching { uriHandler.openUri(video.youtubeUrl) }.onFailure {
                Toast.makeText(context, "No app can open this video", Toast.LENGTH_SHORT).show()
            }
        },
        onRetryMovie = { viewModel.loadMovieDetails() },
        onRetryCast = { viewModel.loadCast() },
        onRetryVideos = { viewModel.loadTrailers() },
        onRetrySimilar = { viewModel.loadSimilarMovies() },
        onRetryRecommendation = { viewModel.loadRecommendation() },
        modifier = modifier
    )
}

@Composable
private fun MovieDetailsContent(
    uiState: MovieDetailsUiState,
    onBackClick: () -> Unit,
    onMovieClick: (Int) -> Unit,
    onVideoClick: (MovieVideo) -> Unit,
    onRetryMovie: () -> Unit,
    onRetryCast: () -> Unit,
    onRetryVideos: () -> Unit,
    onRetrySimilar: () -> Unit,
    onRetryRecommendation: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFavorite by rememberSaveable { mutableStateOf(false) }
    var isInWatchlist by rememberSaveable { mutableStateOf(false) }
    val navigationBarHeight =
        WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
    ) {
        when (val movie = uiState.movie) {
            SectionState.Loading -> DetailsSkeleton()

            is SectionState.Error -> SectionError(
                message = movie.message,
                onRetry = onRetryMovie,
                modifier = SidePadding.align(Alignment.Center)
            )

            // Lazy, so sections below the fold are not all built in the frame the movie arrives.
            is SectionState.Success -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 32.dp + navigationBarHeight),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                item(key = "summary") { MovieSummary(movie = movie.data) }
                item(key = "actions") {
                    val trailer =
                        (uiState.videoTrailers as? SectionState.Success)?.data?.firstOrNull()
                    DetailsActions(
                        isTrailerAvailable = trailer != null,
                        isInWatchlist = isInWatchlist,
                        onWatchTrailerClick = { trailer?.let(onVideoClick) },
                        onWatchlistClick = { isInWatchlist = !isInWatchlist },
                        modifier = SidePadding
                    )
                }
                if (movie.data.overview.isNotBlank()) {
                    item(key = "overview") {
                        OverviewSection(overview = movie.data.overview, modifier = SidePadding)
                    }
                }
                detailsSection(
                    title = "Cast",
                    state = uiState.cast,
                    onRetry = onRetryCast,
                    onSeeAllClick = {},
                    skeleton = { CastRowSkeleton(contentPadding = RowPadding) }
                ) { cast ->
                    CastRow(cast = cast, contentPadding = RowPadding)
                }
                detailsSection(
                    title = "Videos & Trailers",
                    state = uiState.videoTrailers,
                    onRetry = onRetryVideos,
                    skeleton = { VideoRowSkeleton(contentPadding = RowPadding) }
                ) { videos ->
                    VideoRow(
                        videos = videos,
                        onVideoClick = onVideoClick,
                        contentPadding = RowPadding
                    )
                }
                moviesSection(
                    title = "Similar Movies",
                    state = uiState.similar,
                    onRetry = onRetrySimilar,
                    onMovieClick = onMovieClick
                )
                moviesSection(
                    title = "Recommended For You",
                    state = uiState.recommendation,
                    onRetry = onRetryRecommendation,
                    onMovieClick = onMovieClick
                )
            }
        }

        DetailsTopBar(
            isFavorite = isFavorite,
            onBackClick = onBackClick,
            onFavoriteClick = { isFavorite = !isFavorite }
        )
    }
}

/** Backdrop, poster, title and stats. */
@Composable
private fun MovieSummary(movie: MovieDetails) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // The poster row overlaps the bottom of the backdrop.
        Box {
            Backdrop(imageUrl = movie.backdropUrl)
            MovieHeader(
                title = movie.title,
                tagline = movie.tagline,
                posterUrl = movie.posterUrl,
                modifier = SidePadding.padding(top = PosterTop)
            )
        }
        MovieStatsBar(
            rating = movie.ratingText,
            votes = movie.votesText,
            runtime = movie.runtimeText,
            releaseDay = movie.releaseDay,
            releaseYear = movie.releaseYear,
            languageCode = movie.languageCode,
            languageName = movie.languageName,
            modifier = SidePadding
        )
    }
}

/** Renders a titled section as a skeleton, an error with retry, or its items (hidden if empty). */
private fun <T> LazyListScope.detailsSection(
    title: String,
    state: SectionState<List<T>>,
    onRetry: () -> Unit,
    skeleton: @Composable () -> Unit,
    onSeeAllClick: (() -> Unit)? = null,
    content: @Composable (List<T>) -> Unit
) {
    if (state is SectionState.Success && state.data.isEmpty()) return

    item(key = title) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeader(title = title, onSeeAllClick = onSeeAllClick, modifier = SidePadding)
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

private fun LazyListScope.moviesSection(
    title: String,
    state: SectionState<List<Movie>>,
    onRetry: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    detailsSection(
        title = title,
        state = state,
        onRetry = onRetry,
        skeleton = {
            PosterRowSkeleton(
                contentPadding = RowPadding,
                posterWidth = PosterCardWidth,
                posterHeight = PosterCardHeight
            )
        }
    ) { movies ->
        LazyRow(
            contentPadding = RowPadding,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(movies, key = { it.id }) { movie ->
                MoviePosterCard(
                    title = movie.title,
                    rating = movie.rating,
                    year = movie.year,
                    genre = "", // the design shows only the year here
                    imageUrl = movie.posterUrl,
                    onClick = { onMovieClick(movie.id) },
                    posterWidth = PosterCardWidth,
                    posterHeight = PosterCardHeight
                )
            }
        }
    }
}

// Mirrors the loaded layout so the content does not jump when it replaces the skeleton.
@Composable
private fun DetailsSkeleton() {
    val progress = rememberShimmerProgress()
    Column(
        modifier = Modifier
            .fillMaxSize()
            // Lets the skeleton run past the bottom of short screens instead of being squeezed.
            .verticalScroll(rememberScrollState(), enabled = false)
            .semantics { contentDescription = "Loading" },
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Box {
            ShimmerBox(
                progress,
                Modifier
                    .fillMaxWidth()
                    .height(BackdropHeight),
                RectangleShape
            )
            // Same fade as the real backdrop, so the poster stands out where they overlap.
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Brush.verticalGradient(0.4f to Color.Transparent, 0.65f to CineBlack))
            )
            Row(
                modifier = SidePadding.padding(top = PosterTop),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ShimmerBox(progress, Modifier.size(115.dp, 172.dp), RoundedCornerShape(14.dp))
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ShimmerBox(progress, Modifier.size(180.dp, 28.dp))
                    ShimmerBox(progress, Modifier.size(140.dp, 14.dp))
                }
            }
        }
        ShimmerBox(
            progress,
            SidePadding
                .fillMaxWidth()
                .height(60.dp),
            RoundedCornerShape(14.dp)
        )
        Row(modifier = SidePadding, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(2) {
                ShimmerBox(
                    progress,
                    Modifier
                        .weight(1f)
                        .height(50.dp),
                    RoundedCornerShape(12.dp)
                )
            }
        }
        Column(modifier = SidePadding, verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ShimmerBox(progress, Modifier.size(110.dp, 20.dp))
            ShimmerBox(progress, Modifier.fillMaxWidth().height(14.dp))
            ShimmerBox(progress, Modifier.fillMaxWidth().height(14.dp))
            ShimmerBox(progress, Modifier.fillMaxWidth(0.6f).height(14.dp))
        }
        CastRowSkeleton(contentPadding = RowPadding)
    }
}

@Composable
private fun Backdrop(imageUrl: String?, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(BackdropHeight)
    ) {
        MovieImage(
            url = imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
        // Darkens the top behind the buttons and fades the bottom into the screen.
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        0f to CineBlack.copy(alpha = 0.5f),
                        0.3f to Color.Transparent,
                        0.55f to Color.Transparent,
                        1f to CineBlack
                    )
                )
        )
    }
}

@Composable
private fun DetailsTopBar(
    isFavorite: Boolean,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CircleIconButton(
            icon = Icons.Filled.ArrowBackIosNew,
            contentDescription = "Back",
            tint = CineWhite,
            onClick = onBackClick
        )
        CircleIconButton(
            icon = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
            tint = if (isFavorite) CineRed else CineWhite,
            onClick = onFavoriteClick
        )
    }
}

@Composable
private fun CircleIconButton(
    icon: ImageVector,
    contentDescription: String,
    tint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(48.dp)
            .background(CineBlack.copy(alpha = 0.75f), CircleShape)
            .border(1.dp, CineWhite.copy(alpha = 0.15f), CircleShape)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun MovieHeader(
    title: String,
    tagline: String,
    posterUrl: String?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Poster(title = title, imageUrl = posterUrl)

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = CineWhite,
                fontFamily = CondensedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 34.sp,
                lineHeight = 34.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            // Many TMDB movies have no tagline.
            if (tagline.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = tagline,
                    color = CineTextSecondary,
                    fontStyle = FontStyle.Italic,
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
private fun Poster(title: String, imageUrl: String?, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(14.dp)
    Box(
        modifier = modifier
            .width(115.dp)
            .height(172.dp)
            .clip(shape)
            .background(CineBlack)
            .border(1.dp, CineWhite.copy(alpha = 0.2f), shape)
    ) {
        MovieImage(
            url = imageUrl,
            contentDescription = if (imageUrl != null) "$title poster" else null,
            // Keeps the border visible around the image.
            modifier = Modifier
                .fillMaxSize()
                .padding(1.dp)
                .clip(shape)
        )
        // Real posters already have the title printed on them.
        if (imageUrl == null) {
            Text(
                text = title.uppercase(),
                color = CineWhite,
                fontFamily = CondensedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                lineHeight = 16.sp,
                textAlign = TextAlign.Center,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(listOf(Color.Transparent, CineBlack))
                    )
                    .padding(start = 8.dp, end = 8.dp, top = 24.dp, bottom = 12.dp)
            )
        }
    }
}

private val previewMovies = listOf("Northern Hollow", "Glasshouse", "Velvet Static")
    .mapIndexed { index, title ->
        Movie(
            id = index,
            title = title,
            originalTitle = title,
            originalLanguage = "en",
            overview = "",
            posterPath = null,
            backdropPath = null,
            releaseDate = "2026-01-15",
            genreIds = emptyList(),
            popularity = 0.0,
            voteAverage = 7.9,
            voteCount = 100,
            adult = false,
            video = false,
            mediaType = null
        )
    }

private val previewState = MovieDetailsUiState(
    movie = SectionState.Success(
        MovieDetails(
            id = 1,
            title = "The Last Meridian",
            tagline = "Every horizon has a last light.",
            overview = "Twelve years after Earth lost contact with its last deep-space colony, " +
                "pilot Elena Voss volunteers for a one-way mission to the edge of the known " +
                "system, where a signal has started repeating her own name.",
            posterPath = null,
            backdropPath = null,
            releaseDate = "2026-03-13",
            runtimeMinutes = 148,
            genres = listOf("Science Fiction"),
            originalLanguage = "en",
            voteAverage = 8.4,
            voteCount = 12400
        )
    ),
    cast = SectionState.Success(
        listOf(
            CastMember("1", "Maya Okafor", "Cmdr. Elena Voss", null),
            CastMember("2", "Julian Reyes", "Theo Marsh", null),
            CastMember("3", "Ingrid Halvorsen", "Dr. Sana Ilves", null),
            CastMember("4", "Dev Raman", "Kit", null)
        )
    ),
    videoTrailers = SectionState.Success(
        listOf(
            MovieVideo("1", "Official Trailer", "", "YouTube", "Trailer", 1080, true, "", "en", "US"),
            MovieVideo("2", "Signal — Teaser", "", "YouTube", "Teaser", 1080, true, "", "en", "US")
        )
    ),
    similar = SectionState.Success(previewMovies),
    recommendation = SectionState.Success(previewMovies)
)

@Composable
private fun DetailsPreview(uiState: MovieDetailsUiState) {
    MovieDetailsContent(
        uiState = uiState,
        onBackClick = {},
        onMovieClick = {},
        onVideoClick = {},
        onRetryMovie = {},
        onRetryCast = {},
        onRetryVideos = {},
        onRetrySimilar = {},
        onRetryRecommendation = {}
    )
}

@Preview(name = "Loaded", showBackground = true, backgroundColor = 0xFF000000, heightDp = 1700)
@Composable
private fun MovieDetailsScreenPreview() {
    DetailsPreview(previewState)
}

@Preview(name = "Loading", showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun MovieDetailsScreenLoadingPreview() {
    DetailsPreview(MovieDetailsUiState())
}
