package pe.edu.upc.eventapp.features.home.presentation

import pe.edu.upc.eventapp.features.home.domain.model.Event

data class HomeState(
    val events: List<Event> = emptyList(),
    val favoriteEvents: List<Event> = emptyList(),
    val errorMessage: String? = null,
    val isLoading: Boolean = false
)