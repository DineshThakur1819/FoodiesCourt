package com.dinesh.foodiescourt.presentation.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dinesh.foodiescourt.data.model.Meal
import com.dinesh.foodiescourt.data.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import javax.inject.Inject

@HiltViewModel
class FoodCategoryDetailsViewModel @Inject constructor(
    private val repository: FoodRepository
) : ViewModel() {

    var meals by mutableStateOf<List<Meal>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    fun loadMeals(category: String) {

        viewModelScope.launch {

            try {
                meals = repository.getMeals(category)
            } catch (e: Exception) {
                e.printStackTrace()
            }

            isLoading = false
        }
    }
}