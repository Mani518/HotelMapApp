package com.example.hotelmapapp.data.remote

import com.example.hotelmapapp.data.model.HotelResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("/v1/cef06b90-3dbe-46c4-bee9-1953fd61aa94")
    suspend fun fetchHotels(): Response<HotelResponse>
}