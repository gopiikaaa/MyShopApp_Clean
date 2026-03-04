package com.example.myshopapp_clean.presentation.productDetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    productId: Int,
    navController: NavController,
    viewModel: ProductDetailViewModel = viewModel()
) {
    val product by viewModel.product.collectAsState()

//    var isWishlisted by remember { mutableStateOf(false) }
    val isWishlisted by viewModel.isWishlisted.collectAsState()
    var quantity by remember { mutableStateOf(1) }


    LaunchedEffect(productId) {
        viewModel.loadProduct(productId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = product?.title ?: "",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {

                    IconButton(onClick = { viewModel.toggleWishlist() }) {

                        Icon(

                            imageVector = if (isWishlisted)

                                Icons.Default.Favorite

                            else

                                Icons.Default.FavoriteBorder,

                            contentDescription = "Wishlist",

                            tint = if (isWishlisted)

                                Color.Red

                            else

                                MaterialTheme.colorScheme.onSurface

                        )

                    }

                }
            )
        }
    ) { padding ->
        product?.let { item ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                ImageCarousell(item.images)

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "%.2f".format(item.price),
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                RatingRoww(item.rating)

                Text(
                    text = item.description,
                    modifier = Modifier.padding(16.dp)
                )

                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Quantity",
                        fontWeight = FontWeight.SemiBold
                    )

                    QuantitySelector(
                        quantity = quantity,
                        onIncrease = { quantity++ },
                        onDecrease = {
                            if (quantity > 1) quantity--
                        }
                    )
                }

                Spacer(Modifier.height(20.dp))

                ActionButtons(
                    onAddToCart = {
                        viewModel.addToCart(quantity)
                        navController.navigate("cart")
                    },
//                    onAddToWishlist = {
//                       navController.navigate("wishlist")
//                    }
                )
            }
        }
    }
}
