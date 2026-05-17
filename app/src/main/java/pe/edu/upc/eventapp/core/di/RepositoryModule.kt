package pe.edu.upc.eventapp.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import pe.edu.upc.eventapp.features.home.data.repository.EventRepositoryImpl
import pe.edu.upc.eventapp.features.home.domain.repository.EventRepository

@Module
@InstallIn(ViewModelComponent::class)
interface RepositoryModule {

    @Binds
    fun providesEventRepository(
        eventRepositoryImpl: EventRepositoryImpl
    ): EventRepository
}