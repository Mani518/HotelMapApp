package com.example.hotelmapapp.data.repository

import com.example.hotelmapapp.data.remote.ApiService
import com.example.hotelmapapp.domain.model.Hotel
import com.example.hotelmapapp.domain.repository.HotelRepository
class HotelRepositoryImpl(
    private val apiService: ApiService
) : HotelRepository {


    override suspend fun getHotels(): List<Hotel> {
        val resp = apiService.fetchHotels()

        if (!resp.isSuccessful) throw Exception("API Error: ${resp.code()}")
        val body = resp.body() ?: throw Exception("Empty body")
        return body.hotels.map { dto ->
            Hotel(
                id = dto.hotelId,
                name = dto.name,
                address = dto.address,
                city = dto.city,
                country = dto.country,
                rating = dto.rating,
                reviewCount = dto.reviewCount,
                pricePerNight = dto.pricePerNight,
                currency = dto.currency,
                imageUrl = dto.imageUrl,
                latitude = dto.latitude,
                longitude = dto.longitude
            )
        }
    }
}