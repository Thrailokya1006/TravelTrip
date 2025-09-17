package com.example.traveltrip

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.traveltrip.navigation.Routes
import com.example.traveltrip.ui.screens.LoginScreen
import com.example.traveltrip.ui.screens.SplashScreen
import com.example.traveltrip.ui.screens.HomeScreen
import com.example.traveltrip.ui.screens.BookTripScreen
import com.example.traveltrip.ui.screens.MyTripsScreen
import com.example.traveltrip.ui.screens.Trip
import com.example.traveltrip.ui.viewmodel.AuthViewModel



@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: AuthViewModel
) {
    NavHost(navController, startDestination = Routes.SPLASH) {

        // Splash screen
        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }

        // Login screen
        composable(Routes.LOGIN) {
            LoginScreen(navController, viewModel)
        }

        // Home screen
        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        // Book a Trip flow
        composable(Routes.BOOK_TRIP) {
            BookTripScreen()
        }

        // Confirmation screen placeholder
        composable(Routes.CONFIRMATION) {
            Text("Step 4: Confirmation Screen (Placeholder)")
        }

        // My Trips screen
        composable(Routes.MY_TRIPS) {
            // For now, passing empty list (replace with actual trips later)
            val trips = remember { listOf<Trip>() }
            MyTripsScreen(trips = trips)
        }
    }
}
