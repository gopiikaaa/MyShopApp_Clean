package com.example.myshopapp_clean.data.remote

import com.example.myshopapp_clean.data.remote.dto.CategoryDto
import com.example.myshopapp_clean.data.remote.dto.ProductDetailDto
import com.example.myshopapp_clean.data.remote.dto.ProductResponseDto
import com.example.myshopapp_clean.domain.model.Product
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("products/categories")
    suspend fun getCategories(): List<CategoryDto>  //CategoryDto contains purely json data


    @GET("products/category/{category}")
    suspend fun getProductsByCategory(
        @Path("category") category: String): ProductResponseDto


    @GET("products/{id}")
    suspend fun getProductDetails(@Path("id") id: Int
    ): ProductDetailDto
}


