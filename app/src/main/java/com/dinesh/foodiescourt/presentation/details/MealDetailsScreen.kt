package com.dinesh.foodiescourt.presentation.details

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailsScreen(
    navController: NavController,
    mealId: String,
    viewModel: MealDetailsViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.loadMeal(mealId)
    }

    if (viewModel.isLoading) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            CircularProgressIndicator()
        }
    }

    else {

        val meal = viewModel.meal

        Scaffold(

            topBar = {

                TopAppBar(
                    title = {
                        Text(meal?.strMeal ?: "")
                    }
                )
            }
        ) { padding ->

            Column(

                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {

                AsyncImage(
                    model = meal?.strMealThumb,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Instructions",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )

                Text(
                    text = meal?.strInstructions ?: "",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}