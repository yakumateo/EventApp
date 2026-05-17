package pe.edu.upc.eventapp.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import pe.edu.upc.eventapp.features.home.data.remote.EventService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RemoteModule {

    @Provides
    @Named("base_url")
    fun provideBaseUrl() = "https://eventapp-c6dgh0gybvegb3f4.eastus-01.azurewebsites.net/api/"

    @Provides
    @Singleton
    fun providesRetrofit(@Named("base_url") baseUrl: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providesEventService(retrofit: Retrofit): EventService {
        return retrofit.create(EventService::class.java)
    }
}