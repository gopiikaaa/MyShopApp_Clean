package com.example.myshopapp_clean.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName ="cart")
data class CartEntity(
    @PrimaryKey val productId: Int,
    val quantity: Int,
    val title : String,
    val price :Double,
    val image :String
)
