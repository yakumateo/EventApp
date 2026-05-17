package pe.edu.upc.eventapp.features.home.domain.model

data class Event(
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
    val isFavorite: Boolean
)