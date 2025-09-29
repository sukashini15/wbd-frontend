package com.example.watermonitoringsystem.dashboard

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.watermonitoringsystem.ViewModel.SymptomApiViewModel
import com.example.watermonitoringsystem.ui.HomeScreen

@Composable
fun AppNavHost(viewModel: SymptomApiViewModel) {
    val navController = rememberNavController()

    // Replace "userId" with the actual logged-in user's ID from your auth/session
    val userId = "123"

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            HomeScreen(navController = navController)
        }

        composable("reportSymptoms") {
            ReportSymptomsScreen(
                viewModel = viewModel,
                navController = navController,
                userId = userId
            )
        }

        composable("viewIoTData") {
            ViewIoTDataScreen(navController)
        }

        composable("waterReport") {
            WaterQualityReportScreen(navController)
        }

        composable("education") {
            EducationHubScreen(navController)
        }

        composable("profile") {
            ProfileCreationScreen()
        }
    }
}
