package com.example.cinaverse.features.home.presentation

import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.model.Movie

sealed interface SectionState<out T> {
    data object Loading : SectionState<Nothing>
    data class Success<T>(val data: T) : SectionState<T>
    data class Error(val message: String) : SectionState<Nothing>
}

data class HomeUiState(
    val trending: SectionState<List<Movie>> = SectionState.Loading,
    val popular: SectionState<List<Movie>> = SectionState.Loading,
    val topRated: SectionState<List<Movie>> = SectionState.Loading,
    val upcoming: SectionState<List<Movie>> = SectionState.Loading,
    val nowPlaying: SectionState<List<Movie>> = SectionState.Loading,
    val timeWindow: TimeWindow = TimeWindow.WEEK
)