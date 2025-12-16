package com.vk.screenlock.navHost

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vk.screenlock.ui.home.HomeScreen
import com.vk.screenlock.ui.login.BiometricScreen

object Routes {
    const val BIOMETRIC = "biometric"
    const val HOME = "home"
}

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.BIOMETRIC
    ) {

        composable(Routes.BIOMETRIC) {
            BiometricScreen(
                onAuthenticated = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.BIOMETRIC) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen()
        }
    }
}