package com.example.cinaverse.features.search

import com.example.cinaverse.core.database.cache.CachedResponse
import com.example.cinaverse.core.database.cache.CachedResponseDao
import com.example.cinaverse.core.database.cache.ResponseCache
import com.example.cinaverse.features.home.data.model.MovieListResponseDto
import com.example.cinaverse.features.search.data.datasource.SearchApiService
import com.example.cinaverse.features.search.data.local.RecentSearchDao
import com.example.cinaverse.features.search.data.local.RecentSearchEntity
import com.example.cinaverse.features.search.data.repository.SearchRepositoryImpl
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchRepositoryTest {

    private class FakeCacheDao : CachedResponseDao {
        val rows = mutableMapOf<String, CachedResponse>()
        override suspend fun find(key: String) = rows[key]
        override suspend fun save(response: CachedResponse) { rows[response.key] = response }
        override suspend fun deleteSavedBefore(time: Long) = Unit
    }

    private class FakeRecentDao : RecentSearchDao {
        val saved = mutableListOf<String>()
        override fun observeLatest(count: Int): Flow<List<String>> = flowOf(saved)
        override suspend fun save(search: RecentSearchEntity) { saved += search.query }
        override suspend fun delete(query: String) = Unit
        override suspend fun deleteAll() = Unit
        override suspend fun deleteAllButLatest(count: Int) = Unit
    }

    private val requests = mutableListOf<String>()
    private val api = object : SearchApiService {
        override suspend fun searchMovies(query: String, page: Int): MovieListResponseDto {
            requests += "$query $page"
            // The second movie has no release_date, as TMDB sometimes answers.
            return Gson().fromJson(
                """{"page":$page,"total_pages":900,"total_results":18000,"results":[
                {"id":1,"title":"Night Ferry","original_title":"","original_language":"en","overview":"","release_date":"2025-01-24","genre_ids":[]},
                {"id":2,"title":"Nightjar","original_title":"","original_language":"en","overview":"","genre_ids":[]}]}""",
                MovieListResponseDto::class.java
            )
        }
    }
    private val recentDao = FakeRecentDao()
    private val repository = SearchRepositoryImpl(api, ResponseCache(FakeCacheDao()), recentDao)

    @Test
    fun `a movie without a release date does not break the search`() = runBlocking {
        val page = repository.searchMovies("night", 1).getOrThrow()
        assertEquals(listOf("2025-01-24", ""), page.movies.map { it.releaseDate })
    }

    @Test
    fun `stops at the last page TMDB allows`() = runBlocking {
        assertEquals(500, repository.searchMovies("night", 1).getOrThrow().totalPages)
    }

    @Test
    fun `repeating a search needs no request, another page does`() = runBlocking {
        repository.searchMovies("night", 1)
        repository.searchMovies("Night", 1)
        repository.searchMovies("night", 2)
        assertEquals(listOf("night 1", "night 2"), requests)
    }

    @Test
    fun `recent searches ignore upper case and spaces`() = runBlocking {
        repository.saveRecentSearch(" Night ")
        assertEquals(listOf("night"), recentDao.saved)
    }
}
