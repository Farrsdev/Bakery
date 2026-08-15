package com.example.bakery.ui.screen.user

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items // Gunakan import ini
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.bakery.data.viewmodel.CategoryViewModel
import com.example.bakery.data.viewmodel.ProductViewModel
import com.example.bakery.ui.component.CardProduct
import com.example.bakery.ui.theme.CokelatTua
import com.example.bakery.ui.theme.LatarBawah

@Composable
fun ProdukUser(
    modif: Modifier = Modifier,
    catVm: CategoryViewModel,
    produkVm: ProductViewModel,
    onGoToDetailProduct: (Int) -> Unit = {}
) {
    var search by remember { mutableStateOf("") }
    val categories by catVm.categories.collectAsStateWithLifecycle()

    var selectedCategoryId by remember { mutableStateOf(0) }

    val productsFlow = remember(selectedCategoryId) {
        if (selectedCategoryId == 0) {
            produkVm.getAllProducts()
        } else {
            produkVm.getProductsByCategories(selectedCategoryId)
        }
    }

    val products by productsFlow.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    val filteredProducts = remember(products, search) {
        if (search.isBlank()) {
            products
        } else {
            products.filter { it.name.contains(search, ignoreCase = true) }
        }
    }

    Column(modifier = modif.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            placeholder = { Text("Cari produk kami") },
            leadingIcon = { Icon(Icons.Default.Search, "Search icon", tint = CokelatTua) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow {
            // 1. Tombol Kategori "All"
            item(key = "category_all") {
                val isAllSelected = selectedCategoryId == 0
                val allBgColor by animateColorAsState(
                    targetValue = if (isAllSelected) CokelatTua else LatarBawah,
                    label = "allBgAnim"
                )
                val allTextColor by animateColorAsState(
                    targetValue = if (isAllSelected) Color.White else CokelatTua,
                    label = "allTextAnim"
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(allBgColor)
                        .clickable { selectedCategoryId = 0 }
                        .padding(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = "All",
                        color = allTextColor,
                        fontSize = 14.sp,
                        fontWeight = if (isAllSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.padding(end = 8.dp))
            }

            // 2. Daftar Kategori Dinamis (Menggunakan items(items, key))
            items(
                items = categories,
                key = { it.id }
            ) { cat ->
                val isSelected = cat.id == selectedCategoryId

                val backgroundColor by animateColorAsState(
                    targetValue = if (isSelected) CokelatTua else LatarBawah,
                    label = "categoryBgAnim"
                )

                val textColor by animateColorAsState(
                    targetValue = if (isSelected) Color.White else CokelatTua,
                    label = "categoryTextAnim"
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(backgroundColor)
                        .clickable { selectedCategoryId = cat.id }
                        .padding(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = cat.name,
                        color = textColor,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.padding(end = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(
                items = filteredProducts,
                key = { it.id }
            ) { product ->
                CardProduct(
                    product = product,
                    onGoToDetailProduct ={i ->
                        onGoToDetailProduct(i)
                    }
                )
            }
        }
    }
}