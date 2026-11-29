package com.example.booklibrary

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: BookListViewModel = viewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            BookListScreen(
                onBookClick = { id -> navController.navigate("details/$id") },
                viewModel = viewModel
            )
        }

        composable(
            route = "details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("itemId")
            val book = id?.let { state.books.getOrNull(it) }

            if (book != null) {
                DetailScreen(book = book, onBack = { navController.popBackStack() })
            } else {
                Text("Книгу не знайдено")
            }
        }
    }
}