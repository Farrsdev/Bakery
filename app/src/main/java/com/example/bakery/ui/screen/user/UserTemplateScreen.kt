package com.example.bakery.ui.screen.user

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.BakeryDining
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bakery.ui.theme.BakeryTheme
import com.example.bakery.ui.theme.CokelatMuda
import com.example.bakery.ui.theme.CokelatTua
import com.example.bakery.ui.theme.KremTeksTombol
import com.example.bakery.ui.theme.LatarAtas
import com.example.bakery.ui.theme.LatarBawah
import com.example.bakery.ui.theme.OranyeTombol
import com.example.bakery.ui.theme.PillTerpilih

data class NavItem(
    val label:String,
    val unselectedIcon: ImageVector,
    val selectedIcon:ImageVector,
    
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserTemplateScreen(
    modif: Modifier = Modifier, 
    selectedItem: Int = 0, 
    showBottomBar: Boolean = true,
    isDetailScreen: Boolean = false,
    onBackClick: () -> Unit = {},
    onItemSelected: (Int) -> Unit = {}, 
    onGoToCart: () -> Unit = {},
    content: @Composable () -> Unit = {}
) {    
    val items = listOf(
        NavItem("Home", Icons.Outlined.Home, Icons.Filled.Home),
        NavItem("Products", Icons.Outlined.BakeryDining, Icons.Filled.BakeryDining),
        NavItem("Transaction", Icons.AutoMirrored.Outlined.ReceiptLong, Icons.AutoMirrored.Filled.ReceiptLong),
        NavItem("Profile", Icons.Outlined.Person, Icons.Filled.Person),
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Crossy Bakery",
                        fontWeight = FontWeight.Bold,
                        color = CokelatTua,
                        fontSize = 24.sp
                    )
                },
                navigationIcon = {
                    if (isDetailScreen) {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = CokelatTua
                            )
                        }
                    } else {
                        IconButton(onClick = { /* TODO: Buka Menu Drawer */ }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = CokelatTua
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onGoToCart) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingCart,
                            contentDescription = "Cart",
                            tint = CokelatTua
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar (
                containerColor = LatarBawah
            ){ 
                items.forEachIndexed { index, item -> 
                    val selected = selectedItem == index
                    NavigationBarItem(
                        selected = selected,
                        onClick = { 
                            onItemSelected(index)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = CokelatTua,
                            unselectedIconColor = CokelatMuda,
                            selectedTextColor = CokelatTua,
                            unselectedTextColor = CokelatMuda,
                            indicatorColor = PillTerpilih
                        ),
                        icon = {
                            Icon(
                                imageVector = if(selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label
                            )
                        },
                        label = {
                            Text(item.label)
                        }
                    )
                }
            }
            }
        }
    ) { p ->
        Column(modifier = modif.fillMaxSize().padding(p)) { 
            content()
        }        
    }
}

@Preview
@Composable
private fun PrevUser() {
    var selectedItem by remember { mutableIntStateOf(0) }
    UserTemplateScreen(selectedItem = selectedItem, onItemSelected = {i -> selectedItem = i})
}