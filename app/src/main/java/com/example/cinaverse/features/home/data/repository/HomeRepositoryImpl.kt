package com.example.cinaverse.features.home.data.repository

import com.example.cinaverse.core.database.cache.CacheFirst
import com.example.cinaverse.core.database.cache.CacheStrategy
import com.example.cinaverse.core.database.cache.NetworkFirst
import com.example.cinaverse.core.database.cache.ResponseCache
import com.example.cinaverse.core.networking.safeCall
import com.example.cinaverse.features.home.data.datasource.remote.HomeApiService
import com.example.cinaverse.features.home.data.mapper.toDomain
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.features.home.domain.model.Movie
import com.example.cinaverse.features.home.domain.repository.HomeIRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/** These lists change about once a day, so they are not downloaded on every app start. */
private val MovieListStrategy = CacheFirst(1, TimeUnit.HOURS)

class HomeRepositoryImpl @Inject constructor(
    private val api: HomeApiService,
    private val cache: ResponseCache
) : HomeIRepository {

    override suspend fun getTrendingMovies(timeWindow: TimeWindow) =
        movies("trending/${timeWindow.value}", NetworkFirst) { api.getTrendingMovies(timeWindow.value) }

    override suspend fun getPopularMovies(page: Int) =
        movies("popular?page=$page", MovieListStrategy) { api.getPopularMovies(page) }

    override suspend fun getTopRatedMovies(page: Int) =
        movies("top_rated?page=$page", MovieListStrategy) { api.getTopRatedMovies(page) }

    override suspend fun getUpcomingMovies(page: Int) =
        movies("upcoming?page=$page", MovieListStrategy) { api.getUpcomingMovies(page) }

    override suspend fun getNowPlayingMovies(page: Int) =
        movies("now_playing?page=$page", MovieListStrategy) { api.getNowPlayingMovies(page) }

    private suspend fun movies(
        key: String,
        strategy: CacheStrategy,
        fetch: suspend () -> MovieListResponseDto
    ): Result<List<Movie>> = safeCall {
        cache.load("home/$key", MovieListResponseDto::class.java, strategy, fetch)
            .results.toDomain()
    }
}
