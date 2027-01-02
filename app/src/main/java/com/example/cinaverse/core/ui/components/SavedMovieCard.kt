package com.example.cinaverse.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CinaStarColor
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

private val PosterShape = RoundedCornerShape(10.dp)

/**
 * A movie the user saved, with a button on the poster to remove it.
 * Fills the width it is given, so the grid decides how large the poster is.
 */
@Composable
fun SavedMovieCard(
    title: String,
    rating: Double,
    year: String,
    posterUrl: String?,
    removeDescription: String,
    onClick: () -> Unit,
    onRemoveClick: () -> Unit,
    modifier: Modifier = Modifier,
    removeIcon: ImageVector = Icons.Filled.Close,
    removeIconTint: Color = CineWhite
) {
    Column(modifier = modifier.clickable(onClick = onClick)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f / 3f)
                .clip(PosterShape)
                .border(1.dp, CineWhite.copy(alpha = 0.12f), PosterShape)
        ) {
            MovieImage(
                url = posterUrl,
                contentDescription = null, // The title below already names the movie.
                modifier = Modifier.matchParentSize()
            )
            RemoveButton(
                icon = removeIcon,
                tint = removeIconTint,
                description = removeDescription,
                onClick = onRemoveClick,
                modifier = Modifier.align(Alignment.TopEnd)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            color = CineWhite,
            fontSize = 13.sp,
            lineHeight = 17.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(2.dp))

        RatingAndYear(rating = rating, year = year)
    }
}

@Composable
private fun RemoveButton(
    icon: ImageVector,
    tint: Color,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // The touch area is larger than the visible circle.
    Box(
        modifier = modifier
            .size(40.dp)
            .clip(CircleShape)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .background(CineBlack.copy(alpha = 0.65f), CircleShape)
                .border(1.dp, CineWhite.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = description,
                tint = tint,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun RatingAndYear(rating: Double, year: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = CinaStarColor,
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = rating.toString(),
            color = CineWhite,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
        if (year.isNotBlank()) {
            Text(text = " · $year", color = CineTextHint, fontSize = 11.sp, maxLines = 1)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun SavedMovieCardPreview() {
    SavedMovieCard(
        title = "The Last Meridian",
        rating = 8.4,
        year = "2026",
        posterUrl = null,
        removeDescription = "Remove",
        onClick = {},
        onRemoveClick = {},
        modifier = Modifier.width(104.dp)
    )
}
