package com.dinesh.foodiescourt.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dinesh.foodiescourt.data.model.MealDetails
import com.dinesh.foodiescourt.data.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import javax.inject.Inject

@HiltViewModel
class MealDetailsViewModel @Inject constructor(
    private val repository: FoodRepository
) : ViewModel() {

    var meal by mutableStateOf<MealDetails?>(null)
        private set

    var isLoading by mutableStateOf(true)
        private set

    fun loadMeal(id: String) {

        viewModelScope.launch {

            try {
                meal = repository.getMealDetails(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }

            isLoading = false
        }
    }
}