package com.example.cinaverse.features.search.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RecentSearchDao {

    @Query("SELECT `query` FROM recent_searches ORDER BY searched_at DESC LIMIT :count")
    fun observeLatest(count: Int): Flow<List<String>>

    @Upsert
    suspend fun save(search: RecentSearchEntity)

    @Query("DELETE FROM recent_searches WHERE `query` = :query")
    suspend fun delete(query: String)

    @Query("DELETE FROM recent_searches")
    suspend fun deleteAll()

    @Query(
        "DELETE FROM recent_searches WHERE `query` NOT IN " +
            "(SELECT `query` FROM recent_searches ORDER BY searched_at DESC LIMIT :count)"
    )
    suspend fun deleteAllButLatest(count: Int)
}
