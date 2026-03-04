package com.example.myshopapp_clean.presentation.wishlist

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishListScreen(
    viewModel: WishlistViewModel=viewModel(),
    navController: NavHostController
){
    val wishlist by viewModel.wishlistItems.collectAsState()

    Scaffold(
        topBar={
            TopAppBar(title={Text("Wishlist")})
        }
    ) {
        padding->
        if(wishlist.isEmpty()){
            Box(
                modifier= Modifier.fillMaxSize()
                    .padding(padding),
                contentAlignment=Alignment.Center

            ){
                Text("Your wishlist is empty")
            }
        }else{
            Column(
                modifier= Modifier.fillMaxSize()
                    .padding(padding)
            ) {
                wishlist.forEach{item ->
                    WishlistItem(
                        item=item,
                        onRemove={
                            viewModel.removeFromWishlist(item.productId)
                        },
                        onClick={
                            navController.navigate("productDetails/${item.productId}")
                        }
                    )
                }
            }
        }
    }
}

