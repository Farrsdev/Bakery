package com.example.bakery.data.models

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.bakery.utillity.ROLE

@Entity(
    indices = [
        Index(value = ["email"], unique = true)
    ]
)

data class User(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val email:String = "",
    val username:String = "",
    val password:String = "",
    val photo:String = "",
    val role: ROLE = ROLE.User,
    val createdAt: Long = System.currentTimeMillis(),
)
