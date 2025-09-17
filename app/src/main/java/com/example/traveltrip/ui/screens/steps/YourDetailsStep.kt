package com.example.traveltrip.ui.screens.steps

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.traveltrip.ui.viewmodel.BookingViewModel

@Composable
fun YourDetailsStep(viewModel: BookingViewModel) {
    val trip = viewModel.tripDetails.value
    var name by remember { mutableStateOf(trip.name) }
    var startLocation by remember { mutableStateOf(trip.startLocation) }
    var endLocation by remember { mutableStateOf(trip.endLocation) }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = startLocation,
            onValueChange = { startLocation = it },
            label = { Text("Start Location") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = endLocation,
            onValueChange = { endLocation = it },
            label = { Text("End Location") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (name.isBlank()) {
                    viewModel.errorMessage.value = "Enter your name"
                } else if (startLocation.isBlank()) {
                    viewModel.errorMessage.value = "Enter your start location"
                } else if (endLocation.isBlank()) {
                    viewModel.errorMessage.value = "Enter your end location"
                } else {
                    viewModel.tripDetails.value = trip.copy(
                        name = name,
                        startLocation = startLocation,
                        endLocation = endLocation
                    )
                    viewModel.goToNextStep()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Next")
        }

        if (viewModel.errorMessage.value.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = viewModel.errorMessage.value,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
