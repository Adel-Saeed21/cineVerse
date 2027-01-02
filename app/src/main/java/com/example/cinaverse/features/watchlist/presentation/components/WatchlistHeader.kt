package com.example.cinaverse.features.watchlist.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

/** [movieCount] is null while the saved list is still being read. */
@Composable
fun WatchlistHeader(movieCount: Int?, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Watchlist",
                color = CineWhite,
                fontSize = 30.sp,
                lineHeight = 36.sp,
                fontWeight = FontWeight.Black
            )
            Text(
                text = when (movieCount) {
                    null -> ""
                    1 -> "1 movie · saved on this device"
                    else -> "$movieCount movies · saved on this device"
                },
                color = CineTextHint,
                fontSize = 13.sp
            )
        }

        if (movieCount != null && movieCount > 0) {
            Text(
                text = movieCount.toString(),
                color = CineWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(CineRed, CircleShape)
                    .padding(horizontal = 20.dp, vertical = 7.dp)
                    // The line under the title already announces the count.
                    .clearAndSetSemantics {}
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun WatchlistHeaderPreview() {
    WatchlistHeader(movieCount = 6)
}
