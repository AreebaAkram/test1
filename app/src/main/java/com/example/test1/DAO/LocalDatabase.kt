package com.example.test1.DAO

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.test1.movie.model.Movie
import com.example.test1.Song_MVVP.model.Songs
import com.example.test1.sensors.model.SensorEntity

@Database(entities = [Songs::class, Movie::class, SensorEntity :: class], version = 2, exportSchema = false)

abstract class LocalDatabase : RoomDatabase() {
    abstract fun getSongDao(): SongDao
    abstract fun getMovieDao() : MovieDao
    abstract fun sensorDao() : SensorDao


    companion object {
        @Volatile
        private var INSTANCE: LocalDatabase? = null


        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("""
            CREATE TABLE IF NOT EXISTS sensor_table (
                id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                timestamp INTEGER NOT NULL,
                x REAL NOT NULL,
                y REAL NOT NULL,
                z REAL NOT NULL
            )
        """.trimIndent())
            }
        }

        fun getDatabase(context: Context): LocalDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                     // Set exportSchema to true
                    LocalDatabase::class.java,
                     "database"
                ).addMigrations(MIGRATION_1_2).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

