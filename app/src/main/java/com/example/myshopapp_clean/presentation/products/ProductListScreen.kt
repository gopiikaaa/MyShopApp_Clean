package com.example.myshopapp_clean.presentation.products

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(category: String,navController: NavHostController, viewModel: ProductViewModel = viewModel()) {
    val products by viewModel.products.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(category) {
        viewModel.loadProducts(category)

    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(
            title = {Text(category.uppercase())},
            actions = {
                IconButton(
                    onClick =
                        { navController.navigate("wishlist") }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Favorite,
                        contentDescription = "WishList"
                    )
                }

                IconButton(
                    onClick =
                        { navController.navigate("cart") }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ShoppingCart,
                        contentDescription = "Cart"
                    )
                }

            }
        ) }
    ) {
        padding ->
        if(loading){
            Box(
                modifier= Modifier
                    .fillMaxSize()
                        .padding(padding),
                        contentAlignment = Alignment.Center
                    ){
                CircularProgressIndicator()
            }

        }else{
            LazyColumn(
                modifier= Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                items(products){
                    product ->
                    ProductItem(product) {
                        navController.navigate("productDetails/${product.id}")
                    }
                }
            }
        }
    }

}