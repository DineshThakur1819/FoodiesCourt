package com.dinesh.foodiescourt.presentation.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dinesh.foodiescourt.data.model.Category
import com.dinesh.foodiescourt.data.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import javax.inject.Inject

@HiltViewModel
class FoodCategoriesViewModel @Inject constructor(
    private val repository: FoodRepository
) : ViewModel() {

    var categories by mutableStateOf<List<Category>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        loadCategories()
    }

    private fun loadCategories() {

        viewModelScope.launch {

            try {
                categories = repository.getCategories()
            } catch (e: Exception) {
                e.printStackTrace()
            }

            isLoading = false
        }
    }
    fun reload() {
        isLoading = true
        loadCategories()
    }
}