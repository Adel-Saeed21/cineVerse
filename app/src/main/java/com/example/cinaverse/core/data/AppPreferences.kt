package com.example.cinaverse.core.data

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

/** Small settings that must survive closing the app. */
@Singleton
class AppPreferences @Inject constructor(
    @ApplicationContext context: Context
) {
    private val preferences = context.getSharedPreferences("app_preferences", Context.MODE_PRIVATE)

    var isWelcomeCompleted: Boolean
        get() = preferences.getBoolean(KEY_WELCOME_COMPLETED, false)
        set(value) = preferences.edit { putBoolean(KEY_WELCOME_COMPLETED, value) }

    private companion object {
        const val KEY_WELCOME_COMPLETED = "welcome_completed"
    }
}
