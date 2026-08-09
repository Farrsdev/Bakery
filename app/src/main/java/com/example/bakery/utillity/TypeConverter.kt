package com.example.bakery.utillity

import androidx.room.TypeConverter

class TypeConverter {
    @TypeConverter
    fun fromRole(role: ROLE) : String{
        return role.name
    }
    
    @TypeConverter
    fun toRole(value:String) : ROLE{
        return ROLE.valueOf(value)
    }
    
}