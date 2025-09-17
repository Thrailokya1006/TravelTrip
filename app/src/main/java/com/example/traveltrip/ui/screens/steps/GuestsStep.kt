package com.example.traveltrip.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GuestStep(
    adults: Int,
    children: Int,
    onAdultsChange: (Int) -> Unit,
    onChildrenChange: (Int) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Guests", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Adults")
            Row {
                Button(onClick = { if (adults > 0) onAdultsChange(adults - 1) }) { Text("-") }
                Text("$adults", modifier = Modifier.padding(horizontal = 8.dp))
                Button(onClick = { onAdultsChange(adults + 1) }) { Text("+") }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Children")
            Row {
                Button(onClick = { if (children > 0) onChildrenChange(children - 1) }) { Text("-") }
                Text("$children", modifier = Modifier.padding(horizontal = 8.dp))
                Button(onClick = { onChildrenChange(children + 1) }) { Text("+") }
            }
        }
    }
}
