package com.example.hotelmapapp.ui.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hotelmapapp.domain.usecase.GetHotelsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HotelViewModel @Inject constructor(
    private val getHotelsUseCase: GetHotelsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<HotelUiState>(HotelUiState.Loading)
    val uiState: StateFlow<HotelUiState> = _uiState.asStateFlow()

    init {
        fetchHotels()
    }
    fun fetchHotels() {
        _uiState.value = HotelUiState.Loading
        viewModelScope.launch {
            try {
                val hotels = getHotelsUseCase()

                _uiState.value = HotelUiState.Success(hotels)

                println("Hotels fetched: ${hotels.size}")
            } catch (e: Exception) {
                _uiState.value = HotelUiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}