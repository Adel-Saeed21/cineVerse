package com.example.cinaverse

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.cinaverse.core.navigation.CinaVerseNavHost
import com.example.cinaverse.features.movieDetails.presentation.MovieDetailsScreen

@Composable
fun CinaVerse() {
//    val navController = rememberNavController()
//
//    CinaVerseNavHost(
//        navController = navController
//    )
    MovieDetailsScreen()
}