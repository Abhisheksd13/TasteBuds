package com.example.tastebuds.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tastebuds.data.Ingredient
import com.example.tastebuds.databinding.IngredientsLayoutBinding

class IngredientAdapter :
    ListAdapter<Ingredient, IngredientAdapter.IngredientItemViewHolder>(DiffCallback) {

    inner class IngredientItemViewHolder(
        private val binding: IngredientsLayoutBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(ingredient: Ingredient) {
            binding.itemName.text = ingredient.name
            binding.itemQuantity.text = ingredient.measure ?: ""
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientItemViewHolder {
        val binding = IngredientsLayoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return IngredientItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IngredientItemViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Ingredient>() {
            override fun areItemsTheSame(oldItem: Ingredient, newItem: Ingredient): Boolean {
                return oldItem.name == newItem.name &&
                        oldItem.measure == newItem.measure
            }

            override fun areContentsTheSame(oldItem: Ingredient, newItem: Ingredient): Boolean {
                return oldItem == newItem
            }
        }
    }
}
