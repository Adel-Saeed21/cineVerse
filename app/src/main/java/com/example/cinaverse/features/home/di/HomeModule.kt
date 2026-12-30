package com.example.cinaverse.features.home.di

import com.example.cinaverse.features.home.data.datasource.remote.HomeApiService
import com.example.cinaverse.features.home.data.repository.HomeRepositoryImpl
import com.example.cinaverse.features.home.domain.repository.HomeIRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HomeModule {

    @Binds
    @Singleton
    abstract fun bindHomeRepository(impl: HomeRepositoryImpl): HomeIRepository

    companion object {
        @Provides
        @Singleton
        fun provideHomeApiService(retrofit: Retrofit): HomeApiService =
            retrofit.create(HomeApiService::class.java)
    }
}
