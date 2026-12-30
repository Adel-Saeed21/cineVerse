package com.example.cinaverse.features.home.presentation.componenets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.rememberShimmerProgress

// Sizes mirror the real cards so the content does not jump when it replaces the skeleton.

private val LoadingSemantics = Modifier.semantics { contentDescription = "Loading" }

@Composable
fun TopTrendCardSkeleton(modifier: Modifier = Modifier) {
    ShimmerBox(
        progress = rememberShimmerProgress(),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
            .then(LoadingSemantics)
            .fillMaxWidth()
            .height(400.dp)
    )
}

@Composable
fun PosterRowSkeleton(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    spacing: Dp = 12.dp,
    itemStartPadding: Dp = 0.dp
) {
    val progress = rememberShimmerProgress()
    LazyRow(
        modifier = modifier.then(LoadingSemantics),
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        userScrollEnabled = false
    ) {
        items(5) {
            Column(modifier = Modifier.padding(start = itemStartPadding)) {
                ShimmerBox(progress, Modifier.size(130.dp, 190.dp), RoundedCornerShape(14.dp))
                Spacer(modifier = Modifier.height(12.dp))
                ShimmerBox(progress, Modifier.size(100.dp, 14.dp))
                Spacer(modifier = Modifier.height(8.dp))
                ShimmerBox(progress, Modifier.size(70.dp, 12.dp))
            }
        }
    }
}

@Composable
fun UpcomingRowSkeleton(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    LazyRow(
        modifier = modifier.then(LoadingSemantics),
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        userScrollEnabled = false
    ) {
        items(3) {
            Column(modifier = Modifier.width(260.dp)) {
                ShimmerBox(progress, Modifier.size(260.dp, 146.dp), RoundedCornerShape(14.dp))
                Spacer(modifier = Modifier.height(10.dp))
                ShimmerBox(progress, Modifier.size(160.dp, 14.dp))
            }
        }
    }
}

@Composable
fun TopRatedListSkeleton(itemCount: Int, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    Column(
        modifier = modifier
            .then(LoadingSemantics)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
    ) {
        repeat(itemCount) { TopRatedRowSkeleton(progress) }
    }
}

@Composable
private fun TopRatedRowSkeleton(progress: State<Float>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        ShimmerBox(progress, Modifier.size(60.dp, 90.dp), RoundedCornerShape(8.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ShimmerBox(progress, Modifier.size(150.dp, 14.dp))
            ShimmerBox(progress, Modifier.size(110.dp, 12.dp))
            ShimmerBox(progress, Modifier.size(80.dp, 12.dp))
        }
        ShimmerBox(progress, Modifier.size(44.dp, 48.dp), RoundedCornerShape(10.dp))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun PosterRowSkeletonPreview() {
    PosterRowSkeleton(contentPadding = PaddingValues(16.dp))
}
