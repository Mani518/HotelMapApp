package com.example.hotelmapapp.domain.model

data class Hotel(
    val id: String,
    val name: String,
    val address: String?,
    val city: String?,
    val country: String?,
    val rating: Double,
    val reviewCount: Int,
    val pricePerNight: Double,
    val currency: String,
    val imageUrl: String?,
    val latitude: Double,
    val longitude: Double
)