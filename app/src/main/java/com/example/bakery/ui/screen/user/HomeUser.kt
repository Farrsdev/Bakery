package com.example.bakery.ui.screen.user

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bakery.R
import com.example.bakery.ui.screen.user.ui.theme.BakeryTheme
import com.example.bakery.ui.theme.CokelatTua
import com.example.bakery.ui.theme.KremTeksTombol
import com.example.bakery.ui.theme.LatarBawah

@Composable
fun HomeUser(modif: Modifier = Modifier) {
    var search by remember { mutableStateOf("") }
    
    val option = listOf(
        "Crossaint",
        "Bread",
        "Donuts",
        "Cakes",
        "Patries"
    )
    
    var selectedIndex by remember { mutableStateOf(0) }
    Column(
        modifier = modif.fillMaxSize().padding(16.dp)
    ) {
        OutlinedTextField(
            value = search,
            onValueChange = {search = it},
            placeholder = {
                Text("Cari pastri yang lezat")
            },
            modifier = modif.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Search, "search_ic", tint = CokelatTua)
            }
        )
        Spacer(modif.height(20.dp))
        Box(
            modifier = modif.fillMaxWidth().height(240.dp).clip(shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.BottomStart
        ) {
            Image(painterResource(R.drawable.specialofferbg), "background", contentScale = ContentScale.FillWidth, colorFilter = ColorFilter.tint(
                color = Color.Black.copy(alpha = 0.2f),
                blendMode = BlendMode.Multiply
            ))
            
            Column(modifier = modif.fillMaxWidth().padding(16.dp)) { 
                Text("Penawaran Spesial", color = Color.White, modifier = modif.clip(shape = RoundedCornerShape(20.dp)).background(color = CokelatTua).padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 10.sp,  fontWeight = FontWeight.Bold)
                Text("Kenikmatan Pagi", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Dapatkan diskon 20% untuk pembelian dibawah jam 10 pagi", color = Color.White,  fontWeight = FontWeight.SemiBold)
            }
        }

        LazyRow (
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp) 
        ){ 
            itemsIndexed(option) {index, opt ->
                val isSelected = index == selectedIndex
                
                val backgroundColor by animateColorAsState(
                    targetValue = if(isSelected) CokelatTua else LatarBawah,
                    label = "backgroundColorAnimation"
                )
                
                val textColor by animateColorAsState(
                    targetValue = if(isSelected) Color.White else CokelatTua,
                    label = "backgroundColorAnimation"
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp)) 
                        .background(backgroundColor)
                        .clickable {
                            selectedIndex = index
                        }
                        .padding(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = opt,
                        color = textColor,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
        
        Spacer(modif.height(20.dp))
        Row (modifier = modif.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){ 
            Text("Produk Popular", fontSize = 24.sp)
            Text("Liat semua", color = CokelatTua)
        }
        Spacer(modif.height(10.dp))

        LazyColumn(modifier = modif.fillMaxWidth()) { 
            
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Prev() {
    HomeUser()
}