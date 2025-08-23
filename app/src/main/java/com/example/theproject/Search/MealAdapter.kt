package com.example.theproject.Search

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.R

class MealAdapter(
    private val recipes: MutableList<Meal>,
    private val onItemClick: (Meal) -> Unit
) : RecyclerView.Adapter<MealAdapter.MealViewHolder>() {

    inner class MealViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgMeal: ImageView = itemView.findViewById(R.id.ivMeal)
        val tvMealName: TextView = itemView.findViewById(R.id.tvMealName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_meal, parent, false)
        return MealViewHolder(view)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        val meal = recipes[position]
        holder.tvMealName.text = meal.strMeal
        Glide.with(holder.itemView.context).load(meal.strMealThumb).into(holder.imgMeal)

        holder.itemView.setOnClickListener {
            onItemClick(meal)
        }
    }
    override fun getItemCount(): Int = recipes.size
    fun updateData(newMeals: List<Meal>) {
        recipes.clear()
        recipes.addAll(newMeals)
        notifyDataSetChanged()
    }

}
