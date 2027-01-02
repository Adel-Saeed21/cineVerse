package com.example.cinaverse.core.navigation

import com.example.cinaverse.features.movieDetails.presentation.MovieDetailsViewModel

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")

    /** Hosts the bottom navigation bar and the tab screens below. */
    data object Main : Screen("main")
    data object Home : Screen("home")
    data object Explore : Screen("explore")
    data object Search : Screen("search")
    data object Watchlist : Screen("watchlist")

    data object Favorites : Screen("favorites")

    data object MovieDetails : Screen("movie_details/{${MovieDetailsViewModel.MOVIE_ID_ARG}}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
}