package com.example.myshopapp_clean.utils

import androidx.compose.material.icons.Icons
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.*



fun getCategoryIcon(categorySlug: String): ImageVector {

    return when (categorySlug.lowercase()) {

        "smartphones" -> Icons.Default.PhoneAndroid

        "laptops" -> Icons.Default.Laptop

        "fragrances" -> Icons.Default.Spa

        "skincare" -> Icons.Default.Face

        "groceries" -> Icons.Default.ShoppingCart

        "home-decoration" -> Icons.Default.Home

        "furniture" -> Icons.Default.Chair

        "mens-shirts" -> Icons.Default.Checkroom

        "mens-shoes" -> Icons.Default.Hiking

        "womens-dresses" -> Icons.Filled.Checkroom

        "womens-shoes" -> Icons.Default.LocalMall

        else -> Icons.Default.Category

    }

}