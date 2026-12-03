package com.ferrytech.android_poc.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ferrytech.android_poc.ui.screens.HomeScreen
import com.ferrytech.android_poc.ui.screens.LoginScreen
import com.ferrytech.android_poc.ui.screens.ProfileScreen

//Navigation Host
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        NavHost(
            navController = navController,
            startDestination = "login"
        ) {

            composable("login") {
                LoginScreen(
                    onNavigate = {
                        navController.navigate("home")
                    }
                )
            }

            composable("home") {
                HomeScreen(
                    onNavigate = {
                        navController.navigate("profile")
                    }
                )
            }

            composable("profile") {
                ProfileScreen(
                    onBack ={
                        navController.popBackStack()
                    }
                )

            }
        }
    }
}