package com.dinesh.foodiescourt.presentation.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.dinesh.foodiescourt.data.model.Meal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodCategoryDetailsScreen(
    navController: NavController,
    category: String,
    viewModel: FoodCategoryDetailsViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.loadMeals(category)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(category)
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        if (viewModel.isLoading) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {

            LazyVerticalGrid(

                columns = GridCells.Fixed(2),

                modifier = Modifier
                    .padding(padding)
                    .padding(8.dp)
            ) {

                items(viewModel.meals) { meal ->

                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                            .clickable {

                                navController.navigate(
                                    "details/${meal.idMeal}"
                                )
                            }
                    ) {

                        Column {

                            AsyncImage(
                                model = meal.strMealThumb,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                            )

                            Text(
                                text = meal.strMeal,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}