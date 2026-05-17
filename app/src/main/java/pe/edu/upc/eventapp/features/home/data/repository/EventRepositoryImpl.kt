package pe.edu.upc.eventapp.features.home.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import pe.edu.upc.eventapp.features.home.data.local.EventDao
import pe.edu.upc.eventapp.features.home.data.mapper.toDomain
import pe.edu.upc.eventapp.features.home.data.mapper.toEntity
import pe.edu.upc.eventapp.features.home.data.remote.EventService
import pe.edu.upc.eventapp.features.home.domain.model.Event
import pe.edu.upc.eventapp.features.home.domain.repository.EventRepository
import javax.inject.Inject

class EventRepositoryImpl @Inject constructor(
    private val eventService: EventService,
    private val eventDao: EventDao
) : EventRepository {

    override fun getEvents(): Flow<List<Event>> {
        return eventDao.getEvents().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getFavoriteEvents(): Flow<List<Event>> {
        return eventDao.getFavoriteEvents().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun syncEvents() {
        val response = eventService.getEvents()
        if (response.isSuccessful) {
            response.body()?.let { eventsResponseDto ->
                eventsResponseDto.events.map { eventDto ->
                    val localEvent = eventDao.getEventById(eventDto.id)
                    val entity = eventDto.toEntity(
                        isFavorite = localEvent?.isFavorite ?: false
                    )
                    eventDao.upsertEvent(entity)
                }
            }
        }
    }

    override suspend fun toggleFavorite(id: Int) {
        eventDao.toggleFavorite(id)
    }
}