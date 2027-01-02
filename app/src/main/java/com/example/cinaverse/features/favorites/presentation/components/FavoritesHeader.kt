package com.example.cinaverse.features.favorites.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineWhite

@Composable
fun FavoritesHeader(
    movieCount: Int?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Same circle as the heart button on Home that opens this screen.
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .size(48.dp)
                .background(Color(0xFF1C1C1C), CircleShape)
                .border(1.dp, Color(0xFF303030), CircleShape)
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBackIosNew,
                contentDescription = "Back",
                tint = CineWhite,
                modifier = Modifier.size(18.dp)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = "Favorites",
                color = CineWhite,
                fontSize = 26.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Black
            )
            Text(
                text = when (movieCount) {
                    null -> ""
                    1 -> "1 movie you love"
                    else -> "$movieCount movies you love"
                },
                color = CineTextHint,
                fontSize = 13.sp
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun FavoritesHeaderPreview() {
    FavoritesHeader(movieCount = 6, onBackClick = {})
}
