package com.dinesh.foodiescourt.data.remote

import com.dinesh.foodiescourt.data.model.*
import retrofit2.http.GET
import retrofit2.http.Query

interface Service {

    @GET("categories.php")
    suspend fun getFoodCategories(): FoodCategoriesResponse

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealsResponse

    @GET("lookup.php")
    suspend fun getMealDetails(
        @Query("i") mealId: String
    ): MealDetailsResponse
}