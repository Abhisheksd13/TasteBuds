package com.example.tastebuds.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tastebuds.data.MealsResponse
import com.example.tastebuds.repository.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FoodListViewModel @Inject constructor(
    private val repository: Repository
) : ViewModel() {

    private val _meals = MutableLiveData<MealsResponse>()
    val meals: LiveData<MealsResponse> get() = _meals

    fun getRandomMeals() {
        viewModelScope.launch {
            repository.getRandomMeals().collect { response ->
                _meals.postValue(response)
            }
        }
    }
}
