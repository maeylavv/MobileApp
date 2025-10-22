package com.example.jetpackcompose1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpackcompose1.screen.AuthScreen
import com.example.jetpackcompose1.screen.SignupScreen
import com.example.jetpackcompose1.screen.LoginScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "auth"
    ) {

        composable("auth") {
            AuthScreen(modifier, navController)
        }

        composable("login") {
            // ✅ Pass navController here
            LoginScreen(modifier = modifier, navController = navController)
        }

        composable("signup") {
            SignupScreen(modifier, navController)
        }
    }
}
