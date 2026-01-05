package com.louiserennick.touchdownapp.data.local

import android.content.Context
import com.louiserennick.touchdownapp.data.model.Brand
import com.louiserennick.touchdownapp.data.model.Category
import com.louiserennick.touchdownapp.data.model.Player
import com.louiserennick.touchdownapp.data.model.Product

// LocalDataSource class loads all JSON data from the assets folder
// It uses lazy loading so data is only loaded when first accessed
// This class is the data layer in our MVVM architecture
class LocalDataSource(private val context: Context) {
    // Load players list from player.json in assets folder using lazy initialization
    val players: List<Player> by lazy {
        // Bring in the JsonUtil to load the list from the assets
        JsonUtils.loadListFromAsset(context, "player.json")
    }

    // Load categories list from category.json in assets folder
    val categories: List<Category> by lazy {
        JsonUtils.loadListFromAsset(context, "category.json")
    }

    // Load products list from product.json in assets folder
    val products: List<Product> by lazy {
        JsonUtils.loadListFromAsset(context, "product.json")
    }

    // Load brands list from brand.json in assets folder
    val brands: List<Brand> by lazy {
        JsonUtils.loadListFromAsset(context, "brand.json")
    }

    // Returns the first product as a sample (used for testing)
    val sampleProducts: Product
        get() = products.first()



}