package com.example.cinaverse.features.explore.presentation

import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.model.Movie

data class ExploreUiState(
    val timeWindow: TimeWindow = TimeWindow.DAY,
    val trending: SectionState<List<Movie>> = SectionState.Loading,
    val topRated: SectionState<List<Movie>> = SectionState.Loading,
    val popular: SectionState<List<Movie>> = SectionState.Loading
)
