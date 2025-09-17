package com.example.traveltrip

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.traveltrip.data.repository.AuthRepository
import com.example.traveltrip.ui.theme.TravelTripTheme
import com.example.traveltrip.ui.viewmodel.AuthViewModel
import com.example.traveltrip.utils.DataStoreManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = AuthRepository()
        val dataStore = DataStoreManager(applicationContext)
        val viewModel: AuthViewModel = AuthViewModel(repository, dataStore)

        setContent {
            TravelTripTheme {
                val navController = rememberNavController()
                NavGraph(navController, viewModel)
            }
        }
    }
}
