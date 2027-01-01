package com.example.cinaverse.features.movieDetails.di

import com.example.cinaverse.features.movieDetails.data.datasource.MovieDetailsRemoteDataSource
import com.example.cinaverse.features.movieDetails.data.repository.MovieDetailsRepoImpl
import com.example.cinaverse.features.movieDetails.domain.repository.MovieDetailsRepo
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MovieDetailsModule {

    @Binds
    @Singleton
    abstract fun bindMovieDetailsRepo(impl: MovieDetailsRepoImpl): MovieDetailsRepo

    companion object {
        @Provides
        @Singleton
        fun provideMovieDetailsRemoteDataSource(retrofit: Retrofit): MovieDetailsRemoteDataSource =
            retrofit.create(MovieDetailsRemoteDataSource::class.java)
    }
}
