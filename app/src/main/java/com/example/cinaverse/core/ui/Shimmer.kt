package com.example.cinaverse.core.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

private val ShimmerBase = Color(0xFF1C1C1C)
private val ShimmerHighlight = Color(0xFF383838)
private val ShimmerColors = listOf(ShimmerBase, ShimmerHighlight, ShimmerBase)

/** Create once per skeleton and share it, so all of its boxes sweep together. */
@Composable
fun rememberShimmerProgress(): State<Float> =
    rememberInfiniteTransition(label = "shimmer").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(durationMillis = 1200, easing = LinearEasing)),
        label = "shimmerProgress"
    )

@Composable
fun ShimmerBox(
    progress: State<Float>,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(4.dp)
) {
    Box(
        modifier = modifier
            .clip(shape)
            // progress is read while drawing, so the animation never triggers recomposition
            .drawBehind {
                val startX = size.width * (progress.value * 2f - 1f)
                drawRect(
                    Brush.linearGradient(
                        colors = ShimmerColors,
                        start = Offset(startX, 0f),
                        end = Offset(startX + size.width, 0f)
                    )
                )
            }
    )
}
