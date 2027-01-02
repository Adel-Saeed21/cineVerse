package com.example.cinaverse.core.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.cinaverse.features.favorites.presentation.FavoritesScreen
import com.example.cinaverse.features.main.presentation.MainScreen
import com.example.cinaverse.features.movieDetails.presentation.MovieDetailsScreen
import com.example.cinaverse.features.movieDetails.presentation.MovieDetailsViewModel
import com.example.cinaverse.features.splash.presentation.SplashScreen
import com.example.cinaverse.features.welcome.presentation.WelcomeScreen

@Composable
fun CinaVerseNavHost(
    navController: NavHostController,
    appStartViewModel: AppStartViewModel = hiltViewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(appStartViewModel.screenAfterSplash.route) {
                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStartedClick = dropUnlessResumed {
                    appStartViewModel.onWelcomeCompleted()
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Welcome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.Main.route) {
            MainScreen(
                onMovieClick = { navController.navigate(Screen.MovieDetails.createRoute(it)) },
                onFavoriteClick = dropUnlessResumed {
                    navController.navigate(Screen.Favorites.route)
                }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onBackClick = dropUnlessResumed { navController.popBackStack() },
                onMovieClick = { navController.navigate(Screen.MovieDetails.createRoute(it)) }
            )
        }

        composable(
            route = Screen.MovieDetails.route,
            arguments = listOf(
                navArgument(MovieDetailsViewModel.MOVIE_ID_ARG) { type = NavType.IntType }
            )
        ) {
            MovieDetailsScreen(
                // Ignores a second quick tap, which would also close the screen underneath.
                onBackClick = dropUnlessResumed { navController.popBackStack() },
                onMovieClick = { navController.navigate(Screen.MovieDetails.createRoute(it)) }
            )
        }
    }
}
