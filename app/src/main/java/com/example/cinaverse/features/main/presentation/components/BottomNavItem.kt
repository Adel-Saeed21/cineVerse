package com.example.cinaverse.features.main.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.cinaverse.core.navigation.Screen

enum class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector
) {
    Home(Screen.Home, "Home", Icons.Filled.Home),
    Explore(Screen.Explore, "Explore", Icons.Outlined.Explore),
    Search(Screen.Search, "Search", Icons.Filled.Search),
    Watchlist(Screen.Watchlist, "Watchlist", Icons.Filled.BookmarkBorder)
}
