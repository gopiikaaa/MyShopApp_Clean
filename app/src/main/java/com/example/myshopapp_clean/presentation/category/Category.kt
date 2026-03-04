package com.example.myshopapp_clean.presentation.category


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myshopapp_clean.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Categories(navController: NavHostController,
               viewModel: CategoryVM = CategoryVM()) {
    val categories by viewModel.categories.collectAsState()

    var searchText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    androidx.compose.material3.TextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        placeholder = { Text("Search categories...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                            .padding(horizontal = 12.dp)

                    )

                }
            )

        }
    ) { paddingValues ->
        Column(modifier=Modifier.padding(paddingValues)) {

            Image(
                painter = painterResource(id = R.drawable.bannerecom),
                contentDescription = "Banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .padding(15.dp)


            )

            val filteredCategories = categories.filter {
                it.name.contains(searchText, ignoreCase = true)
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
               modifier = Modifier.weight(1f),



            ) {
                items(filteredCategories) { category ->
                    CategoryCard(category) {
                        navController.navigate("products/${category.slug}")

                    }


                }
            }
        }
    }
}