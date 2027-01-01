package com.example.cinaverse.features.movieDetails.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MovieImage
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

private val ThumbnailWidth = 224.dp
private val ThumbnailHeight = 126.dp
private val ThumbnailShape = RoundedCornerShape(12.dp)

@Composable
fun VideoRow(
    videos: List<MovieVideo>,
    onVideoClick: (MovieVideo) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(videos, key = { it.id }) { video ->
            VideoCard(video = video, onClick = { onVideoClick(video) })
        }
    }
}

@Composable
private fun VideoCard(video: MovieVideo, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(ThumbnailWidth)
            .clickable(onClickLabel = "Play video", onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(ThumbnailWidth, ThumbnailHeight)
                .clip(ThumbnailShape)
                .border(1.dp, CineWhite.copy(alpha = 0.15f), ThumbnailShape)
        ) {
            MovieImage(
                url = video.thumbnailUrl,
                contentDescription = null, // the title is right below
                modifier = Modifier.fillMaxSize()
            )
            PlayBadge(modifier = Modifier.align(Alignment.Center))
            Text(
                text = "${video.size}p",
                color = CineWhite,
                fontSize = 10.sp,
                lineHeight = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .background(CineBlack.copy(alpha = 0.7f), RoundedCornerShape(4.dp))
                    .padding(horizontal = 6.dp, vertical = 3.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = video.name,
            color = CineWhite,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "${video.type} · ${video.site}",
            color = CineTextHint,
            fontSize = 12.sp,
            maxLines = 1
        )
    }
}

@Composable
private fun PlayBadge(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(46.dp)
            .background(CineRed, CircleShape)
    ) {
        Icon(
            imageVector = Icons.Filled.PlayArrow,
            contentDescription = null,
            tint = CineWhite,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun VideoRowSkeleton(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    LazyRow(
        modifier = modifier.semantics { contentDescription = "Loading" },
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        userScrollEnabled = false
    ) {
        items(3) {
            Column {
                ShimmerBox(progress, Modifier.size(ThumbnailWidth, ThumbnailHeight), ThumbnailShape)
                Spacer(modifier = Modifier.height(10.dp))
                ShimmerBox(progress, Modifier.size(140.dp, 14.dp))
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun VideoRowPreview() {
    VideoRow(
        videos = listOf(
            MovieVideo("1", "Official Trailer", "", "YouTube", "Trailer", 1080, true, "", "en", "US"),
            MovieVideo("2", "Signal — Teaser", "", "YouTube", "Teaser", 1080, true, "", "en", "US")
        ),
        onVideoClick = {},
        contentPadding = PaddingValues(16.dp)
    )
}
