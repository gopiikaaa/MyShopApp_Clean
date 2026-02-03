package com.example.myshopapp_clean.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myshopapp_clean.data.local.entity.WishlistEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WishlistDao {
    @Query("SELECT * FROM wishlist")
    fun getWishlist(): Flow<List<WishlistEntity>>

     @Insert(onConflict = OnConflictStrategy.REPLACE)
     suspend fun insert(item: WishlistEntity)

     @Query("DELETE FROM wishlist WHERE productId = :id")
     suspend fun delete(id: Int)

     @Query("SELECT EXISTS (SELECT 1 FROM wishlist WHERE productId = :id)")
     suspend fun isWishlisted(id: Int): Boolean



}