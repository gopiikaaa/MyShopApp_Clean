package com.example.myshopapp_clean.domain.model

data class Product(
    val id: Int,
    val title: String,
    val image : String,
    val price: Double,
    val rating :Double
)
// this data class is optional , u can use product class with the required parametres only
data class ProductDetail(
    val id: Int,
    val title: String,
    val images : List<String>,
    val price: Double,
    val rating :Double,
    val description : String,
    val brand : String?
)