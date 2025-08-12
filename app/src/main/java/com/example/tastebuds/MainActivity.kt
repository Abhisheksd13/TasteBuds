package com.example.tastebuds

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Window
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tastebuds.adapter.FoodListAdapter
import com.example.tastebuds.databinding.ActivityMainBinding
import com.example.tastebuds.viewmodel.FoodListViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var foodListAdapter: FoodListAdapter

    private val viewModel: FoodListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        requestWindowFeature(Window.FEATURE_NO_TITLE)

        super.onCreate(savedInstanceState)

        val splashScreen = installSplashScreen()
        setTheme(R.style.Theme_TasteBuds)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeViewModel()



        viewModel.getRandomMeals()
    }

    private fun setupRecyclerView() {
        foodListAdapter = FoodListAdapter { meal ->
            val intent = Intent(this, FoodDetailsActivity::class.java).apply {
                putExtra("mealName", meal.strMeal)
            }
            startActivity(intent)
        }

        binding.foodRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = foodListAdapter
        }
    }


    private fun observeViewModel() {
        viewModel.meals.observe(this) { mealsResponse ->
            mealsResponse?.let {
                foodListAdapter.submitList(it.meals)
            }
        }
    }
}
