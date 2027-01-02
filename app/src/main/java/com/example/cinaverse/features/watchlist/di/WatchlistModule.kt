package com.example.cinaverse.features.watchlist.di

import com.example.cinaverse.features.watchlist.data.repository.WatchlistRepositoryImpl
import com.example.cinaverse.features.watchlist.domain.repository.WatchlistRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class WatchlistModule {

    @Binds
    @Singleton
    abstract fun bindWatchlistRepository(impl: WatchlistRepositoryImpl): WatchlistRepository
}
