package com.dinesh.foodiescourt.data.repository

import com.dinesh.foodiescourt.data.remote.FoodMenuApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FoodRepository @Inject constructor(
    private val api: FoodMenuApi
) {

    suspend fun getCategories() =
        api.getFoodCategories().categories

    suspend fun getMeals(category: String) =
        api.getMealsByCategory(category).meals

    suspend fun getMealDetails(id: String) =
        api.getMealDetails(id).meals.first()
}