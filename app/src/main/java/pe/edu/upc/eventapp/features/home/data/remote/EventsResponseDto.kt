package pe.edu.upc.eventapp.features.home.data.remote

import com.google.gson.annotations.SerializedName

data class EventsResponseDto(
    val count: Int,
    @SerializedName("results")
    val events: List<EventDto>
)