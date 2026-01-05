package com.louiserennick.touchdownapp.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.louiserennick.touchdownapp.data.local.LocalDataSource
import com.louiserennick.touchdownapp.data.model.*

// ShopViewModel manages all the app data loaded from JSON assets
// It uses mutableStateOf so that Compose UI automatically updates when data changes
// This follows the MVVM pattern where ViewModel holds data separate from UI
class ShopViewModel(application: Application) : AndroidViewModel(application) {

    // Create instance of LocalDataSource to load JSON data from assets folder
    private val localData = LocalDataSource(application)

    // State for players list loaded from player.json
    var players by mutableStateOf<List<Player>>(emptyList())
        private set

    // State for categories list loaded from category.json
    var categories by mutableStateOf<List<Category>>(emptyList())
        private set

    // State for products list loaded from product.json
    var products by mutableStateOf<List<Product>>(emptyList())
        private set

    // State for brands list loaded from brand.json
    var brands by mutableStateOf<List<Brand>>(emptyList())
        private set

    // Holds the currently selected product for the detail screen
    var selectedProduct by mutableStateOf<Product?>(null)
        private set

    // Tracks whether we're showing the product detail screen
    var showingProduct by mutableStateOf(false)
        private set

    init {
        // Load all data when ViewModel is created
        loadData()
    }

    // Loads all JSON data from assets using LocalDataSource
    private fun loadData() {
        players = localData.players
        categories = localData.categories
        products = localData.products
        brands = localData.brands
        // Set first product as default selected product
        if (products.isNotEmpty()) {
            selectedProduct = products.first()
        }
    }

    // Called when user clicks on a product card
    // Sets the selected product and marks detail screen as visible
    fun onProductSelected(product: Product) {
        selectedProduct = product
        showingProduct = true
    }

    // Called when user clicks Back on detail screen
    fun closeProductDetails() {
        showingProduct = false
    }
}