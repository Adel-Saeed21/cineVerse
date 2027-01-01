package com.example.cinaverse.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.rememberShimmerProgress

// Sizes mirror MoviePosterCard so the content does not jump when it replaces the skeleton.
@Composable
fun PosterRowSkeleton(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    spacing: Dp = 12.dp,
    itemStartPadding: Dp = 0.dp,
    posterWidth: Dp = 130.dp,
    posterHeight: Dp = 190.dp
) {
    val progress = rememberShimmerProgress()
    LazyRow(
        modifier = modifier.semantics { contentDescription = "Loading" },
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        userScrollEnabled = false
    ) {
        items(5) {
            Column(modifier = Modifier.padding(start = itemStartPadding)) {
                ShimmerBox(progress, Modifier.size(posterWidth, posterHeight), RoundedCornerShape(14.dp))
                Spacer(modifier = Modifier.height(12.dp))
                ShimmerBox(progress, Modifier.size(100.dp, 14.dp))
                Spacer(modifier = Modifier.height(8.dp))
                ShimmerBox(progress, Modifier.size(70.dp, 12.dp))
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun PosterRowSkeletonPreview() {
    PosterRowSkeleton(contentPadding = PaddingValues(16.dp))
}
