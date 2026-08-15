package com.example.bakery.data.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bakery.AppDatabase
import com.example.bakery.data.models.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {
    val productDao = AppDatabase.getDb(application.applicationContext).productDao()
  
    private val _product = MutableStateFlow<Product?>(null)
    val product = _product.asStateFlow()

    var errorMsg by mutableStateOf<String?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set
        
    var isActionSuccess by mutableStateOf(false)
        private set
        
    fun clearState() {
        _product.value = null
        errorMsg = null
        isActionSuccess = false
    }
    
    fun getAllProducts() : Flow<List<Product>>{
        return productDao.getAllProducts()
    }
    
    fun getProductsById(id: Int){
        viewModelScope.launch { 
            isLoading = true
            errorMsg = null
            
            try{
                val res = productDao.getProductById(id)
                
                if(res != null){
                    _product.value = res
                } else  {
                    errorMsg = "Produk tidak ditemukan!"
                }
                
            } catch (e: Exception){
                errorMsg = e.message
            } finally {
                isLoading = false
            }
            
        }
    }
    
    fun getProductsByCategories(categoryId: Int) : Flow<List<Product>>{
        return productDao.getProductsByCategory(categoryId)
    }
    
    fun insertProduct(product: Product) {
        viewModelScope.launch {
            isLoading = true
            errorMsg = null
            isActionSuccess = false
            try {
                productDao.insertProduct(product)
                isActionSuccess = true
            } catch (e: Exception) {
                errorMsg = e.message
            } finally {
                isLoading = false
            }
        }
    }
    
    fun updateProduct(product: Product) {
        viewModelScope.launch {
            isLoading = true
            errorMsg = null
            isActionSuccess = false
            try {
                productDao.updateProduct(product)
                isActionSuccess = true
            } catch (e: Exception) {
                errorMsg = e.message
            } finally {
                isLoading = false
            }
        }
    }
    
    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            isLoading = true
            errorMsg = null
            isActionSuccess = false
            try {
                productDao.deleteProduct(product)
                isActionSuccess = true
            } catch (e: Exception) {
                errorMsg = e.message
            } finally {
                isLoading = false
            }
        }
    }
    
}