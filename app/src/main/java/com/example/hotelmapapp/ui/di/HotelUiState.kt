package com.example.hotelmapapp.ui.di

import com.example.hotelmapapp.domain.model.Hotel

sealed interface HotelUiState {
    object Loading : HotelUiState
    data class Success(val hotels: List<Hotel>) : HotelUiState
    data class Error(val message: String) : HotelUiState
}