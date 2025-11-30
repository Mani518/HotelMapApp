package com.example.hotelmapapp.ui.di

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.hotelmapapp.domain.model.Hotel

@Composable
fun HotelRow(hotel: Hotel, modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(8.dp)) {
        AsyncImage(model = hotel.imageUrl, contentDescription = hotel.name, modifier = Modifier.size(72.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(hotel.name)
            Text("${hotel.currency} ${hotel.pricePerNight}")
        }
    }
}