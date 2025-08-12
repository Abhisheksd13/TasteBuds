package com.example.tastebuds.adapter

import IngredientListAdapter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tastebuds.data.Meal
import com.example.tastebuds.databinding.MenuItemBinding
import com.example.tastebuds.utils.getIngredientsList
import com.example.tastebuds.utils.loadImage

class FoodListAdapter(
    private val onMealClick: (Meal) -> Unit
) : ListAdapter<Meal, FoodListAdapter.FoodListAdapterViewHolder>(DiffCallback) {

    inner class FoodListAdapterViewHolder(private val binding: MenuItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val ingredientAdapter = IngredientListAdapter()

        init {
            binding.ingredientsRecyclerView.layoutManager =
                LinearLayoutManager(binding.root.context, LinearLayoutManager.HORIZONTAL, false)
            binding.ingredientsRecyclerView.adapter = ingredientAdapter
        }

        fun bind(meal: Meal) {
            binding.mealTitle.text = meal.strMeal ?: ""

            val fullText = meal.strInstructions ?: ""
            val words = fullText.split("\\s+".toRegex())
            val isLongText = words.size > 15
            val shortText = if (isLongText) words.take(15).joinToString(" ") + "..." else fullText

            binding.mealDescription.text = shortText

            if (isLongText) {
                binding.viewMore.apply {
                    text = "Read More"
                    visibility = View.VISIBLE
                    setOnClickListener {
                        if (binding.viewMore.text == "Read More") {
                            binding.mealDescription.text = fullText
                            binding.viewMore.text = "Read Less"
                        } else {
                            binding.mealDescription.text = shortText
                            binding.viewMore.text = "Read More"
                        }
                    }
                }
            } else {
                binding.viewMore.visibility = View.GONE
            }

            binding.mealImage.loadImage(meal.strMealThumb)


            val ingredientsList = meal.getIngredientsList()
            ingredientAdapter.submitList(ingredientsList)


            binding.root.setOnClickListener { onMealClick(meal) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodListAdapterViewHolder {
        val binding = MenuItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FoodListAdapterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodListAdapterViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Meal>() {
            override fun areItemsTheSame(oldItem: Meal, newItem: Meal): Boolean {
                return oldItem.idMeal == newItem.idMeal
            }

            override fun areContentsTheSame(oldItem: Meal, newItem: Meal): Boolean {
                return oldItem == newItem
            }
        }
    }
}
