package com.example.myshopapp_clean.presentation.category


import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Categories(navController: NavHostController,
               viewModel: CategoryVM = CategoryVM()) {
    val categories by viewModel.categories.collectAsState()

    LazyVerticalGrid(
        columns = GridCells.Fixed (2),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(categories) {
            category ->
            CategoryCard(category) {
                navController.navigate("products/${category.slug}")

            }


        }
    }
}