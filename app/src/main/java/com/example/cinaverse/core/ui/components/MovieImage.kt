package com.example.cinaverse.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.example.cinaverse.R

private val ImagePlaceholder = ColorPainter(Color(0xFF1C1C1C))

@Composable
fun MovieImage(
    url: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    var hasFailed by remember(url) { mutableStateOf(false) }
    AsyncImage(
        model = if (url == null || hasFailed) R.drawable.cinaverse else url,
        contentDescription = contentDescription,
        placeholder = ImagePlaceholder,
        error = ImagePlaceholder,
        onError = { hasFailed = true },
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}
