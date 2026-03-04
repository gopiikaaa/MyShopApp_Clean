package com.example.myshopapp_clean.presentation.wishlist

import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myshopapp_clean.data.local.entity.WishlistEntity
import com.example.myshopapp_clean.domain.model.Product

@Composable
fun WishlistItem(
    item: WishlistEntity,
    onRemove:()-> Unit,
    onClick:()->Unit
){
    Card(
        modifier= Modifier.padding(12.dp)
            .fillMaxWidth()
            .clickable{onClick()},
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier=Modifier.padding(12.dp)
        ) {
            AsyncImage(
                model=item.image,
                contentDescription = item.title,
                modifier=Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier=Modifier.width(12.dp))

            Column(
                modifier=Modifier.weight(1f)
            ) {
                Text(
                    text=item.title,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )

                Spacer(modifier=Modifier.height(6.dp))
                Text(
                    text="$${item.price}",
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier=Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = Color(0xFFFFC107),
                        modifier=Modifier.size(18.dp)

                    )



                }

            }
            IconButton(onClick = onRemove) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Remove"
                )
            }
        }
    }
}

//    Card(
//        modifier= Modifier.padding(8.dp)
//            .fillMaxWidth(),
//        shape= RoundedCornerShape(16.dp),
//        elevation= CardDefaults.cardElevation(4.dp)
//    ){
//        Row(
//            modifier=Modifier.padding(12.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            AsyncImage(
//                model=item.image,
//                contentDescription = item.title,
//                modifier= Modifier.size(80.dp).clip(RoundedCornerShape(12.dp))
//            )
//            Spacer(modifier=Modifier.width(12.dp))
//
//
//                Text(
//                    text=item.title,
//                    fontWeight = FontWeight.Bold,
//                    maxLines = 2
//                )
//
//                Spacer(modifier=Modifier.height(4.dp))
//
//                Text(
//                    text="%.2f".format(item.price),
//                    color= MaterialTheme.colorScheme.primary
//                )

