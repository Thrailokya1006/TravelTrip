package com.example.traveltrip.ui.screens.steps

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.traveltrip.ui.viewmodel.BookingStep
import com.example.traveltrip.ui.viewmodel.BookingViewModel

@Composable
fun DateSelectionStep(viewModel: BookingViewModel) {
    var startDate by remember { mutableStateOf(viewModel.startDate.value) }
    var endDate by remember { mutableStateOf(viewModel.endDate.value) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Step 2: Select Dates", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = startDate,
            onValueChange = { startDate = it },
            label = { Text("Start Date (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = endDate,
            onValueChange = { endDate = it },
            label = { Text("End Date (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(error!!, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = {
                // Go back to Your Details step
                viewModel.setStep(BookingStep.YOUR_DETAILS)
            }) {
                Text("Previous")
            }

            Button(onClick = {
                // Validations
                when {
                    startDate.isBlank() -> error = "Select start date"
                    endDate.isBlank() -> error = "Select end date"
                    !isValidDateOrder(startDate, endDate) -> error =
                        "The end date cannot be less than the start date"
                    else -> {
                        error = null
                        viewModel.setStartDate(startDate)
                        viewModel.setEndDate(endDate)
                        viewModel.setStep(BookingStep.GUESTS)
                    }
                }
            }) {
                Text("Next")
            }
        }
    }
}

/**
 * ✅ Checks if endDate >= startDate
 */
fun isValidDateOrder(start: String, end: String): Boolean {
    return try {
        val startParts = start.split("-").map { it.toInt() }
        val endParts = end.split("-").map { it.toInt() }

        val startYear = startParts[0]
        val startMonth = startParts[1]
        val startDay = startParts[2]

        val endYear = endParts[0]
        val endMonth = endParts[1]
        val endDay = endParts[2]

        when {
            endYear < startYear -> false
            endYear == startYear && endMonth < startMonth -> false
            endYear == startYear && endMonth == startMonth && endDay < startDay -> false
            else -> true
        }
    } catch (e: Exception) {
        false // In case parsing fails
    }
}
