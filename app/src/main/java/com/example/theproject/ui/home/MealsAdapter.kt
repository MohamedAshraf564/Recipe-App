package com.example.theproject.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.data.model.MealsItem
import com.example.theproject.databinding.ItemMealBinding

class MealsAdapter(
    private var mealsList: List<MealsItem?>?,
    private val onItemClick: (MealsItem) -> Unit
) : RecyclerView.Adapter<MealsAdapter.MealsViewHolder>() {

    class MealsViewHolder(val binding: ItemMealBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealsViewHolder {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MealsViewHolder(binding)
    }

    override fun getItemCount(): Int = mealsList?.size ?: 0

    override fun onBindViewHolder(holder: MealsViewHolder, position: Int) {
        val meal = mealsList?.get(position) ?: return

        Glide.with(holder.binding.mealImage.context)
            .load(meal.strMealThumb)
            .into(holder.binding.mealImage)

        holder.binding.mealName.text = meal.strMeal
        holder.binding.mealArea.text =
            meal.strArea?.takeIf { it.isNotBlank() }?.let { "Country: $it" } ?: "Empty"
        holder.binding.mealCategory.text =
            meal.strCategory?.takeIf { it.isNotBlank() }?.let { "Category: $it" } ?: "Empty"


        holder.itemView.setOnClickListener {
            onItemClick(meal)
        }
    }

    fun updateList(list: List<MealsItem?>?) {
        mealsList = list
        notifyDataSetChanged()
    }
}
