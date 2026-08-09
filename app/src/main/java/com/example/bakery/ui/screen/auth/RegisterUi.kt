package com.example.bakery.ui.screen.auth

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bakery.R
import com.example.bakery.data.models.User
import com.example.bakery.data.viewmodel.UserViewModel
import com.example.bakery.ui.theme.BakeryTheme
import com.example.bakery.ui.theme.CokelatTua
import com.example.bakery.ui.theme.CokelatMuda
import com.example.bakery.ui.theme.OranyeTombol
import com.example.bakery.ui.theme.KremTeksTombol
import com.example.bakery.ui.theme.MerahLink

@Composable
fun RegisterUi(modif: Modifier = Modifier, userVm: UserViewModel, onGoToLogin: () -> Unit = {}) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showConfirmPassword by remember { mutableStateOf(false) }

    val context = LocalContext.current
    
    LaunchedEffect(userVm.errorMsg) {
        userVm.errorMsg?.let { pesanError ->
            Toast.makeText(context, pesanError, Toast.LENGTH_SHORT).show()
        }
    }
    
    LaunchedEffect(userVm.isRegisterSuccess) {
        if(userVm.isRegisterSuccess)   {
            Toast.makeText(context, "Register Berhasil!", Toast.LENGTH_SHORT).show()
            onGoToLogin()
        }
    }
    
    if(userVm.isLoading){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }

    Scaffold(
        modifier = modif.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(Modifier.height(16.dp))
            
            Image(
                painter = painterResource(R.drawable.ic_crossynotext),
                contentDescription = "Logo Crossy",
                modifier = Modifier.size(110.dp)
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Daftar Akun Baru", 
                fontSize = 24.sp, 
                fontWeight = FontWeight.Bold, 
                color = CokelatTua, 
                textAlign = TextAlign.Center
            )
            
            Spacer(Modifier.height(4.dp))
            
            Text(
                text = "Mulai memesan roti lezat favoritmu.", 
                fontSize = 14.sp,
                color = CokelatTua.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(16.dp))
            
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Nama Lengkap", color = CokelatMuda, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("Nama Anda") },
                    leadingIcon = { Icon(Icons.Default.Person, "", tint = CokelatTua) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp, top = 4.dp),
                    shape = RoundedCornerShape(8.dp)
                )

                Text("Alamat Email", color = CokelatMuda, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { Text("your@gmail.com") },
                    leadingIcon = { Icon(Icons.Default.Email, "", tint = CokelatTua) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp, top = 4.dp),
                    shape = RoundedCornerShape(8.dp)
                )

                Text("Kata Sandi", color = CokelatMuda, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    placeholder = { Text("*******") },
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    leadingIcon = { Icon(Icons.Default.Lock, "", tint = CokelatTua) },
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(if (showPassword) Icons.Default.Visibility else Icons.Default.VisibilityOff, "", tint = CokelatTua)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp, top = 4.dp),
                    shape = RoundedCornerShape(8.dp)
                )

                Text("Konfirmasi Kata Sandi", color = CokelatMuda, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    placeholder = { Text("*******") },
                    visualTransformation = if (showConfirmPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    leadingIcon = { Icon(Icons.Default.Lock, "", tint = CokelatTua) },
                    trailingIcon = {
                        IconButton(onClick = { showConfirmPassword = !showConfirmPassword }) {
                            Icon(if (showConfirmPassword) Icons.Default.Visibility else Icons.Default.VisibilityOff, "", tint = CokelatTua)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp, top = 4.dp),
                    shape = RoundedCornerShape(8.dp)
                )

                Button(
                    onClick = {
                        userVm.register(
                            User(
                                username = name,
                                email =  email,
                                password = password
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OranyeTombol,
                        contentColor = KremTeksTombol
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Daftar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Sudah punya akun?", fontSize = 14.sp)
                    Spacer(Modifier.width(4.dp))
                    TextButton(
                        onClick = onGoToLogin
                    ) { 
                        Text("Login", color = MerahLink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
