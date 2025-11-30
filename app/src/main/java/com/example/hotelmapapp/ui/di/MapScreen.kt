package com.example.hotelmapapp.ui.di

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hotelmapapp.domain.model.Hotel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.*

@Composable
fun MapScreen(state: HotelUiState, onRetry: () -> Unit) {
    when (state) {
        is HotelUiState.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is HotelUiState.Error -> {
            Column(
                Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Error: ${state.message}")
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onRetry) { Text("Retry") }
            }
        }
        is HotelUiState.Success -> {
            HotelsMap(hotels = state.hotels)
        }
    }
}


@Composable
fun HotelsMap(hotels: List<Hotel>) {
    if (hotels.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No hotels found")
        }
        return
    }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(40.7128, -74.006), 10f)
    }

    val properties = remember { MapProperties() }

    var mapLoaded by remember { mutableStateOf(false) }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = properties,
        uiSettings = MapUiSettings(
            zoomControlsEnabled = true,
            compassEnabled = true
        ),
        onMapLoaded = {
            mapLoaded = true
        }
    ) {
        hotels.forEach { hotel ->
            Marker(
                state = MarkerState(LatLng(hotel.latitude, hotel.longitude)),
                title = hotel.name,
                snippet = "${hotel.currency} ${hotel.pricePerNight} • ${hotel.rating}★"
            )
        }
    }

    if (mapLoaded) {
        LaunchedEffect(hotels) {
            val boundsBuilder = LatLngBounds.Builder()
            hotels.forEach { hotel ->
                boundsBuilder.include(LatLng(hotel.latitude, hotel.longitude))
            }
            val bounds = boundsBuilder.build()
            cameraPositionState.animate(CameraUpdateFactory.newLatLngBounds(bounds, 150))
        }
    }
}


