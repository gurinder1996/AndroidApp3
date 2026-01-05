package com.louiserennick.touchdownapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.louiserennick.touchdownapp.data.model.Brand
import com.louiserennick.touchdownapp.utils.getDrawableId

@Composable
fun BrandRow(brands: List<Brand>) {
    Column {
        SectionHeader(title = "Brands")

        LazyRow(
            modifier = Modifier.padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            items(brands) { brand ->

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // ⭐ FIXED: image now loads correctly
                    Image(
                        painter = painterResource(id = getDrawableId(brand.image)),
                        contentDescription = "Brand ${brand.id}",
                        modifier = Modifier.size(72.dp)
                    )

                    // ⭐ FIXED: force text color so it's visible
                    Text(
                        text = "Brand #${brand.id}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Black     // Prevent invisible text
                    )
                }
            }
        }
    }
}
