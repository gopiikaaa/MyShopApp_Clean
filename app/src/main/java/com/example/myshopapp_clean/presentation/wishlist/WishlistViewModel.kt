package com.example.myshopapp_clean.presentation.wishlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myshopapp_clean.data.repo.LocalRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class WishlistViewModel (
    application: Application
): AndroidViewModel(application){
    private val repository= LocalRepository(application)
    val wishlistItems = repository.getWishlist()

        .stateIn(

            viewModelScope,

            SharingStarted.WhileSubscribed(5000),

            emptyList()

        )


    fun removeFromWishlist(productId:Int){
        viewModelScope.launch {
            repository.removeFromWishlist(productId)
        }

    }
}