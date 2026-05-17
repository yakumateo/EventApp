package pe.edu.upc.eventapp.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pe.edu.upc.eventapp.features.home.domain.repository.EventRepository
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: EventRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state

    init {
        observeEvents()
        observeFavoriteEvents()
        syncEvents()
    }

    private fun observeEvents() {
        viewModelScope.launch {
            repository.getEvents().collect { events ->
                _state.update {
                    it.copy(events = events)
                }
            }
        }
    }

    private fun observeFavoriteEvents() {
        viewModelScope.launch {
            repository.getFavoriteEvents().collect { favorites ->
                _state.update {
                    it.copy(favoriteEvents = favorites)
                }
            }
        }
    }

    fun syncEvents() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                repository.syncEvents()
                _state.update { it.copy(isLoading = false) }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Synchronization failed"
                    )
                }
            }
        }
    }

    fun toggleFavorite(id: Int) {
        viewModelScope.launch {
            repository.toggleFavorite(id)
        }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }
}