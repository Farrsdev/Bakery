package com.example.bakery.ui.screen.user

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bakery.data.viewmodel.ProductViewModel
import com.example.bakery.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailProdukUser(
    modifier: Modifier = Modifier,
    productId: Int,
    productVm: ProductViewModel = viewModel(),
    onAddToCart: (Int, Int) -> Unit = { id, qty -> }
) {
    LaunchedEffect(productId) {
        productVm.getProductsById(productId)
    }

    val product by productVm.product.collectAsState()
    var quantity by remember { mutableStateOf(1) }

    Scaffold(
        containerColor = LatarAtas,
        bottomBar = {
            Surface(
                color = LatarBawah,
                shadowElevation = 16.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { 
                            product?.id?.let { onAddToCart(it, quantity) }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CokelatTua),
                        shape = RoundedCornerShape(28.dp)
                    ) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tambah ke Keranjang", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    ) { paddingValues ->
        if (product == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = OranyeTombol)
            }
        } else {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
            ) {
                // Kotak abu-abu krem sebagai placeholder gambar rotinya (rounded corner)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFF2E6DD)), 
                    contentAlignment = Alignment.Center
                ) {
                    Text("Gambar Roti", color = CokelatMuda.copy(alpha = 0.5f))
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Bagian Badge dan Rating
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Badge "In Stock"
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(PillTerpilih.copy(alpha = 0.6f))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if ((product?.stock ?: 0) > 0) "In Stock" else "Out of Stock",
                            color = CokelatTua,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Bintang dan Rating
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = "Rating", tint = OranyeTombol, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("4.8", color = CokelatTua, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Judul Roti
                Text(
                    text = product?.name ?: "",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CokelatTua,
                    lineHeight = 36.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Harga
                Text(
                    text = "Rp ${product?.price}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = CokelatTua
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Garis pembatas tipis
                HorizontalDivider(color = CokelatMuda.copy(alpha = 0.15f))

                Spacer(modifier = Modifier.height(24.dp))

                // Judul Deskripsi
                Text(
                    text = "Description",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = CokelatTua
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Teks Deskripsi
                Text(
                    text = product?.description?.takeIf { it.isNotBlank() } ?: "Deskripsi tidak tersedia.",
                    fontSize = 15.sp,
                    color = CokelatMuda,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Judul Kuantitas
                Text(
                    text = "Quantity",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = CokelatTua
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Pengatur Jumlah Barang (Selector +/-)
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(LatarBawah.copy(alpha = 0.5f))
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Kurang",
                        tint = CokelatTua,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { if (quantity > 1) quantity-- }
                    )
                    
                    Text(
                        text = quantity.toString(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CokelatTua,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )

                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Tambah",
                        tint = CokelatTua,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { if (quantity < (product?.stock ?: 100)) quantity++ }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}