package com.example.cinaverse.core.di

import android.content.Context
import androidx.room.Room
import com.example.cinaverse.core.database.CinaVerseDatabase
import com.example.cinaverse.core.database.cache.CachedResponseDao
import com.example.cinaverse.features.favorites.data.local.FavoriteDao
import com.example.cinaverse.features.search.data.local.RecentSearchDao
import com.example.cinaverse.features.watchlist.data.local.WatchlistDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CinaVerseDatabase =
        Room.databaseBuilder(context, CinaVerseDatabase::class.java, "cinaverse.db").build()

    @Provides
    fun provideCachedResponseDao(database: CinaVerseDatabase): CachedResponseDao =
        database.cachedResponseDao()

    @Provides
    fun provideFavoriteDao(database: CinaVerseDatabase): FavoriteDao = database.favoriteDao()

    @Provides
    fun provideWatchlistDao(database: CinaVerseDatabase): WatchlistDao = database.watchlistDao()

    @Provides
    fun provideRecentSearchDao(database: CinaVerseDatabase): RecentSearchDao =
        database.recentSearchDao()
}
