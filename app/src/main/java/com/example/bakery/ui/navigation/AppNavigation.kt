package com.example.bakery.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.bakery.ui.screen.auth.LoginUi
import com.example.bakery.ui.screen.auth.RegisterUi
import com.example.bakery.ui.screen.user.ProdukUser
import com.example.bakery.ui.screen.user.DetailProdukUser
import com.example.bakery.ui.screen.user.UserTemplateScreen
import com.example.bakery.ui.screen.admin.AdminOwnTemplateScreen
import com.example.bakery.data.viewmodel.UserViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bakery.data.viewmodel.CategoryViewModel
import com.example.bakery.data.viewmodel.ProductViewModel
import com.example.bakery.ui.screen.admin.AdminOwnTemplateScreen
import com.example.bakery.ui.screen.user.HomeUser
import com.example.bakery.ui.screen.user.ProdukUser
import com.example.bakery.utillity.ROLE

@Composable
fun BakeryApp() {
    val userViewModel: UserViewModel = viewModel()
    val context = LocalContext.current
    
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val role = userViewModel.roleUser
    
    if (role == null) {
        NavHost(
            navController = navController,
            startDestination = "login"
        ) {
            composable("login") {
                LoginUi(
                    userVm = userViewModel,
                    onGoToRegist = { navController.navigate("register") },
                    onLoginSuccess = {
                        Toast.makeText(context, "Login berhasil!", Toast.LENGTH_SHORT).show()
                    }
                )
            }
            composable("register") {
                RegisterUi(
                    userVm = userViewModel,
                    onGoToLogin = { navController.navigate("login") }
                )
            }
        }
    } else if (role == ROLE.Admin || role == ROLE.Owner) {
        val selectedIndex = when (currentRoute) {
            "admin_dashboard" -> 0
            "admin_sales" -> 1
            "admin_analytics" -> 2
            "admin_customers" -> 3
            "admin_reports" -> 4
            "admin_settings" -> 5 // Index Settings
            "admin_logout" -> 6 // Index Logout
            else -> 0
        }

        AdminOwnTemplateScreen(
            selectedItem = selectedIndex,
            onItemSelected = { index ->
                val route = when (index) {
                    0 -> "admin_dashboard"
                    1 -> "admin_sales"
                    2 -> "admin_analytics"
                    3 -> "admin_customers"
                    4 -> "admin_reports"
                    5 -> "admin_settings"
                    6 -> "admin_logout"
                    else -> "admin_dashboard"
                }
                if (route == "admin_logout") {
                    // Logika Logout
                    // TODO: Reset user data di ViewModel
                } else {
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        ) {
            NavHost(
                navController = navController,
                startDestination = "admin_dashboard"
            ) {
                composable("admin_dashboard") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Dashboard Admin")
                    }
                }
                composable("admin_sales") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Sales Admin")
                    }
                }
                composable("admin_analytics") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Analytics Admin")
                    }
                }
                composable("admin_customers") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Customers List")
                    }
                }
                composable("admin_reports") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Transaction Reports")
                    }
                }
                composable("admin_settings") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Settings")
                    }
                }
            }
        }
    } else {
        val selectedIndex = when (currentRoute) {
            "home" -> 0
            "products" -> 1
            "transaction" -> 2
            "profile" -> 3
            else -> 0
        }
        
        // Sembunyikan baris navigasi atas/bawah jika sedang berada di layar Detail Produk
        val isDetailProduct = currentRoute?.startsWith("detailProduct") == true

        UserTemplateScreen(
            showBottomBar = !isDetailProduct,
            isDetailScreen = isDetailProduct,
            onBackClick = { navController.popBackStack() },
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
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            onGoToCart = {

            }
        ) {
            NavHost(
                navController = navController,
                startDestination = "home"
            ) {
                composable("home") {
                    HomeUser()
                }
                composable("products") {
                    val catVm: CategoryViewModel = viewModel()
                    val productVm: ProductViewModel = viewModel()
                    ProdukUser(
                        catVm = catVm, 
                        produkVm = productVm,
                        onGoToDetailProduct = {i ->
                            navController.navigate("detailProduct/$i")
                        }
                    )
                }
                composable(
                    route = "detailProduct/{productId}",
                    arguments = listOf(navArgument("productId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                    // Memanggil halaman Detail Produk
                    DetailProdukUser(
                        productId = productId,
                        onAddToCart = { id, qty ->
                            // TODO: Panggil fungsi ViewModel untuk masukkan ke Cart
                            // Sementara ini kita sekadar kembali ke produk
                            navController.popBackStack()
                        }
                    )
                }
                
                composable("transaction") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Halaman Riwayat Transaksi")
                    }
                }
                composable("profile") {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Halaman Profil Pengguna")
                    }
                }
            }
        }
    }
}
