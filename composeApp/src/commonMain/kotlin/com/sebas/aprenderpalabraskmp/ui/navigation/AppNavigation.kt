package com.sebas.aprenderpalabraskmp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sebas.aprenderpalabraskmp.ui.screens.LoginScreen
import com.sebas.aprenderpalabraskmp.ui.screens.MainScreen
import com.sebas.aprenderpalabraskmp.ui.screens.RegistrationScreen
import com.sebas.aprenderpalabraskmp.viewmodels.ThemeViewModel

@Composable
fun AppNavigation(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController = navController)
        }
        composable("registration") {
            RegistrationScreen(navController = navController)
        }
        composable("main") {
            MainScreen(themeViewModel = themeViewModel)
        }
    }
}
