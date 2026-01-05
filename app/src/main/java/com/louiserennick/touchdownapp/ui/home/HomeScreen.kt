package com.louiserennick.touchdownapp.ui.home

// HomeScreen displays the main landing page with featured hero, categories, products grid and brands
// It uses the ShopViewModel to load data from JSON assets and display them in a scrollable layout
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.louiserennick.touchdownapp.data.model.Product
import com.louiserennick.touchdownapp.viewmodel.ShopViewModel
import com.louiserennick.touchdownapp.ui.components.BrandRow
import com.louiserennick.touchdownapp.ui.components.ProductCard
import com.louiserennick.touchdownapp.ui.components.SectionHeader
import com.louiserennick.touchdownapp.utils.getDrawableId

@Composable
fun HomeScreen(
    shopViewModel: ShopViewModel,
    onProductClick: (Product) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp)
    ) {
        // Simple navigation bar / logo
        Text(
            text = "TOUCHDOWN",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(16.dp))

        // Featured hero banner showing the first player image from our player.json
        if (shopViewModel.players.isNotEmpty()) {
            val hero = shopViewModel.players.first()
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                // Load player image using the ImageMapper utility to get the correct drawable resource
                Image(
                    painter = painterResource(id = getDrawableId(hero.image)),
                    contentDescription = "Featured Player",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Categories horizontal scrollable list showing category images and names
        SectionHeader(title = "Categories")
        LazyRow(
            modifier = Modifier.padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(shopViewModel.categories.size) { index ->
                val category = shopViewModel.categories[index]
                // Display each category with its icon and name
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.width(80.dp)
                ) {
                    Image(
                        painter = painterResource(id = getDrawableId(category.image)),
                        contentDescription = category.name,
                        modifier = Modifier.size(60.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = category.name,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Products grid displaying all helmets in a 2-column scrollable grid
        SectionHeader(title = "Helmets")
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(shopViewModel.products.size) { index ->
                val product = shopViewModel.products[index]
                ProductCard(
                    product = product,
                    onClick = { onProductClick(product) }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Brands row (bottom)
        BrandRow(brands = shopViewModel.brands)

        Spacer(Modifier.height(8.dp))
    }
}
