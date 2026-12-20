package com.example.cinaverse.features.home.presentation.componenets

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.R
import com.example.cinaverse.ui.theme.CineWhite

@Composable
fun TrendingMovieCard(
    rank: Int,
    title: String,
    rating: Double,
    year: String,
    genre: String,
    @DrawableRes imageRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        RankNumber(
            rank = rank,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 95.dp)
        )

        MoviePosterCard(
            title = title,
            rating = rating,
            year = year,
            genre = genre,
            imageRes = imageRes,
            onClick = onClick,
            modifier = Modifier.padding(start = 36.dp)
        )
    }
}

@Composable
private fun RankNumber(rank: Int, modifier: Modifier = Modifier) {
    Text(
        text = rank.toString(),
        modifier = modifier,
        color = CineWhite.copy(alpha = 0.25f),
        style = TextStyle(
            fontSize = 120.sp,
            fontWeight = FontWeight.Black,
            drawStyle = Stroke(width = 4f)
        )
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun TrendingMovieCardPreview() {
    TrendingMovieCard(
        rank = 1,
        title = "The Last Meridian",
        rating = 8.4,
        year = "2026",
        genre = "Sci-Fi",
        imageRes = R.drawable.cinaverse,
        onClick = {}
    )
}