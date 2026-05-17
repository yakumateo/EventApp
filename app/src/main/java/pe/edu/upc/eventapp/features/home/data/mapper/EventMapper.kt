package pe.edu.upc.eventapp.features.home.data.mapper

import pe.edu.upc.eventapp.features.home.data.local.EventEntity
import pe.edu.upc.eventapp.features.home.data.remote.EventDto
import pe.edu.upc.eventapp.features.home.domain.model.Event

fun EventEntity.toDomain(): Event {
    return Event(
        id = id,
        title = title,
        image = image,
        location = location,
        date = date,
        type = type,
        category = category,
        website = website,
        description = description,
        rating = rating,
        isFavorite = isFavorite
    )
}

fun EventDto.toEntity(isFavorite: Boolean): EventEntity {
    return EventEntity(
        id = id,
        title = title,
        image = poster,
        location = location,
        date = date,
        type = type,
        category = category,
        website = website,
        description = description,
        rating = rating,
        isFavorite = isFavorite
    )
}