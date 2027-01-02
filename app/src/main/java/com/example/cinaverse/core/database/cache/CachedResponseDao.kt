package com.example.cinaverse.core.database.cache

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface CachedResponseDao {

    @Query("SELECT * FROM cached_responses WHERE `key` = :key")
    suspend fun find(key: String): CachedResponse?

    @Upsert
    suspend fun save(response: CachedResponse)

    @Query("DELETE FROM cached_responses WHERE saved_at < :time")
    suspend fun deleteSavedBefore(time: Long)
}
