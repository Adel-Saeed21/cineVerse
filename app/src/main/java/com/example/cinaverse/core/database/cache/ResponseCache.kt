package com.example.cinaverse.core.database.cache

import com.example.cinaverse.core.networking.safeCall
import com.google.gson.Gson
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

private val MaxAgeMillis = TimeUnit.DAYS.toMillis(30)

@Singleton
class ResponseCache @Inject constructor(
    private val dao: CachedResponseDao
) {
    private val gson = Gson()

    /** Loads the response saved under [key] or downloaded by [fetch], as [strategy] decides. */
    suspend fun <T : Any> load(
        key: String,
        type: Class<T>,
        strategy: CacheStrategy,
        fetch: suspend () -> T
    ): T = strategy.load(
        findSaved = { findSaved(key, type) },
        fetch = { fetch().also { save(key, it) } }
    )

    // In both functions a storage problem is ignored: the cache must never break a working screen.

    private suspend fun <T : Any> findSaved(key: String, type: Class<T>): SavedResponse<T>? =
        safeCall {
            dao.find(key)?.let { row ->
                gson.fromJson(row.json, type)?.let { data ->
                    SavedResponse(data, ageMillis = System.currentTimeMillis() - row.savedAt)
                }
            }
        }.getOrNull()

    private suspend fun save(key: String, response: Any) {
        safeCall {
            val now = System.currentTimeMillis()
            dao.save(CachedResponse(key = key, json = gson.toJson(response), savedAt = now))
            dao.deleteSavedBefore(now - MaxAgeMillis)
        }
    }
}
