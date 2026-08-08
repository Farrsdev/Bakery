package com.example.bakery.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.bakery.ui.screen.auth.LoginUi
import com.example.bakery.ui.screen.auth.RegisterUi
import com.example.bakery.ui.screen.user.UserTemplateScreen
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun BakeryApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isAuthScreen = currentRoute == "login" || currentRoute == "register"
    
    // Tentukan indeks tab yang sedang aktif (0: Home, 1: Products, 2: Transaksi, 3: Profile)
    val selectedIndex = when (currentRoute) {
        "home" -> 0
        "products" -> 1
        "transaction" -> 2
        "profile" -> 3
        else -> 0
    }

    UserTemplateScreen(
        showBars = !isAuthScreen,
        selectedItem = selectedIndex,
        onItemSelected = { index ->
            val route = when (index) {
                0 -> "home"
                1 -> "products"
                2 -> "transaction"
                3 -> "profile"
                else -> "home"
            }
            navController.navigate(route) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        },
        onGoToCart = {
            // TODO: Arahkan ke halaman keranjang (cart)
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = "login" 
        ) {
            composable("login") {
                LoginUi(
                    onGoToRegist = { navController.navigate("register") },
                    onLoginSuccess = {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }
            composable("register") {
                RegisterUi(
                    onGoToLogin = { navController.navigate("login") }
                )
            }
            
            composable("home") {
                // TODO: Ganti dengan HomeScreen sungguhan nanti
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Halaman Home")
                }
            }
            composable("products") {
                // TODO: Ganti dengan ProductsScreen sungguhan nanti
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Halaman Products")
                }
            }
            composable("transaction") {
                // TODO: Ganti dengan TransactionScreen sungguhan nanti
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Halaman Riwayat Transaksi")
                }
            }
            composable("profile") {
                // TODO: Ganti dengan ProfileScreen sungguhan nanti
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Halaman Profil Pengguna")
                }
            }
        }
    }
}
