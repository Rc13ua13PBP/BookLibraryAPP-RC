package com.example.booklibrary

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            BookListScreen(
                onBookClick = { id -> navController.navigate("details/$id") }
            )
        }

        composable(
            route = "details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("itemId")
            val book = id?.let { sampleBooks.getOrNull(it) }

            if (book != null) {
                DetailScreen(book = book, onBack = { navController.popBackStack() })
            } else {
                Text("Книгу не знайдено")
            }
        }
    }
}