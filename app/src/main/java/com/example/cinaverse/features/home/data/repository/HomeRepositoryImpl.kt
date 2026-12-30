package com.example.cinaverse.features.home.data.repository

import com.example.cinaverse.features.home.data.datasource.remote.HomeApiService
import com.example.cinaverse.features.home.data.mapper.toDomain
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.repository.HomeIRepository
import kotlin.coroutines.cancellation.CancellationException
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

    private suspend fun <T> safeCall(block: suspend () -> T): Result<T> =
        try {
            Result.success(block())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
}