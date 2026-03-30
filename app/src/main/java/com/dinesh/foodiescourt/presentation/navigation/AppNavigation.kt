package com.dinesh.foodiescourt.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.dinesh.foodiescourt.presentation.category.FoodCategoriesScreen
import com.dinesh.foodiescourt.presentation.category.FoodCategoryDetailsScreen
import com.dinesh.foodiescourt.presentation.details.MealDetailsScreen
import com.dinesh.foodiescourt.presentation.splash.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {

            SplashScreen(navController)
        }

        composable("categories") {

            FoodCategoriesScreen(navController)
        }

        composable("meals/{category}") {

            val category = it.arguments?.getString("category") ?: ""

            FoodCategoryDetailsScreen(navController, category)
        }

        composable("details/{mealId}") {

            val id = it.arguments?.getString("mealId") ?: ""

            MealDetailsScreen(navController, id)
        }
    }
}