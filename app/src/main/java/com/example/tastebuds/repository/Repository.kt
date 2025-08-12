package com.example.tastebuds.repository


import com.example.tastebuds.data.ApiService
import com.example.tastebuds.data.MealsResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class Repository @Inject constructor(
    private val api: ApiService
) {
    fun getRandomMeals(): Flow<MealsResponse> = flow {
        emit(api.getRandomMeals())
    }
}
