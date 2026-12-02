
package com.example.niqui.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.niqui.presentation.home.HomeScreen
import com.example.niqui.presentation.login.LoginScreen
import com.example.niqui.presentation.profile.ProfileScreen
import com.example.niqui.presentation.register.RegisterScreen
import com.example.niqui.presentation.transfer.TransferScreen
import com.example.niqui.presentation.transfer.TransactionsScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onRegisterClick = {
                    navController.navigate("register")
                },
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("register") {
            RegisterScreen()
        }

        composable("home") {
            HomeScreen(
                onTransferClick = {
                    navController.navigate("transfer")
                },
                onTransactionsClick = {
                    navController.navigate("transactions")
                },
                onProfileClick = {
                    navController.navigate("profile")
                },
                onLogoutClick = {
                    navController.navigate("login") {
                        popUpTo("home") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("profile") {
            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onLogoutSuccess = {
                    navController.navigate("login") {
                        popUpTo("home") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("transfer") {
            TransferScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("transactions") {
            TransactionsScreen()
        }
    }
}
