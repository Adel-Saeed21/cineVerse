package com.example.cinaverse.core.navigation

import androidx.lifecycle.ViewModel
import com.example.cinaverse.core.data.AppPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/** Decides which screen follows the splash. */
@HiltViewModel
class AppStartViewModel @Inject constructor(
    private val preferences: AppPreferences
) : ViewModel() {

    val screenAfterSplash: Screen
        get() = if (preferences.isWelcomeCompleted) Screen.Home else Screen.Welcome

    fun onWelcomeCompleted() {
        preferences.isWelcomeCompleted = true
    }
}
