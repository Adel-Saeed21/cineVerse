package com.example.cinaverse.features.home.data.repository

import com.example.cinaverse.core.networking.safeCall
import com.example.cinaverse.features.home.data.datasource.remote.HomeApiService
import com.example.cinaverse.features.home.data.mapper.toDomain
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.repository.HomeIRepository
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val api: HomeApiService
) : HomeIRepository {

    override suspend fun getTrendingMovies(timeWindow: TimeWindow) =
        safeCall { api.getTrendingMovies(timeWindow.value).results.toDomain() }

    override suspend fun getPopularMovies(page: Int) =
        safeCall { api.getPopularMovies(page).results.toDomain() }

    override suspend fun getTopRatedMovies(page: Int) =
        safeCall { api.getTopRatedMovies(page).results.toDomain() }

    override suspend fun getUpcomingMovies(page: Int) =
        safeCall { api.getUpcomingMovies(page).results.toDomain() }

    override suspend fun getNowPlayingMovies(page: Int) =
        safeCall { api.getNowPlayingMovies(page).results.toDomain() }
}
