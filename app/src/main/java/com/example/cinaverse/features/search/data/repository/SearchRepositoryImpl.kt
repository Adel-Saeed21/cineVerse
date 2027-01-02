package com.example.cinaverse.features.search.data.repository

import com.example.cinaverse.core.database.cache.CacheFirst
import com.example.cinaverse.core.database.cache.ResponseCache
import com.example.cinaverse.core.networking.safeCall
import com.example.cinaverse.features.home.data.mapper.toDomain
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import com.example.cinaverse.features.search.data.datasource.SearchApiService
import com.example.cinaverse.features.search.data.local.RecentSearchDao
import com.example.cinaverse.features.search.data.local.RecentSearchEntity
import com.example.cinaverse.features.search.domain.model.MoviePage
import com.example.cinaverse.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import java.util.Locale
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/** Deleting a letter or repeating a search shows the earlier answer without a new request. */
private val SearchStrategy = CacheFirst(1, TimeUnit.HOURS)

private const val RECENT_SEARCH_COUNT = 5

// TMDB refuses higher page numbers, even when it reports more pages.
private const val LAST_PAGE = 500

class SearchRepositoryImpl @Inject constructor(
    private val api: SearchApiService,
    private val cache: ResponseCache,
    private val recentSearchDao: RecentSearchDao
) : SearchRepository {

    override suspend fun searchMovies(query: String, page: Int): Result<MoviePage> = safeCall {
        val key = "search/movie?query=${query.normalized()}&page=$page"
        val response = cache.load(key, MovieListResponseDto::class.java, SearchStrategy) {
            api.searchMovies(query, page)
        }
        MoviePage(
            movies = response.results.toDomain(),
            page = page,
            totalPages = response.totalPages.coerceAtMost(LAST_PAGE),
            totalResults = response.totalResults
        )
    }

    override fun observeRecentSearches(): Flow<List<String>> =
        recentSearchDao.observeLatest(RECENT_SEARCH_COUNT)

    override suspend fun saveRecentSearch(query: String) {
        recentSearchDao.save(
            RecentSearchEntity(query.normalized(), searchedAt = System.currentTimeMillis())
        )
        recentSearchDao.deleteAllButLatest(RECENT_SEARCH_COUNT)
    }

    override suspend fun removeRecentSearch(query: String) = recentSearchDao.delete(query)

    override suspend fun clearRecentSearches() = recentSearchDao.deleteAll()

    /** So "Night" and "night" count as the same search. */
    private fun String.normalized() = trim().lowercase(Locale.ROOT)
}
