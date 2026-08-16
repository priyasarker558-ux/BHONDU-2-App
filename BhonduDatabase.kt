package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PostEntity::class,
        MessageEntity::class,
        NotificationEntity::class,
        MarketplaceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class BhonduDatabase : RoomDatabase() {
    abstract fun bhonduDao(): BhonduDao

    companion object {
        @Volatile
        private var INSTANCE: BhonduDatabase? = null

        fun getDatabase(context: Context): BhonduDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BhonduDatabase::class.java,
                    "bhondu_social_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
