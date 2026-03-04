package com.example.myshopapp_clean.presentation.productDetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ActionButtons(
    onAddToCart:() -> Unit,
//    onAddToWishlist:() -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    )
    {
        Button(
            onClick = onAddToCart,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp)

        ) {
            Text("Add to Cart")
        }

//        OutlinedButton(
//            onClick = onAddToWishlist,
//            modifier = Modifier.weight(1f),
//            shape = RoundedCornerShape(12.dp)
//        ) {
//            Text("Wishlist")
//        }
    }
}