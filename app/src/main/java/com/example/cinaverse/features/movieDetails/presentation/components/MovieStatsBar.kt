package com.example.cinaverse.features.movieDetails.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CinaStarColor
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

private val StatsShape = RoundedCornerShape(14.dp)
private val StatsBackground = Color(0xFF161616)
private val StatsLineColor = Color(0xFF262626)

@Composable
fun MovieStatsBar(
    rating: String,
    votes: String,
    runtime: String,
    releaseDay: String,
    releaseYear: String,
    languageCode: String,
    languageName: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            // Makes the row as tall as its tallest item, so the dividers can fill it.
            .height(IntrinsicSize.Min)
            .clip(StatsShape)
            .background(StatsBackground)
            .border(1.dp, StatsLineColor, StatsShape)
    ) {
        StatItem(
            value = rating,
            label = votes,
            showStar = true,
            modifier = Modifier.weight(1f)
        )
        VerticalDivider(color = StatsLineColor)
        StatItem(value = runtime, label = "Runtime", modifier = Modifier.weight(1f))
        VerticalDivider(color = StatsLineColor)
        StatItem(value = releaseDay, label = releaseYear, modifier = Modifier.weight(1f))
        VerticalDivider(color = StatsLineColor)
        StatItem(value = languageCode, label = languageName, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun StatItem(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    showStar: Boolean = false
) {
    Column(
        modifier = modifier.padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (showStar) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null, // decorative, the text already gives the rating
                    tint = CinaStarColor,
                    modifier = Modifier.size(12.dp)
                )
            }
            Text(
                text = value,
                color = CineWhite,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(
            text = label,
            color = CineTextHint,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000, widthDp = 360)
@Composable
private fun MovieStatsBarPreview() {
    MovieStatsBar(
        rating = "8.4",
        votes = "12.4K votes",
        runtime = "2h 28m",
        releaseDay = "Mar 13",
        releaseYear = "2026",
        languageCode = "EN",
        languageName = "English",
        modifier = Modifier.padding(24.dp)
    )
}
