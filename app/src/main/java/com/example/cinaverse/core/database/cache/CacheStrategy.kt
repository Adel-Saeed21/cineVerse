package com.example.cinaverse.core.database.cache

import java.io.IOException
import java.util.concurrent.TimeUnit

/** A response read back from the cache, with how long ago it was saved. */
class SavedResponse<T : Any>(val data: T, val ageMillis: Long)

/**
 * Decides whether a request is answered from the cache or from the internet.
 * Repositories choose one per request; [ResponseCache] does the reading and saving.
 */
interface CacheStrategy {

    /**
     * @param findSaved reads the saved response, or null if there is none.
     * @param fetch downloads a new response and saves it.
     */
    suspend fun <T : Any> load(
        findSaved: suspend () -> SavedResponse<T>?,
        fetch: suspend () -> T
    ): T
}

/** Always downloads; the saved response is only used without internet. For data that changes often. */
object NetworkFirst : CacheStrategy {

    override suspend fun <T : Any> load(
        findSaved: suspend () -> SavedResponse<T>?,
        fetch: suspend () -> T
    ): T = try {
        fetch()
    } catch (e: IOException) {
        findSaved()?.data ?: throw e
    }
}

/**
 * Uses the saved response without any request while it is younger than the given age, then
 * downloads again. Without internet, an older saved response is still used. For data that rarely
 * changes.
 */
class CacheFirst(maxAge: Long, unit: TimeUnit) : CacheStrategy {

    private val maxAgeMillis = unit.toMillis(maxAge)

    override suspend fun <T : Any> load(
        findSaved: suspend () -> SavedResponse<T>?,
        fetch: suspend () -> T
    ): T {
        val saved = findSaved()
        // The age is negative if the device clock was moved back: download again in that case.
        if (saved != null && saved.ageMillis in 0 until maxAgeMillis) return saved.data
        return try {
            fetch()
        } catch (e: IOException) {
            saved?.data ?: throw e
        }
    }
}
