package com.example.hotelmapapp.domain.usecase

import com.example.hotelmapapp.domain.model.Hotel
import com.example.hotelmapapp.domain.repository.HotelRepository
import javax.inject.Inject


class GetHotelsUseCase @Inject constructor(
    private val repository: HotelRepository
) {
    suspend operator fun invoke(): List<Hotel> = repository.getHotels()
}
