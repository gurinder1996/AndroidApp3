package com.louiserennick.touchdownapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color      // <-- ADD THIS
import com.louiserennick.touchdownapp.data.model.Product
import com.louiserennick.touchdownapp.utils.getDrawableId

// ProductCard component displays a product with its image, name, price and description in a card format
// This card is clickable and will navigate to the product detail screen when tapped
@Composable
fun ProductCard(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Load the product image from drawables using the ImageMapper utility
            Image(
                painter = painterResource(id = getDrawableId(product.image)),
                contentDescription = product.name,
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(8.dp))

            // ⭐ Force visible text color
            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black      // <-- FIXED
            )

            Text(
                text = product.formattedPrice,
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray   // <-- FIXED
            )
            Spacer(Modifier.height(8.dp))

            // Display the product description
            Text(
                text = product.description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Black,
                maxLines = 2
            )
        }
    }
}
