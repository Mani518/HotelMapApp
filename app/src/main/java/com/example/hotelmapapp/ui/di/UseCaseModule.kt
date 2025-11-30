package com.example.hotelmapapp.ui.di

import com.example.hotelmapapp.domain.repository.HotelRepository
import com.example.hotelmapapp.domain.usecase.GetHotelsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    @Singleton
    fun provideGetHotelsUseCase(repository: HotelRepository): GetHotelsUseCase {
        return GetHotelsUseCase(repository)
    }
}