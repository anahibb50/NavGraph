package com.example.myapplication.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.screens.DashboardScreen
import com.example.myapplication.ui.screens.LoginScreen

@Composable
fun AppNavigation() {
    // 1. Instanciamos el NavController, que controla la navegación de la app
    val navController = rememberNavController()

    // 2. Definimos el NavHost, que funciona como mapa de rutas
    // startDestination indica qué pantalla aparece primero
    NavHost(
        navController = navController,
        startDestination = "auth"
    ) {
        // Destino 1: Login
        composable("auth") {
            LoginScreen(
                onLoginSuccess = {
                    // Navega al Dashboard y elimina Login de la pila
                    navController.navigate("main") {
                        popUpTo("auth") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Destino 2: Dashboard
        composable("main") {
            DashboardScreen(
                onLogout = {
                    navController.navigate("auth"){
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }
    }
}