package com.example.cinaverse.features.explore.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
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
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite
import com.example.cinaverse.ui.theme.CondensedFont

val TrendingCardWidth = 300.dp
val TrendingCardHeight = 172.dp
val TrendingCardShape = RoundedCornerShape(14.dp)

@Composable
fun TrendingWideCard(
    rank: Int,
    title: String,
    rating: Double,
    year: String,
    genres: String,
    imageUrl: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(TrendingCardWidth)
            .clickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(TrendingCardHeight)
                .clip(TrendingCardShape)
                .border(1.dp, CineWhite.copy(alpha = 0.12f), TrendingCardShape)
        ) {
            MovieImage(
                url = imageUrl,
                contentDescription = null,
                modifier = Modifier.matchParentSize()
            )
            // Keeps the title readable on bright images.
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            0.35f to Color.Transparent,
                            1f to Color.Black.copy(alpha = 0.9f)
                        )
                    )
            )
            Text(
                text = "#$rank",
                color = CineWhite,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
                    .background(CineRed, RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            )
            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = title,
                    color = CineWhite,
                    fontFamily = CondensedFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 23.sp,
                    lineHeight = 26.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = rating.toString(),
                        color = CineWhite,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Text(
            text = listOf(year, genres).filter { it.isNotBlank() }.joinToString(" · "),
            color = CineTextHint,
            fontSize = 13.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview
@Composable
private fun TrendingWideCardPreview() {
    TrendingWideCard(
        rank = 1,
        title = "The Last Meridian",
        rating = 8.4,
        year = "2026",
        genres = "Sci-Fi, Drama",
        imageUrl = null,
        onClick = {}
    )
}
