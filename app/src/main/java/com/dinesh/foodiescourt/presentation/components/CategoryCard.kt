package com.dinesh.foodiescourt.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dinesh.foodiescourt.data.model.Category

@Composable
fun CategoryCard(

    category: Category,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier.padding(8.dp)
    ) {

        Column {

            AsyncImage(
                model = category.strCategoryThumb,
                contentDescription = null
            )

            Text(
                text = category.strCategory,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}