package com.example.cinaverse.features.main.presentation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cinaverse.core.navigation.Screen
import com.example.cinaverse.features.explore.presentation.ExploreScreen
import com.example.cinaverse.features.home.presentation.HomeScreen
import com.example.cinaverse.features.main.presentation.components.BottomNavItem
import com.example.cinaverse.features.main.presentation.components.CinaVerseBottomBar
import com.example.cinaverse.features.search.presentation.SearchScreen
import com.example.cinaverse.features.watchlist.presentation.WatchlistScreen
import com.example.cinaverse.ui.theme.CineBlack

/**
 * Shows the bottom bar and the selected tab. Tabs live in their own nav host, so screens in the
 * app-level one (such as movie details) open full screen, without the bar.
 */
@Composable
fun MainScreen(
    onMovieClick: (Int) -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tabNavController = rememberNavController()
    val currentEntry by tabNavController.currentBackStackEntryAsState()
    val currentRoute = currentEntry?.destination?.route
    val selectedItem = BottomNavItem.entries.find { it.screen.route == currentRoute }
        ?: BottomNavItem.Home

    Scaffold(
        modifier = modifier,
        containerColor = CineBlack,
        // Each tab handles the status bar itself; the bottom bar handles the navigation bar.
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            CinaVerseBottomBar(
                selectedItem = selectedItem,
                onItemClick = { tabNavController.navigateToTab(it.screen) }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = tabNavController,
            startDestination = Screen.Home.route,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(onMovieClick = onMovieClick, onFavoriteClick = onFavoriteClick)
            }
            composable(Screen.Explore.route) { ExploreScreen(onMovieClick = onMovieClick) }
            composable(Screen.Search.route) {
                SearchScreen(
                    onMovieClick = onMovieClick,
                    onWatchlistClick = { tabNavController.navigateToTab(Screen.Watchlist) }
                )
            }
            composable(Screen.Watchlist.route) {
                WatchlistScreen(
                    onMovieClick = onMovieClick,
                    onExploreClick = { tabNavController.navigateToTab(Screen.Explore) },
                    onTrendingClick = { tabNavController.navigateToTab(Screen.Home) }
                )
            }
        }
    }
}

/** Switches tab, keeping each tab's state and leaving only Home underneath for the back button. */
private fun NavHostController.navigateToTab(screen: Screen) {
    navigate(screen.route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
