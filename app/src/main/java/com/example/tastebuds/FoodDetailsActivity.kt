package com.example.tastebuds

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tastebuds.adapter.IngredientAdapter
import com.example.tastebuds.databinding.ActivityFoodDetailsBinding
import com.example.tastebuds.utils.getIngredientsList
import com.example.tastebuds.utils.loadImage
import com.example.tastebuds.viewmodel.FoodListViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FoodDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodDetailsBinding
    private val viewModel: FoodListViewModel by viewModels()
    private lateinit var ingredientAdapter: IngredientAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        handleClickEvents()
        setupObservers()

        viewModel.getRandomMeals()
    }

    private fun setupRecyclerView() {
        ingredientAdapter = IngredientAdapter()
        binding.ingredientsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@FoodDetailsActivity)
            adapter = ingredientAdapter
        }
    }

    private fun setupObservers() {
        viewModel.meals.observe(this) { mealsResponse ->
            mealsResponse?.meals?.firstOrNull()?.let { meal ->
                with(binding) {
                    foodTitle.text = meal.strMeal
                    foodDescription.text = meal.strInstructions
                    foodImage.loadImage(meal.strMealThumb)

                    btnYoutube.setOnClickListener {
                        meal.strYoutube?.takeIf { it.isNotEmpty() }?.let { url ->
                            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    }
                }
                ingredientAdapter.submitList(meal.getIngredientsList())
            }
        }
    }

    private fun handleClickEvents() {
        binding.btnClose.setOnClickListener { finish() }
    }
}
