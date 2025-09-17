package com.example.traveltrip.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Data model for trips
data class Trip(
    val name: String,
    val startLocation: String,
    val endLocation: String,
    val startDate: String,
    val endDate: String,
    val adults: Int,
    val children: Int,
    val travelAssistance: String?
)

@Composable
fun MyTripsScreen(trips: List<Trip>) {

    if (trips.isEmpty()) {
        // No trips created
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("No trips available", style = MaterialTheme.typography.titleLarge)
        }
    } else {
        // Show trips in cards
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(trips) { trip ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Name: ${trip.name}", style = MaterialTheme.typography.titleMedium)
                        Text("From: ${trip.startLocation} → To: ${trip.endLocation}")
                        Text("Dates: ${trip.startDate} to ${trip.endDate}")
                        Text("Guests: Adults ${trip.adults}, Children ${trip.children}")
                        if (!trip.travelAssistance.isNullOrEmpty()) {
                            Text("Travel Assistance: ${trip.travelAssistance}")
                        }
                    }
                }
            }
        }
    }
}
