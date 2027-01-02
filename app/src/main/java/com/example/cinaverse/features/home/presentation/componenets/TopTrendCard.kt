package com.example.cinaverse.features.home.presentation.componenets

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.core.ui.components.MovieImage
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineWhite


@Composable
fun TopTrendCard(
    title: String,
    rating: Double,
    year: String,
    genres: String,
    imageUrl: String?,
    isInWatchlist: Boolean,
    onDetailsClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(400.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        MovieImage(
            url = imageUrl,
            contentDescription = title,
            modifier = Modifier.fillMaxSize(),
        )

        GradientOverlay(modifier = Modifier.matchParentSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            FeaturedBadge()

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = title,
                color = CineWhite,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            MovieMetaRow(rating = rating, year = year, genres = genres)

            Spacer(modifier = Modifier.height(16.dp))

            CardActions(
                isInWatchlist = isInWatchlist,
                onDetailsClick = onDetailsClick,
                onBookmarkClick = onBookmarkClick
            )
        }
    }
}


@Composable
private fun GradientOverlay(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(
            Brush.verticalGradient(
                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)),
                startY = 400f
            )
        )
    )
}

@Composable
private fun FeaturedBadge(modifier: Modifier = Modifier) {
    Text(
        text = "FEATURED",
        color = CineWhite,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        modifier = modifier
            .background(CineRed, RoundedCornerShape(6.dp))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    )
}

// ★ 8.4  •  2026  •  Sci-Fi, Drama
@Composable
private fun MovieMetaRow(
    rating: Double,
    year: String,
    genres: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0xFFFFC107),
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = " $rating",
                color = CineWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
        DotSeparator()
        MetaText(year)
        DotSeparator()
        MetaText(genres)
    }
}

@Composable
private fun MetaText(text: String) {
    Text(
        text = text,
        color = CineWhite.copy(alpha = 0.7f),
        fontSize = 14.sp
    )
}

@Composable
private fun DotSeparator() {
    Box(
        modifier = Modifier
            .size(4.dp)
            .background(CineWhite.copy(alpha = 0.5f), CircleShape)
    )
}

@Composable
private fun CardActions(
    isInWatchlist: Boolean,
    onDetailsClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onDetailsClick,
            modifier = Modifier
                .weight(1f)
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = CineRed,
                contentColor = CineWhite
            )
        ) {
            Text(
                text = "View Details",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        BookmarkButton(isInWatchlist = isInWatchlist, onClick = onBookmarkClick)
    }
}

@Composable
private fun BookmarkButton(
    isInWatchlist: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(52.dp)
            .background(Color(0xFF1C1C1C).copy(alpha = 0.7f), shape)
            .border(1.dp, Color(0xFF3A3A3A), shape)
    ) {
        Icon(
            imageVector = if (isInWatchlist) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
            contentDescription = if (isInWatchlist) "Remove from watchlist" else "Save to watchlist",
            tint = if (isInWatchlist) CineRed else CineWhite
        )
    }
}

// ======================= Preview =======================

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun TopTrendCardPreview() {
    TopTrendCard(
        title = "The Last Meridian",
        rating = 8.4,
        year = "2026",
        genres = "Sci-Fi, Drama",
        imageUrl = null,
        isInWatchlist = false,
        onDetailsClick = {},
        onBookmarkClick = {},
        modifier = Modifier.padding(16.dp)
    )
}