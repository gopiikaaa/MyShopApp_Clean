package com.example.myshopapp_clean.presentation.productDetails

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun QuantitySelector(
    quantity : Int,
    onIncrease :() -> Unit,
    onDecrease : () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier= Modifier.border(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline,
            shape= RoundedCornerShape(12.dp)

        ).padding(horizontal =12.dp,vertical = 6.dp)
    ) {
        IconButton(
            onClick = onDecrease,
            enabled= quantity>1
        ) {
            Icon(
                imageVector = Icons.Default.Remove,
                contentDescription = "Decrease quantity"
            )
        }
        Text(
            text=quantity.toString(),
            fontWeight= FontWeight.SemiBold,
            modifier=Modifier.padding(horizontal = 8.dp)

            )
        IconButton(
            onClick = onIncrease
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Increase quantity"
            )
        }
        }
    }
