package com.louiserennick.touchdownapp.ui.detail

// ProductDetailScreen displays detailed information about a selected product
// It shows the product image, name, price, description and an "Add to Cart" button
// The screen background color is set based on the product's color property
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.louiserennick.touchdownapp.data.model.Product
import com.louiserennick.touchdownapp.utils.getDrawableId   // ✅ ADD THIS

@Composable
fun ProductDetailScreen(
    product: Product,
    onBack: () -> Unit
) {
    // Use a Surface with the product's color as the background
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = product.colorAsColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Top navigation bar with Back button and "Details" title
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = onBack) {
                    Text("Back")
                }
                Text(
                    text = "Details",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(64.dp))
            }

            Spacer(Modifier.height(16.dp))

            // Display product image using the ImageMapper utility
            Image(
                painter = painterResource(id = getDrawableId(product.image)),
                contentDescription = product.name,
                modifier = Modifier
                    .height(220.dp)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // Display product name
            Text(
                text = product.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // Display formatted price (e.g. "$199")
            Text(
                text = product.formattedPrice,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )

            // Display full product description
            Text(
                text = product.description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )

            // Add to Cart button (functionality to be implemented later)
            Button(
                onClick = { /* Cart functionality would go here */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Add to Cart")
            }
        }
    }
}
