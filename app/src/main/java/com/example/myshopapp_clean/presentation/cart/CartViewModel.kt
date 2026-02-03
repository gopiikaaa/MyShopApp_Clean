package com.example.myshopapp_clean.presentation.cart

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myshopapp_clean.data.local.entity.CartEntity
import com.example.myshopapp_clean.data.repo.LocalRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(
    application: Application
) : AndroidViewModel(application ){
    private val repository = LocalRepository(application)

    val cartItems = repository.getCart()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(),
            emptyList()
        )

    fun increaseQty(item: CartEntity){
        viewModelScope.launch {
            repository.updateQty(
                id=item.productId,
                qty=item.quantity + 1)
        }

    }

    fun decreaseQty(item : CartEntity) {
        if (item.quantity >1) {
            viewModelScope.launch {
                repository.updateQty(
                    id = item.productId,
                    qty = item.quantity - 1
                )
            }
        }
    }
    fun removeItem(item: CartEntity){
        viewModelScope.launch {
            repository.removeFromCart(item.productId)

        }
    }

}