package com.louiserennick.touchdownapp

import androidx.compose.runtime.Composable
// need to import the viewmodel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.louiserennick.touchdownapp.ui.detail.ProductDetailScreen
import com.louiserennick.touchdownapp.ui.home.HomeScreen
import com.louiserennick.touchdownapp.ui.theme.TouchdownTheme
import com.louiserennick.touchdownapp.viewmodel.ShopViewModel


@Composable
fun TouchdownApp() {
    val shopViewModel: ShopViewModel = viewModel()

    if (shopViewModel.showingProduct && shopViewModel.selectedProduct != null) {
        ProductDetailScreen(
            product = shopViewModel.selectedProduct!!,
            onBack = { shopViewModel.closeProductDetails() }
        )
    } else {
        HomeScreen(
            shopViewModel = shopViewModel,
            onProductClick = { product ->
                shopViewModel.onProductSelected(product)
            }
        )
    }
}
