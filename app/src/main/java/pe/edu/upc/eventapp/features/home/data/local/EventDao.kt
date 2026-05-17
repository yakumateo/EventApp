package pe.edu.upc.eventapp.features.home.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {

    @Query("SELECT * FROM events")
    fun getEvents(): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE is_favorite = 1")
    fun getFavoriteEvents(): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE id = :id")
    suspend fun getEventById(id: Int): EventEntity?

    @Upsert
    suspend fun upsertEvent(eventEntity: EventEntity)

    @Query("UPDATE events SET is_favorite = NOT is_favorite WHERE id = :id")
    suspend fun toggleFavorite(id: Int)
}