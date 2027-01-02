package com.example.cinaverse.features.movieDetails.presentation

import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.movieDetails.domain.model.CastMember
import com.example.cinaverse.features.movieDetails.domain.model.MovieDetails
import com.example.cinaverse.features.movieDetails.domain.model.MovieVideo

data class MovieDetailsUiState(
    val movie: SectionState<MovieDetails> = SectionState.Loading,
    val cast: SectionState<List<CastMember>> = SectionState.Loading,
    val similar: SectionState<List<Movie>> = SectionState.Loading,
    val recommendation: SectionState<List<Movie>> = SectionState.Loading,
    val videoTrailers: SectionState<List<MovieVideo>> = SectionState.Loading,
    val isFavorite: Boolean = false,
    val isInWatchlist: Boolean = false
)
