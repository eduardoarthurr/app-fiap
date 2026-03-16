package br.com.fiap.recycle.navigation

sealed class Destination(val route: String) {

    object LozalizationScreen: Destination (route = "lozalization")
    object LoginScreen: Destination("login")
    object SignupScreen: Destination("signup")
    object HomeScreen: Destination("home")
    object ListScreen: Destination("list")
    object InfoScreen: Destination("info")
    object AddScreen: Destination("add")
    companion object {

    }
}