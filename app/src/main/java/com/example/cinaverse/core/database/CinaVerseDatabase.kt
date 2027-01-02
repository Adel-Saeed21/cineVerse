package com.example.cinaverse.core.database

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cinaverse.core.database.cache.CachedResponse
import com.example.cinaverse.core.database.cache.CachedResponseDao
import com.example.cinaverse.features.favorites.data.local.FavoriteDao
import com.example.cinaverse.features.favorites.data.local.FavoriteEntity
import com.example.cinaverse.features.search.data.local.RecentSearchDao
import com.example.cinaverse.features.search.data.local.RecentSearchEntity
import com.example.cinaverse.features.watchlist.data.local.WatchlistDao
import com.example.cinaverse.features.watchlist.data.local.WatchlistEntity

/**
 * After changing or adding an entity, raise [Database.version] and add a migration, so users keep
 * their saved movies when they update the app.
 */
@Database(
    entities = [
        CachedResponse::class,
        FavoriteEntity::class,
        WatchlistEntity::class,
        RecentSearchEntity::class
    ],
    version = 3,
    autoMigrations = [
        AutoMigration(from = 1, to = 2),
        AutoMigration(from = 2, to = 3)
    ]
)
abstract class CinaVerseDatabase : RoomDatabase() {
    abstract fun cachedResponseDao(): CachedResponseDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun watchlistDao(): WatchlistDao
    abstract fun recentSearchDao(): RecentSearchDao
}
