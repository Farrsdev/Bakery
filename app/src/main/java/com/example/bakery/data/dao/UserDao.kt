package com.example.bakery.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.bakery.data.models.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM User WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email:String, password:String) : User?
    
    @Insert
    suspend fun register(user: User)
    
    @Query("SELECT EXISTS(SELECT 1 FROM User WHERE email = :email)")
    suspend fun isEmailExists(email: String) : Boolean
    
    @Query("SELECT * FROM User")
    fun getAllUsers() : Flow<List<User>>
    
}