package com.example.myshopapp_clean.data.repo

import android.content.Context
import com.example.myshopapp_clean.data.local.AppDatabase
import com.example.myshopapp_clean.data.local.entity.CartEntity
import com.example.myshopapp_clean.data.local.entity.WishlistEntity
import kotlinx.coroutines.flow.Flow

class LocalRepository(context : Context) {
    private val db = AppDatabase.Companion.get(context)
    private val cartDao = db.cartDao()
    private val wishlistDao = db.wishlistDao()

    //CART

    fun getCart() = cartDao.getCartItems()

    suspend fun addToCart(entity: CartEntity){
        cartDao.insert(entity)
    }
    suspend fun updateQty(id: Int, qty: Int){
        cartDao.updateQuantity(id, qty)
    }
    suspend fun removeFromCart(id: Int){
        cartDao.delete(id)
    }

    //WISHLIST

    fun getWishlist(): Flow<List<WishlistEntity>> = wishlistDao.getWishlist()

    suspend fun addToWishlist(entity: WishlistEntity){
        wishlistDao.insert(entity)
    }
    suspend fun removeFromWishlist(id: Int){
        wishlistDao.delete(id)
    }
    suspend fun isWishlisted(id: Int): Boolean {
        return wishlistDao.isWishlisted(id)
    }


}