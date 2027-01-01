package com.example.cinaverse.features.explore.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cinaverse.core.ui.components.BaseScreen

@Composable
fun ExploreScreen(modifier: Modifier = Modifier) {
    BaseScreen(
        title = "Explore",
        message = "Browse movies by genre and mood. Coming soon.",
        icon = Icons.Outlined.Explore,
        modifier = modifier
    )
}

@Preview
@Composable
private fun ExploreScreenPreview() {
    ExploreScreen()
}
