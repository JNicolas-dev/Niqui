package com.example.niqui.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.niqui.presentation.register.RegisterScreen

@Composable

fun AppNavigation(){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "register"
    ){
        composable("register") {
            RegisterScreen()
        }
    }
}