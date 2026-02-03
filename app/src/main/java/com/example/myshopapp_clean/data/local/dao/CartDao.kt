package com.example.myshopapp_clean.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myshopapp_clean.data.local.entity.CartEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Query("SELECT * FROM cart")
    fun getCartItems(): Flow<List<CartEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartEntity)

    @Query("UPDATE cart SET quantity = :qty WHERE productId = :id")
    suspend fun updateQuantity(id: Int, qty: Int)


    @Query("DELETE FROM cart WHERE productId = :id")
    suspend fun delete(id: Int)




}