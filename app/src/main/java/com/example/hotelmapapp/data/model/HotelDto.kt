package com.example.hotelmapapp.data.model

import com.google.gson.annotations.SerializedName

data class HotelResponse(
    @SerializedName("status") val status: String,
    @SerializedName("count") val count: Int,
    @SerializedName("hotels") val hotels: List<HotelDto>
)


data class HotelDto(
    @SerializedName("hotel_id") val hotelId: String,
    @SerializedName("name") val name: String,
    @SerializedName("address") val address: String?,
    @SerializedName("city") val city: String?,
    @SerializedName("country") val country: String?,
    @SerializedName("rating") val rating: Double,
    @SerializedName("review_count") val reviewCount: Int,
    @SerializedName("price_per_night") val pricePerNight: Double,
    @SerializedName("currency") val currency: String,
    @SerializedName("image_url") val imageUrl: String?,
    @SerializedName("amenities") val amenities: List<String>?,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double
)
