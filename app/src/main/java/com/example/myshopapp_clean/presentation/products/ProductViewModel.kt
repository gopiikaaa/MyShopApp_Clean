package com.example.myshopapp_clean.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myshopapp_clean.data.repo.ProductRepoImpl
import com.example.myshopapp_clean.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {
    private val repository = ProductRepoImpl()
    private val _products= MutableStateFlow<List<Product>>(emptyList())
    val products=_products.asStateFlow()

    private val _loading=MutableStateFlow(true)
    val loading=_loading.asStateFlow()


    fun loadProducts(category: String){
        viewModelScope.launch {
            _loading.value=true
            _products.value=repository.getProductsByCategory(category)
            _loading.value=false

        }
    }

}