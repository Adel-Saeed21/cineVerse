package com.example.cinaverse.features.watchlist.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cinaverse.core.ui.components.StateMessage
import com.example.cinaverse.core.ui.components.StatePrimaryButton
import com.example.cinaverse.core.ui.components.StateTextButton
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineWhite

@Composable
fun EmptyWatchlist(
    onExploreClick: () -> Unit,
    onTrendingClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    StateMessage(
        title = "Your watchlist is empty",
        message = "Tap Watchlist on any movie to save it for later. " +
            "Your list stays on this device.",
        picture = { CardFan() },
        modifier = modifier
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        StatePrimaryButton(text = "Explore Movies", onClick = onExploreClick)
        Spacer(modifier = Modifier.height(8.dp))
        StateTextButton(text = "Browse what's trending", onClick = onTrendingClick)
    }
}

/** A glowing card in front of two empty ones, with a bookmark at the bottom. */
@Composable
private fun CardFan() {
    val shape = RoundedCornerShape(12.dp)
    Box(
        modifier = Modifier.size(width = 190.dp, height = 176.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        EmptyCard(modifier = Modifier.offset(x = (-44).dp, y = 16.dp).rotate(-9f))
        EmptyCard(modifier = Modifier.offset(x = 44.dp, y = 16.dp).rotate(9f))
        Box(
            modifier = Modifier
                .size(width = 96.dp, height = 142.dp)
                .clip(shape)
                .background(Color(0xFF0E0405))
                .drawBehind {
                    drawRect(
                        Brush.radialGradient(
                            colors = listOf(Color(0xFFE8333A), Color.Transparent),
                            center = Offset(size.width / 2, size.height * 0.32f),
                            radius = size.width * 0.5f
                        )
                    )
                }
                .border(1.dp, CineWhite.copy(alpha = 0.15f), shape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .size(58.dp)
                .background(CineBlack, RoundedCornerShape(21.dp)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(CineRed, RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.BookmarkAdd,
                    contentDescription = null,
                    tint = CineWhite,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun EmptyCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(width = 92.dp, height = 138.dp)
            .background(Color(0xFF101010), RoundedCornerShape(12.dp))
            .drawBehind {
                drawRoundRect(
                    color = Color(0xFF333333),
                    cornerRadius = CornerRadius(12.dp.toPx()),
                    style = Stroke(
                        width = 1.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(
                            floatArrayOf(4.dp.toPx(), 3.dp.toPx())
                        )
                    )
                )
            }
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000, widthDp = 340)
@Composable
private fun EmptyWatchlistPreview() {
    EmptyWatchlist(onExploreClick = {}, onTrendingClick = {})
}
