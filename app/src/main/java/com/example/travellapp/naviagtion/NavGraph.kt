package com.example.travellapp.naviagtion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.travellapp.screens.dashboard.DashBoard
import com.example.travellapp.screens.dashboard.bars.FavoritesScreen
import com.example.travellapp.screens.dashboard.bars.HomeScreen
import com.example.travellapp.screens.dashboard.bars.ProfileScreen
import com.example.travellapp.screens.dashboard.bars.SearchScreen
import com.example.travellapp.screens.dashboard.component.home.TravelDetails
import com.example.travellapp.screens.splashscreen.SplashScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(
                onExploreClick = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }
        composable("dashboard") {
            DashBoard(navController = navController)
        }
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("search") {
            SearchScreen(navController = navController)
        }
        composable("favorite") {
            FavoritesScreen(navController = navController)
        }
        composable("user") {
            ProfileScreen(navController = navController)
        }
        composable("travelDetails") {
            TravelDetails()
        }
    }
}