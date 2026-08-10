package com.example.bakery

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.bakery.data.dao.*
import com.example.bakery.data.models.*
import com.example.bakery.utillity.TypeConverter
import com.example.bakery.utillity.ROLE
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Category::class,
        Product::class,
        CartItem::class,
        Order::class,
        OrderItem::class,
        Review::class
    ],
    version = 5
)
@TypeConverters(TypeConverter::class)
abstract class AppDatabase: RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
    abstract fun reviewDao(): ReviewDao
    
    companion object{
        @Volatile private var INSTANCE: AppDatabase? = null
        
        fun getDb(context: Context) : AppDatabase {
            return  INSTANCE ?: synchronized(this){
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "CrossyDb"
                )
                .addCallback(object : RoomDatabase.Callback() {
                    
                    override fun onOpen(db: SupportSQLiteDatabase) {
                        super.onOpen(db)
                        val time = System.currentTimeMillis()
                        
                        // Gunakan INSERT OR IGNORE: akan dimasukkan jika email belum ada, dan diabaikan jika sudah ada
                        db.execSQL("INSERT OR IGNORE INTO User (email, username, password, photo, role, createdAt) VALUES ('admin@bakery.com', 'Farr Admin', '123', '', 'Admin', $time)")
                        db.execSQL("INSERT OR IGNORE INTO User (email, username, password, photo, role, createdAt) VALUES ('owner@bakery.com', 'Crossy Owner', '123', '', 'Owner', $time)")
                    }
                })
                .fallbackToDestructiveMigration() 
                .build().also { 
                    INSTANCE = it
                }
            }
        }
    }
    
}