package com.louiserennick.touchdownapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.louiserennick.touchdownapp.ui.navigation.TouchdownNavGraph
import com.louiserennick.touchdownapp.ui.theme.TouchdownTheme

// MainActivity is the main entry point for the Touchdown App
// It sets up the navigation and applies the app theme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Apply the Touchdown theme to the entire app
            TouchdownTheme {
                // Create navigation controller to handle screen navigation
                val navController = rememberNavController()
                // Set up the navigation graph with home and detail screens
                TouchdownNavGraph(navController = navController)

                }
            }
        }
    }
