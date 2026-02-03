package com.example.myshopapp_clean.domain.repo

import com.example.myshopapp_clean.domain.model.Category
import com.example.myshopapp_clean.domain.model.Product
import com.example.myshopapp_clean.domain.model.ProductDetail

interface ProductRepo {
    suspend fun getCategories(): List<Category>

    suspend fun getProductsByCategory(category: String): List<Product>

    suspend fun getProductDetails(id:Int): ProductDetail

}


