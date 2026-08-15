package com.example.bakery.ui.component

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bakery.R
import com.example.bakery.data.models.Product
import com.example.bakery.ui.component.ui.theme.BakeryTheme
import com.example.bakery.ui.theme.OranyeTombol

@Composable
fun CardProduct(modif: Modifier = Modifier, product: Product, onGoToDetailProduct: (Int) -> Unit =  {}) {
    Card(
        modifier = modif
            .fillMaxWidth()
            .height(320.dp)
            .padding(bottom = 10.dp)
            .clickable{
                onGoToDetailProduct(product.id)
            },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = modif.fillMaxSize().padding(12.dp)
        ) {
            Box(
                modifier = modif.fillMaxWidth().height(120.dp)
            ){
                AsyncImage(
                    model = product.imageUri.takeIf { it.isNotBlank() },
                    contentDescription = product.name,
                    modifier = modif.fillMaxSize(),
                    contentScale = ContentScale.Crop    ,
                    placeholder = painterResource(R.drawable.ic_crossynotext),
                    error = painterResource(R.drawable.ic_crossynotext)
                    
                )
                
            }

            Spacer(modif.height(10.dp))
            Text(product.name, fontSize = 24.sp, modifier = modif.padding(bottom = 8.dp))
            
            Text(product.description)
            
            Spacer(modif.weight(1f))

            Row (modifier = modif.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){ 
                Text("Rp${product.price}", color = OranyeTombol, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Box(
                    modifier = modif.clip(CircleShape).background(color = OranyeTombol).size(36.dp),
                    contentAlignment = Alignment.Center
                ){
                    Text("+", fontSize = 20.sp)
                }
            }
        }
    }
}