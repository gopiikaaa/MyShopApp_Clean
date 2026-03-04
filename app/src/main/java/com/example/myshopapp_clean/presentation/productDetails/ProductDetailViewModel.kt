package com.example.myshopapp_clean.presentation.productDetails

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myshopapp_clean.data.local.entity.CartEntity
import com.example.myshopapp_clean.data.local.entity.WishlistEntity
import com.example.myshopapp_clean.data.repo.LocalRepository
import com.example.myshopapp_clean.data.repo.ProductRepoImpl
import com.example.myshopapp_clean.domain.model.ProductDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductDetailViewModel (
    application: Application

) : AndroidViewModel(application){

    private val productRepository = ProductRepoImpl()

    private val localRepository = LocalRepository(application)



    private val _product = MutableStateFlow<ProductDetail?>(null)
    val product =_product.asStateFlow()


    private val _isWishlisted=MutableStateFlow(false)
    val isWishlisted=_isWishlisted.asStateFlow()

    fun loadProduct(id: Int) {
        viewModelScope.launch {

            // 1️⃣ Load product from API
            val result = productRepository.getProductDetails(id)
            _product.value = result

            // 2️⃣ ⭐ CHECK wishlist from Room DB (THIS WAS MISSING)
            _isWishlisted.value = localRepository.isWishlisted(id)
        }
    }


    fun addToCart(quantity:Int){
        val item =_product.value?:return

        viewModelScope.launch {
            localRepository.addToCart(
                entity = CartEntity(
                    productId = item.id,
                    title = item.title,
                    image = item.images[0],
                    price = item.price,
                    quantity = quantity
                )
            )

        }

    }

    fun toggleWishlist() {
        val item = _product.value ?: return

        viewModelScope.launch {
            if (_isWishlisted.value) {
                localRepository.removeFromWishlist(item.id)
                _isWishlisted.value = false
            } else {
                localRepository.addToWishlist(
                    WishlistEntity(
                        productId = item.id,
                        title = item.title,
                        price = item.price,
                        image = item.images.firstOrNull() ?: ""
                    )
                )
                _isWishlisted.value = true
            }
        }
    }


}