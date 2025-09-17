package com.example.traveltrip.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.traveltrip.ui.screens.GuestStep
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun BookTripScreen() {

    var step by remember { mutableStateOf(1) } // Tracks the active step

    // Step 1: Your Details
    var name by remember { mutableStateOf("") }
    var startLocation by remember { mutableStateOf("") }
    var endLocation by remember { mutableStateOf("") }
    var detailsError by remember { mutableStateOf("") }

    // Step 2: Date Selection
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var dateError by remember { mutableStateOf("") }

    // Step 3: Guests
    var adults by remember { mutableStateOf(1) }
    var children by remember { mutableStateOf(0) }

    // Step 4: Travel Assistance
    var travelAssistanceNeeded by remember { mutableStateOf(false) }
    var assistanceOption by remember { mutableStateOf("") }

    // Step 5: Booking Confirmation
    var bookingConfirmed by remember { mutableStateOf(false) }


    Column(modifier = Modifier.padding(16.dp)) {

        when (step) {
            1 -> {
                // Your Details Step
                Text("Step 1: Your Details", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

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

                if (detailsError.isNotEmpty()) {
                    Text(detailsError, color = MaterialTheme.colorScheme.error)
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    // Validate inputs
                    detailsError = when {
                        name.isEmpty() -> "Enter your name"
                        startLocation.isEmpty() -> "Enter your start location"
                        endLocation.isEmpty() -> "Enter your end location"
                        else -> ""
                    }
                    if (detailsError.isEmpty()) step = 2
                }) {
                    Text("Next: Select Dates")
                }
            }

            2 -> {
                // Date Selection Step
                Text("Step 2: Select Dates", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    label = { Text("Start Date (dd/MM/yyyy)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("End Date (dd/MM/yyyy)") },
                    modifier = Modifier.fillMaxWidth()
                )

                if (dateError.isNotEmpty()) {
                    Text(dateError, color = MaterialTheme.colorScheme.error)
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = { step = 1 }) {
                        Text("Previous")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = {
                        // Validate dates
                        dateError = when {
                            startDate.isEmpty() -> "Select start date"
                            endDate.isEmpty() -> "Select end date"
                            else -> {
                                try {
                                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                    val start = sdf.parse(startDate)
                                    val end = sdf.parse(endDate)
                                    if (end.before(start)) "The end date cannot be less than the start date" else ""
                                } catch (e: Exception) { "Invalid date format" }
                            }
                        }
                        if (dateError.isEmpty()) step = 3
                    }) {
                        Text("Next: Guests")
                    }
                }
            }

            3 -> {
                // Guests Step
                Text("Step 3: Guests", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                GuestStep(
                    adults = adults,
                    children = children,
                    onAdultsChange = { adults = it },
                    onChildrenChange = { children = it }
                )

                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = { step = 2 }) {
                        Text("Previous")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { step = 4 }) {
                        Text("Next: Travel Assistance")
                    }

                }
            }
            4 -> {
                Text("Step 4: Travel Assistance", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                // Checkbox to ask if assistance is needed
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = travelAssistanceNeeded,
                        onCheckedChange = { travelAssistanceNeeded = it }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Travel Assistance Needed")
                }

                // Show input if checkbox is checked
                if (travelAssistanceNeeded) {
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = assistanceOption,
                        onValueChange = { assistanceOption = it },
                        label = { Text("Specify Assistance") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = { step = 3 }) { Text("Previous") } // Go back to Guests
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { step = 5 }) { Text("Next: Confirmation") } // Go to Confirmation
                }
            }
            5 -> {
                Text("Step 5: Confirmation", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                if (!bookingConfirmed) {
                    // Show all step details
                    Text("Name: $name")
                    Text("Start: $startLocation, End: $endLocation")
                    Text("Dates: $startDate to $endDate")
                    Text("Guests: Adults $adults, Children $children")
                    if (travelAssistanceNeeded) Text("Travel Assistance: $assistanceOption")

                    Spacer(modifier = Modifier.height(16.dp))
                    Row {
                        // Cancel: reset all fields
                        Button(onClick = {
                            step = 1
                            name = ""; startLocation = ""; endLocation = ""
                            startDate = ""; endDate = ""
                            adults = 1; children = 0
                            travelAssistanceNeeded = false; assistanceOption = ""
                        }) { Text("Cancel") }

                        Spacer(modifier = Modifier.width(16.dp))
                        // Confirm booking
                        Button(onClick = { bookingConfirmed = true }) { Text("Confirm") }
                    }
                } else {
                    Text("Booking Confirmed!", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(16.dp))
                    // Book New Trip
                    Button(onClick = {
                        step = 1
                        name = ""; startLocation = ""; endLocation = ""
                        startDate = ""; endDate = ""
                        adults = 1; children = 0
                        travelAssistanceNeeded = false; assistanceOption = ""
                        bookingConfirmed = false
                    }) { Text("Book New Trip") }
                }
            }



        }
    }
}
