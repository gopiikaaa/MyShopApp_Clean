package com.example.myshopapp_clean.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myshopapp_clean.presentation.cart.CartScreen
import com.example.myshopapp_clean.presentation.category.Categories
import com.example.myshopapp_clean.presentation.productDetails.ProductDetailScreen
import com.example.myshopapp_clean.presentation.products.ProductListScreen
import com.example.myshopapp_clean.presentation.splash.SplashScreen
import com.example.myshopapp_clean.presentation.wishlist.WishListScreen
import kotlinx.coroutines.flow.callbackFlow

@Composable
fun NavGraph(navController : NavHostController){
    NavHost(
        navController = navController,
        startDestination = "SPLASH")
    {
    composable("splash"){
        SplashScreen(navController)
    }
    composable("categories"){
        Categories(navController)

    }
        composable("products/{category}"){
            backStackEntry ->
            val category = backStackEntry.arguments?.getString("category")!!
            ProductListScreen(category,navController)
        }

        composable("productDetails/{id}" ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")!!.toInt()
            ProductDetailScreen(id, navController = navController)
        }
        composable("cart"){
            CartScreen()

        }
        composable("wishlist"){
            WishListScreen( navController = navController)
        }
    }
}

