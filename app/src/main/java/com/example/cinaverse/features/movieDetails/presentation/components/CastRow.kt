package com.example.cinaverse.features.movieDetails.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.core.ui.ShimmerBox
import com.example.cinaverse.core.ui.components.MovieImage
import com.example.cinaverse.core.ui.rememberShimmerProgress
import com.example.cinaverse.features.movieDetails.domain.model.CastMember
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

private val AvatarSize = 72.dp
private val ItemWidth = 84.dp
private val AvatarBackground = Brush.verticalGradient(
    listOf(Color(0xFF3A3A3A), Color(0xFF161616))
)

@Composable
fun CastRow(
    cast: List<CastMember>,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(cast, key = { it.creditId }) { member -> CastItem(member) }
    }
}

@Composable
private fun CastItem(member: CastMember, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.width(ItemWidth),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Avatar(member)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = member.name,
            color = CineWhite,
            fontSize = 12.sp,
            lineHeight = 15.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        if (member.character.isNotBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = member.character,
                color = CineTextHint,
                fontSize = 11.sp,
                lineHeight = 14.sp,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun Avatar(member: CastMember) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(AvatarSize)
            .clip(CircleShape)
            .background(AvatarBackground)
            .border(1.dp, CineWhite.copy(alpha = 0.15f), CircleShape)
    ) {
        val photoUrl = member.profileUrl
        if (photoUrl != null) {
            MovieImage(
                url = photoUrl,
                contentDescription = null, // the name is right below
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(
                text = member.initials,
                color = CineWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CastRowSkeleton(contentPadding: PaddingValues, modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    LazyRow(
        modifier = modifier.semantics { contentDescription = "Loading" },
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        userScrollEnabled = false
    ) {
        items(5) {
            Column(
                modifier = Modifier.width(ItemWidth),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ShimmerBox(progress, Modifier.size(AvatarSize), CircleShape)
                Spacer(modifier = Modifier.height(10.dp))
                ShimmerBox(progress, Modifier.size(64.dp, 12.dp))
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun CastRowPreview() {
    CastRow(
        cast = listOf(
            CastMember("1", "Maya Okafor", "Cmdr. Elena Voss", null),
            CastMember("2", "Julian Reyes", "Theo Marsh", null),
            CastMember("3", "Ingrid Halvorsen", "Dr. Sana Ilves", null)
        ),
        contentPadding = PaddingValues(16.dp)
    )
}
