package com.example.tastebuds.data

import retrofit2.http.GET

interface ApiService {
    @GET("randomselection.php")
    suspend fun getRandomMeals(): MealsResponse
}
