package com.example.bakery.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.bakery.data.models.Review
import kotlinx.coroutines.flow.Flow

@Dao
interface ReviewDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReview(review: Review)

    @Update
    suspend fun updateReview(review: Review)

    @Delete
    suspend fun deleteReview(review: Review)

    @Query("SELECT * FROM reviews WHERE productId = :productId ORDER BY createdAt DESC")
    fun getReviewsByProduct(productId: Int): Flow<List<Review>>
    
    @Query("SELECT * FROM reviews WHERE userId = :userId AND productId = :productId LIMIT 1")
    suspend fun getReviewByUserAndProduct(userId: Int, productId: Int): Review?
}
