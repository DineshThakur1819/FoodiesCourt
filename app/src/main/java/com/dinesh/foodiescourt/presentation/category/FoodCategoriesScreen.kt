package com.dinesh.foodiescourt.presentation.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.dinesh.foodiescourt.data.model.Category

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun FoodCategoriesScreen(
    navController: NavController,
    viewModel: FoodCategoriesViewModel = hiltViewModel()
) {

    val pullRefreshState = rememberPullRefreshState(
        refreshing = viewModel.isLoading,
        onRefresh = { viewModel.reload() }
    )

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(
                title = {
                    Text("FoodiesCourt")
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .pullRefresh(pullRefreshState)
        ) {

            if (viewModel.isLoading) {

                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else {

                LazyVerticalGrid(

                    columns = GridCells.Fixed(2),

                    contentPadding = PaddingValues(8.dp)
                ) {

                    items(viewModel.categories) { category ->

                        CategoryCard(category) {

                            navController.navigate(
                                "meals/${category.strCategory}"
                            )
                        }
                    }
                }
            }

            PullRefreshIndicator(
                viewModel.isLoading,
                pullRefreshState,
                Modifier.align(Alignment.TopCenter)
            )
        }
    }
}

@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit
) {

    ElevatedCard(

        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onClick() },

        elevation = CardDefaults.elevatedCardElevation(6.dp)
    ) {

        Column {

            AsyncImage(

                model = category.strCategoryThumb,
                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            )

            Text(
                text = category.strCategory,
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}