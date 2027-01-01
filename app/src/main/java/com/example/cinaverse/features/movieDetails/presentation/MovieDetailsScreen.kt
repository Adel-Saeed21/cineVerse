package com.example.cinaverse.features.movieDetails.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.style.Style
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
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.example.cinaverse.features.home.presentation.componenets.MovieImage
import com.example.cinaverse.features.movieDetails.presentation.components.MovieStatsBar
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite

private val BackdropHeight = 350.dp
private val PosterTop = 320.dp

private val CondensedFont = FontFamily(
    Font(DeviceFontFamilyName("sans-serif-condensed"), weight = FontWeight.Bold)
)

@Composable
fun MovieDetailsScreen(
    modifier: Modifier = Modifier,
    title: String = "The Last Meridian",
    tagline: String = "Every horizon has a last light.",
    backdropUrl: String? = null,
    posterUrl: String? = null,
    onBackClick: () -> Unit = {}
) {
    var isFavorite by rememberSaveable { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
        ) {
            // The poster row overlaps the bottom of the backdrop.
            Box {
                Backdrop(imageUrl = backdropUrl)
                MovieHeader(
                    title = title,
                    tagline = tagline,
                    posterUrl = posterUrl,
                    modifier = Modifier.padding(top = PosterTop, start = 24.dp, end = 24.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            MovieStatsBar(
                rating = "8.4",
                votes = "12.4K votes",
                runtime = "2h 28m",
                releaseDay = "Mar 13",
                releaseYear = "2026",
                languageCode = "EN",
                languageName = "English",
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        DetailsTopBar(
            isFavorite = isFavorite,
            onBackClick = onBackClick,
            onFavoriteClick = { isFavorite = !isFavorite }
        )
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

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun MovieDetailsScreenPreview() {
    MovieDetailsScreen()
}
