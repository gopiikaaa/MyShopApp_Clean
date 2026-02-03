package com.example.myshopapp_clean.data.remote.dto

data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val thumbnail: String,
    val rating: Double
)

data class ProductResponseDto(
    val products : List<ProductDto>
)

data class ProductDetailDto(
    val id: Int,
    val title: String,
    val images : List<String>,
    val price: Double,
    val rating :Double,
    val description : String,
    val brand : String?
)


