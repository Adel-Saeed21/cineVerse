package com.example.cinaverse.core.navigation

import com.example.cinaverse.features.movieDetails.presentation.MovieDetailsViewModel

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object Home : Screen("home")
    data object MovieDetails : Screen("movie_details/{${MovieDetailsViewModel.MOVIE_ID_ARG}}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
}