package br.com.fiap.recycle.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import br.com.fiap.recycle.screens.HomeScreen
import br.com.fiap.recycle.screens.LocalizationScreen
import br.com.fiap.recycle.screens.LoginScreen
import br.com.fiap.recycle.screens.SignUpScreen


@Composable
fun NavigationRoutes() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destination.LoginScreen.route
    ) {
        composable(Destination.HomeScreen.route) {
            HomeScreen(navController)
        }
        composable(Destination.SignupScreen.route) {
            SignUpScreen(navController)
        }

        composable(Destination.LozalizationScreen.route) {
            LocalizationScreen(navController)
        }

        composable(Destination.LoginScreen.route) {
            LoginScreen(navController)
        }
    }
}