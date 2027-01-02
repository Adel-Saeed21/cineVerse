package com.example.cinaverse.core.database.cache

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.IOException
import java.util.concurrent.TimeUnit

class ResponseCacheTest {

    private data class Response(val title: String, val posterPath: String?)

    private class FakeDao : CachedResponseDao {
        val rows = mutableMapOf<String, CachedResponse>()
        override suspend fun find(key: String) = rows[key]
        override suspend fun save(response: CachedResponse) {
            rows[response.key] = response
        }
        override suspend fun deleteSavedBefore(time: Long) {
            rows.values.removeAll { it.savedAt < time }
        }
    }

    private val dao = FakeDao()
    private val cache = ResponseCache(dao)
    private val cacheFirst = CacheFirst(1, TimeUnit.HOURS)
    private val online = Response("The Last Meridian", null)

    private fun load(
        key: String = "movie/1",
        strategy: CacheStrategy = NetworkFirst,
        fetch: suspend () -> Response
    ) = runBlocking { cache.load(key, Response::class.java, strategy, fetch) }

    private fun saveWithAge(minutes: Long) {
        load { online }
        val savedAt = System.currentTimeMillis() - TimeUnit.MINUTES.toMillis(minutes)
        dao.rows["movie/1"] = dao.rows.getValue("movie/1").copy(savedAt = savedAt)
    }

    @Test
    fun `offline returns the last saved response`() {
        load { online }
        assertEquals(online, load { throw IOException() })
    }

    @Test
    fun `online replaces the saved response`() {
        load { online }
        val newer = online.copy(title = "Newer")
        assertEquals(newer, load { newer })
        assertEquals(newer, load { throw IOException() })
    }

    @Test
    fun `offline with nothing saved for that request throws the connection error`() {
        load(key = "movie/1") { online }
        assertThrows(IOException::class.java) { load(key = "movie/2") { throw IOException() } }
    }

    @Test
    fun `other errors are not hidden by the cache`() {
        load { online }
        assertThrows(IllegalStateException::class.java) { load { error("HTTP 401") } }
    }

    @Test
    fun `saving removes responses older than 30 days`() {
        dao.rows["old"] = CachedResponse("old", "{}", savedAt = 0)
        load { online }
        assertEquals(setOf("movie/1"), dao.rows.keys)
    }

    @Test
    fun `cache first uses a recent response without a request`() {
        saveWithAge(minutes = 59)
        assertEquals(online, load(strategy = cacheFirst) { error("must not download") })
    }

    @Test
    fun `cache first downloads and saves when nothing is saved`() {
        assertEquals(online, load(strategy = cacheFirst) { online })
        assertEquals(online, load(strategy = cacheFirst) { error("must not download") })
    }

    @Test
    fun `cache first downloads again when the saved response is too old`() {
        saveWithAge(minutes = 61)
        val newer = online.copy(title = "Newer")
        assertEquals(newer, load(strategy = cacheFirst) { newer })
        assertEquals(newer, load(strategy = cacheFirst) { error("must not download") })
    }

    @Test
    fun `cache first downloads again when the device clock was moved back`() {
        saveWithAge(minutes = -10)
        val newer = online.copy(title = "Newer")
        assertEquals(newer, load(strategy = cacheFirst) { newer })
    }

    @Test
    fun `cache first uses an old response when offline`() {
        saveWithAge(minutes = 61)
        assertEquals(online, load(strategy = cacheFirst) { throw IOException() })
    }

    @Test
    fun `cache first offline with nothing saved throws the connection error`() {
        assertThrows(IOException::class.java) {
            load(strategy = cacheFirst) { throw IOException() }
        }
    }

    @Test
    fun `an unreadable saved response is downloaded again`() {
        dao.rows["movie/1"] = CachedResponse("movie/1", "not json", System.currentTimeMillis())
        assertEquals(online, load(strategy = cacheFirst) { online })
    }
}
