package com.example.bakery.ui.screen.admin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PointOfSale
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.bakery.ui.screen.user.NavItem
import com.example.bakery.ui.screen.user.UserTemplateScreen
import com.example.bakery.ui.theme.BakeryTheme
import com.example.bakery.ui.theme.CokelatMuda
import com.example.bakery.ui.theme.CokelatTua
import com.example.bakery.ui.theme.PillTerpilih
import com.example.bakery.ui.theme.WarnaDrawer
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminOwnTemplateScreen(
    modif: Modifier = Modifier,
    selectedItem: Int =  0,
    onItemSelected: (Int) -> Unit = {},
    content: @Composable () -> Unit = {}
) {
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    
    val items = listOf(
        NavItem("Dashboard", Icons.Outlined.Dashboard, Icons.Filled.Dashboard),
        NavItem("Sales", Icons.Outlined.PointOfSale, Icons.Filled.PointOfSale),
        NavItem("Dashboard", Icons.Outlined.Analytics, Icons.Filled.Analytics),
        NavItem("Customers", Icons.Outlined.Person, Icons.Filled.Person),
        NavItem("Transaction Reports", Icons.AutoMirrored.Outlined.ReceiptLong, Icons.AutoMirrored.Filled.ReceiptLong),
    )
    
    val itemsOther = listOf<NavItem>(
        NavItem("Settings", Icons.Outlined.Settings, Icons.Filled.Settings),
        NavItem("Logout", Icons.AutoMirrored.Outlined.Logout, Icons.AutoMirrored.Filled.Logout),
    )
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(280.dp),
                drawerContainerColor = WarnaDrawer
            ) {
                Row (modifier = modif.fillMaxWidth().padding(16.dp)){
                    Box (
                        modifier = modif.clip(CircleShape).size(48.dp),
                        contentAlignment = Alignment.Center
                    ){ 
                        Text("F")                        
                    }
                    Column(modifier = modif.fillMaxWidth().padding(start = 8.dp)) { 
                        Text("Admin Portal", fontSize = 24.sp, color = CokelatTua)
                        Text("Crossy Bakery's Admin", color = CokelatMuda)
                    }
                }

                HorizontalDivider()
                Spacer(modifier = modif.height(20.dp))
                
                items.forEachIndexed { index, item ->
                    val selected = selectedItem == index
                    NavigationDrawerItem(
                        label = {
                            Text(item.label)
                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedIconColor = CokelatTua,
                            unselectedIconColor = CokelatMuda,
                            selectedTextColor = CokelatTua,
                            unselectedTextColor = CokelatMuda,
                            selectedContainerColor = PillTerpilih,
                            unselectedContainerColor = WarnaDrawer
                        ),
                        selected = selectedItem == index,
                        icon = {
                            Icon(if(selected) item.selectedIcon else item.unselectedIcon, "Icon")
                        },
                        onClick = {
                            onItemSelected(index)
                        }
                    )
                }
                Spacer(modif.weight(1f))
                
                itemsOther.forEachIndexed { index, item ->
                    val actualIndex = items.size + index
                    val selected = selectedItem == actualIndex
                    NavigationDrawerItem(
                        label = {
                            Text(item.label)
                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedIconColor = CokelatTua,
                            unselectedIconColor = CokelatMuda,
                            selectedTextColor = CokelatTua,
                            unselectedTextColor = CokelatMuda,
                            selectedContainerColor = PillTerpilih,
                            unselectedContainerColor = WarnaDrawer
                        ),
                        selected = selected,
                        icon = {
                            Icon(if(selected) item.selectedIcon else item.unselectedIcon, "Icon")
                        },
                        onClick = {
                            onItemSelected(actualIndex)
                        }
                    )
                }
            }            
        }
    ) { 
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
                        IconButton(
                            onClick = { 
                                scope.launch { 
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = CokelatTua
                            )
                        }
                    },
                )
            }
        ) { p-> 
            Column(modif.padding(p).fillMaxSize()) { 
                content()
            }
        }
    }
}

@Preview
@Composable
private fun PrevAdmin() {
    var selectedItem by remember { mutableIntStateOf(0) }
    AdminOwnTemplateScreen(selectedItem = selectedItem, onItemSelected = {i -> selectedItem = i})
}

