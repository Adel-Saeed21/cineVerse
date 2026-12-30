package com.example.cinaverse.features.home.presentation.componenets

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import com.example.cinaverse.R

private val ImagePlaceholder = ColorPainter(Color(0xFF1C1C1C))

/** Loads a remote movie image, falling back to the app artwork when it is missing or fails. */
@Composable
fun MovieImage(
    url: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    val fallback = painterResource(id = R.drawable.cinaverse)
    AsyncImage(
        model = url,
        contentDescription = contentDescription,
        placeholder = ImagePlaceholder,
        error = fallback,
        fallback = fallback,
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}
