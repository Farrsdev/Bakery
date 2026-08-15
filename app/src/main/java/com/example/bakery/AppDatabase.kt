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
                        
                        // Seed Akun Admin & Owner (Unik berdasarkan email)
                        db.execSQL("INSERT OR IGNORE INTO User (email, username, password, photo, role, createdAt) VALUES ('admin@bakery.com', 'Farr Admin', '123', '', 'Admin', $time)")
                        db.execSQL("INSERT OR IGNORE INTO User (email, username, password, photo, role, createdAt) VALUES ('owner@bakery.com', 'Crossy Owner', '123', '', 'Owner', $time)")
                        
                        // Seed Akun Pembeli Biasa (ID 3)
                        db.execSQL("INSERT OR IGNORE INTO User (id, email, username, password, photo, role, createdAt) VALUES (3, 'user@bakery.com', 'Farr User', '123', '', 'User', $time)")

                        // Seed Kategori (ID 1 dan 2)
                        db.execSQL("INSERT OR IGNORE INTO categories (id, name, icon) VALUES (1, 'Roti Tawar', '')")
                        db.execSQL("INSERT OR IGNORE INTO categories (id, name, icon) VALUES (2, 'Kue Kering', '')")

                        // Seed Produk (ID 1 dan 2)
                        db.execSQL("INSERT OR IGNORE INTO products (id, categoryId, name, description, price, stock, imageUri) VALUES (1, 1, 'Roti Tawar Kupas', 'Roti tawar gandum lembut tanpa kulit pinggiran', 15000, 20, '')")
                        db.execSQL("INSERT OR IGNORE INTO products (id, categoryId, name, description, price, stock, imageUri) VALUES (2, 2, 'Nastar Nanas Emas', 'Kue kering nastar isi selai nanas asli lumer di mulut', 45000, 10, '')")

                        // Seed Riwayat Pesanan (Order ID 1) - Dummy transaksi yang sudah SELESAI
                        db.execSQL("INSERT OR IGNORE INTO orders (id, userId, totalAmount, status, orderDate) VALUES (1, 3, 60000, 'COMPLETED', $time)")

                        // Seed Detail Riwayat Pesanan (OrderItem) - Membeli 1 Roti Tawar dan 1 Nastar
                        db.execSQL("INSERT OR IGNORE INTO order_items (id, orderId, productId, quantity, priceAtPurchase) VALUES (1, 1, 1, 1, 15000)")
                        db.execSQL("INSERT OR IGNORE INTO order_items (id, orderId, productId, quantity, priceAtPurchase) VALUES (2, 1, 2, 1, 45000)")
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