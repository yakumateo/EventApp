package pe.edu.upc.eventapp.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import pe.edu.upc.eventapp.features.home.data.local.EventDao
import pe.edu.upc.eventapp.features.home.data.local.EventEntity

@Database(entities = [EventEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun eventDao(): EventDao
}