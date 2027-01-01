package com.example.cinaverse.features.movieDetails.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineWhite

private val ActionShape = RoundedCornerShape(12.dp)
private val ActionPadding = PaddingValues(horizontal = 12.dp)

@Composable
fun DetailsActions(
    isTrailerAvailable: Boolean,
    isInWatchlist: Boolean,
    onWatchTrailerClick: () -> Unit,
    onWatchlistClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onWatchTrailerClick,
            enabled = isTrailerAvailable,
            shape = ActionShape,
            contentPadding = ActionPadding,
            colors = ButtonDefaults.buttonColors(
                containerColor = CineRed,
                contentColor = CineWhite,
                disabledContainerColor = CineRed.copy(alpha = 0.35f),
                disabledContentColor = CineWhite.copy(alpha = 0.5f)
            ),
            modifier = Modifier
                .weight(1f)
                .height(50.dp)
        ) {
            ActionLabel(icon = Icons.Filled.PlayArrow, text = "Watch Trailer")
        }
        OutlinedButton(
            onClick = onWatchlistClick,
            shape = ActionShape,
            contentPadding = ActionPadding,
            border = BorderStroke(1.dp, Color(0xFF3A3A3A)),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFF161616),
                contentColor = CineWhite
            ),
            modifier = Modifier
                .weight(1f)
                .height(50.dp)
        ) {
            ActionLabel(
                icon = if (isInWatchlist) Icons.Filled.Check else Icons.Filled.Add,
                text = "Watchlist"
            )
        }
    }
}

@Composable
private fun ActionLabel(icon: ImageVector, text: String) {
    Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp))
    Spacer(modifier = Modifier.width(8.dp))
    Text(text = text, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1)
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun DetailsActionsPreview() {
    DetailsActions(
        isTrailerAvailable = true,
        isInWatchlist = false,
        onWatchTrailerClick = {},
        onWatchlistClick = {}
    )
}
