package com.example.myshopapp_clean.presentation.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myshopapp_clean.data.local.entity.CartEntity

@Composable
fun CartItem(
    item: CartEntity,
    onIncrease:() ->Unit,
    onDecrease:() ->Unit,
    onRemove:() ->Unit
    ){
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp))
        {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                AsyncImage(
                    model =item.image,
                    contentDescription = item.title,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier=Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)

                ) {
                    Text(
                        text=item.title,
                        fontWeight=FontWeight.Bold,
                       maxLines=2

                    )
                    Spacer(modifier=Modifier.height(4.dp))

                    Text(
                        text ="$ %.2f".format(item.price),
                        color= MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier=Modifier.height(8.dp))

                    //quantity selector
                    Row(verticalAlignment= Alignment.CenterVertically){
                        IconButton(onClick = onDecrease,enabled=item.quantity>1) {
                            Text("-")
                        }

                        Text(
                            text=item.quantity.toString(),
                            fontWeight = FontWeight.Bold,
                            modifier=Modifier.padding(horizontal = 8.dp)
                        )
                        IconButton(onClick = onIncrease) {
                            Text("+")
                        }
                    }
                }
                IconButton(onClick=onRemove) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription="Remove"
                    )
                }

        }
    }

}