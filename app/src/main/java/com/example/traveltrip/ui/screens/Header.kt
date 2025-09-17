package com.example.traveltrip.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.traveltrip.navigation.Routes

@Composable
fun Header(navController: NavController) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Logo / App Name
        Text(
            text = "TravelTrip",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.clickable {
                navController.navigate(Routes.HOME) {
                    popUpTo(Routes.HOME) { inclusive = true }
                }
            }
        )

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // Home Link
            Text(
                text = "Home",
                modifier = Modifier.clickable { navController.navigate(Routes.HOME) }
            )

            // My Trips Link
            Text(
                text = "My Trips",
                modifier = Modifier.clickable { navController.navigate(Routes.MY_TRIPS) }
            )

            // Logout Button
            Button(onClick = {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.HOME) { inclusive = true }
                }
            }) {
                Text("Logout")
            }
        }
    }
}
