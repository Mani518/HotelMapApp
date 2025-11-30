package com.example.hotelmapapp

import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import com.example.hotelmapapp.ui.theme.HotelMapAppTheme
import androidx.hilt.navigation.compose.hiltViewModel


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.hotelmapapp.ui.di.HotelViewModel
import com.example.hotelmapapp.ui.di.MapScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            HotelMapAppTheme {
                MaterialTheme {
                    Surface(modifier = Modifier.fillMaxSize()) {

                        val viewModel: HotelViewModel = hiltViewModel()
                        val uiState = viewModel.uiState.collectAsState()

                        MapScreen(
                            state = uiState.value,
                            onRetry = { viewModel.fetchHotels() }
                        )
                    }
                }
            }
        }
    }

}