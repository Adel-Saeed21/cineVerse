package com.example.cinaverse.features.search.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cinaverse.core.ui.components.BaseScreen

@Composable
fun SearchScreen(modifier: Modifier = Modifier) {
    BaseScreen(
        title = "Search",
        message = "Find any movie by name. Coming soon.",
        icon = Icons.Filled.Search,
        modifier = modifier
    )
}

@Preview
@Composable
private fun SearchScreenPreview() {
    SearchScreen()
}
