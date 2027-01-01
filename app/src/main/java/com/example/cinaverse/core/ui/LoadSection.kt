package com.example.cinaverse.core.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

fun <S, T> ViewModel.loadSection(
    state: MutableStateFlow<S>,
    fetch: suspend () -> Result<T>,
    reduce: S.(SectionState<T>) -> S
): Job = viewModelScope.launch {
    state.update { it.reduce(SectionState.Loading) }
    val result = fetch().fold(
        onSuccess = { SectionState.Success(it) },
        onFailure = { SectionState.Error(it.toUserMessage()) }
    )
    state.update { it.reduce(result) }
}

private fun Throwable.toUserMessage(): String = when (this) {
    is IOException -> "Check your internet connection and try again"
    else -> "Something went wrong"
}
