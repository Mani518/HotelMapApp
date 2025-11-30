package com.example.hotelmapapp.domain.repository

import com.example.hotelmapapp.domain.model.Hotel

interface HotelRepository {
    suspend fun getHotels(): List<Hotel>
}