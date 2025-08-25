package com.example.theproject.ui.favourite

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.R
import com.example.theproject.data.local.entity.FavoriteMeal

class FavouriteAdapter(private var meals: List<FavoriteMeal>) :
    RecyclerView.Adapter<FavouriteAdapter.MealViewHolder>() {

    class MealViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val mealName: TextView = itemView.findViewById(R.id.tvMealName)
        val mealImage: ImageView = itemView.findViewById(R.id.ivMeal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meal, parent, false)
        return MealViewHolder(view)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        val meal = meals[position]
        holder.mealName.text = meal.strMeal
        Glide.with(holder.itemView).load(meal.strMealThumb).into(holder.mealImage)
    }

    override fun getItemCount() = meals.size

    fun updateMeals(newMeals: List<FavoriteMeal>) {
        meals = newMeals
        notifyDataSetChanged()
    }
}
