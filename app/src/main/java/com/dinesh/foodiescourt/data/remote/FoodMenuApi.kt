package com.dinesh.foodiescourt.data.remote

import javax.inject.Inject
import javax.inject.Singleton
import com.dinesh.foodiescourt.data.model.*

@Singleton
class FoodMenuApi @Inject constructor(
    private val service: Service
) {

    suspend fun getFoodCategories(): FoodCategoriesResponse =
        service.getFoodCategories()

    suspend fun getMealsByCategory(category: String): MealsResponse =
        service.getMealsByCategory(category)

    suspend fun getMealDetails(mealId: String): MealDetailsResponse =
        service.getMealDetails(mealId)

    companion object {

        const val API_URL =
            "https://www.themealdb.com/api/json/v1/1/"
    }
}