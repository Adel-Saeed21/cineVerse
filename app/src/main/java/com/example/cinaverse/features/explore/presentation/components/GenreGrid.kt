package com.example.cinaverse.features.explore.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineWhite
import com.example.cinaverse.ui.theme.CondensedFont

/** A soft light; [x], [y] and [radius] are fractions of the tile's width and height. */
private class Glow(val color: Color, val x: Float, val y: Float, val radius: Float = 0.6f)

private class GenreTile(val id: Int, val name: String, val glows: List<Glow>)

private val ActionGlow = listOf(Glow(Color(0xFF8A3A12), 0.6f, 0.1f))
private val AnimationGlow = listOf(Glow(Color(0xFF4A2F96), 0.55f, 0.25f))
private val ComedyGlow = listOf(Glow(Color(0xFFD08A45), 0.7f, 0f, radius = 0.95f))
private val CrimeGlow = listOf(
    Glow(Color(0xFF9C1733), 0.85f, 0.15f, radius = 0.4f),
    Glow(Color(0xFF0E5A4C), 0.2f, 0.75f, radius = 0.45f)
)
private val DarkGlow = listOf(Glow(Color(0xFF6A6A6A), 0.5f, 0.2f, radius = 0.45f))
private val SciFiGlow = listOf(Glow(Color(0xFF3F6796), 0.5f, 0.25f, radius = 0.5f))

private val MovieGenreTiles = listOf(
    GenreTile(28, "Action", ActionGlow),
    GenreTile(16, "Animation", AnimationGlow),
    GenreTile(35, "Comedy", ComedyGlow),
    GenreTile(80, "Crime", CrimeGlow),
    GenreTile(27, "Horror", DarkGlow),
    GenreTile(878, "Science Fiction", SciFiGlow)
)

@Composable
fun GenreGrid(
    onGenreClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        MovieGenreTiles.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { genre ->
                    GenreCard(
                        genre = genre,
                        onClick = { onGenreClick(genre.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun GenreCard(genre: GenreTile, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(14.dp)
    Box(
        modifier = modifier
            .height(104.dp)
            .clip(shape)
            .background(Color(0xFF0E0E10))
            .drawBehind { genre.glows.forEach { drawGlow(it) } }
            .border(1.dp, CineWhite.copy(alpha = 0.12f), shape)
            .clickable(onClick = onClick)
            .padding(14.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        Text(
            text = genre.name,
            color = CineWhite,
            fontFamily = CondensedFont,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

private fun DrawScope.drawGlow(glow: Glow) {
    drawRect(
        Brush.radialGradient(
            colors = listOf(glow.color, Color.Transparent),
            center = Offset(size.width * glow.x, size.height * glow.y),
            radius = size.width * glow.radius
        )
    )
}

@Preview(widthDp = 340)
@Composable
private fun GenreGridPreview() {
    GenreGrid(onGenreClick = {})
}
