package com.example.cinaverse.features.search.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MovieImage
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.ui.theme.CineWhite

// Shared by the rows of trending searches and top matches.

internal val RowDivider = Color(0xFF1F1F1F)
private val ThumbnailShape = RoundedCornerShape(6.dp)
private val ThumbnailSize = Modifier.size(width = 42.dp, height = 60.dp)

@Composable
internal fun PosterThumbnail(url: String?) {
    MovieImage(
        url = url,
        contentDescription = null, // The title is next to it.
        modifier = ThumbnailSize
            .clip(ThumbnailShape)
            .border(1.dp, CineWhite.copy(alpha = 0.1f), ThumbnailShape)
    )
}

@Composable
internal fun MovieRowsSkeleton(itemCount: Int, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    Column(
        modifier = modifier.semantics { contentDescription = "Loading" },
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        repeat(itemCount) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ShimmerBox(progress, ThumbnailSize, ThumbnailShape)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ShimmerBox(progress, Modifier.size(160.dp, 14.dp))
                    ShimmerBox(progress, Modifier.size(80.dp, 12.dp))
                }
            }
        }
    }
}
