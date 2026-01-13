package com.example.loyaltyvault

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.loyaltyvault.ui.AddCardScreen
import com.example.loyaltyvault.ui.CategoryDetailScreen
import com.example.loyaltyvault.ui.HomeScreen
import com.example.loyaltyvault.ui.LoyaltyViewModel
import com.example.loyaltyvault.ui.theme.LoyaltyVaultTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoyaltyVaultTheme {
                val navController = rememberNavController()
                val viewModel: LoyaltyViewModel = hiltViewModel()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(navController, viewModel)
                    }
                    composable("add_card") {
                        AddCardScreen(navController, viewModel)
                    }
                    composable("category/{categoryId}/{categoryName}") { backStackEntry ->
                        val categoryId = backStackEntry.arguments?.getString("categoryId") ?: return@composable
                        val categoryName = backStackEntry.arguments?.getString("categoryName") ?: "Category"
                        CategoryDetailScreen(navController, viewModel, categoryId, categoryName)
                    }
                    composable("card_detail/{cardId}") { backStackEntry ->
                        val cardId = backStackEntry.arguments?.getString("cardId") ?: return@composable
                        com.example.loyaltyvault.ui.CardDetailScreen(navController, viewModel, cardId)
                    }
                }
            }
        }
    }
}
