package com.louiserennick.touchdownapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.louiserennick.touchdownapp.ui.detail.ProductDetailScreen
import com.louiserennick.touchdownapp.ui.home.HomeScreen
import com.louiserennick.touchdownapp.viewmodel.ShopViewModel

@Composable
fun TouchdownNavGraph(
    navController: NavHostController,
    shopViewModel: ShopViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                shopViewModel = shopViewModel,
                onProductClick = { product ->
                    shopViewModel.onProductSelected(product)
                    navController.navigate("detail")
                }
            )
        }

        composable("detail") {
            val product = shopViewModel.selectedProduct!!
            ProductDetailScreen(
                product = product,
                onBack = { navController.navigateUp() }
            )
        }
    }
}
