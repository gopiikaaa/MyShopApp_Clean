package com.example.myshopapp_clean.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="wishlist")
data class WishlistEntity (
    @PrimaryKey val productId: Int,
    val title : String,
    val price :Double,
    val image :String
)
