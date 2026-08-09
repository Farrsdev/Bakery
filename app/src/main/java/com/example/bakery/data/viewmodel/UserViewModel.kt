package com.example.bakery.data.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bakery.AppDatabase
import com.example.bakery.data.models.User
import com.example.bakery.utillity.ROLE
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.lang.Exception

class UserViewModel(application: Application) : AndroidViewModel(application) {
    val dao = AppDatabase.getDb(application.applicationContext).userDao()
    
    private val _user = MutableStateFlow<User?>(null)
    val user = _user.asStateFlow()
    
    var isEmailExists by mutableStateOf(false)
        private set
    
    var isRegisterSuccess by mutableStateOf(false)
        private set

    var isLoginSuccess by mutableStateOf(false)
        private set

    var errorMsg by mutableStateOf<String?>(null)
        private set
    
    var isLoading by mutableStateOf(false)
        private set
    
    var roleUser: ROLE? by mutableStateOf(null)
        private set
    
    
    fun login(email:String, password:String){
        viewModelScope.launch {
            isLoading = true
            isLoginSuccess = false
            errorMsg = null
            roleUser = null
            
            try {
                val res =  dao.login(email, password)
                
                if(res != null){
                    _user.value = res
                    roleUser = res.role
                    isLoginSuccess = true
                } else{
                    isLoginSuccess = false
                    errorMsg = "Email atau password salah"

                }

            } catch (e: Exception){
                errorMsg = "Error: ${e.message}"     
            } finally {
                isLoading = false
            }
        }
    }
    
    fun register(user: User) {
        viewModelScope.launch {

            isLoading = true
            isEmailExists = false
            isRegisterSuccess = false
            errorMsg = null
            
            try {
                isEmailExists = dao.isEmailExists(user.email)
                
                if(isEmailExists){
                    return@launch
                }
                
                dao.register(user)
                isRegisterSuccess = true
            } catch (e:Exception){
                errorMsg = "Terjadi kesalahan"     
                isRegisterSuccess = false
            } finally {
                isLoading = false                
            }
        }
    }
}