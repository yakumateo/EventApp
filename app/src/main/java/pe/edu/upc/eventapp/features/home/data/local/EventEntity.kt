package pe.edu.upc.eventapp.features.home.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val image: String,
    val location: String,
    val date: String,
    val type: String,
    val category: String,
    val website: String,
    val description: String,
    val rating: Double,
    @ColumnInfo("is_favorite")
    val isFavorite: Boolean
)