package com.example.theproject.ui.favourite

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.R
import com.example.theproject.data.local.entity.FavoriteMeal

class FavouriteAdapter(
    private var meals: List<FavoriteMeal>,
    private val onRemoveClick: (FavoriteMeal) -> Unit,
    private val onMealClick: (FavoriteMeal) -> Unit
) : RecyclerView.Adapter<FavouriteAdapter.FavViewHolder>() {

    inner class FavViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val mealImage: ImageView = itemView.findViewById(R.id.mealImage)
        val mealName: TextView = itemView.findViewById(R.id.mealName)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.favourite_item, parent, false)
        return FavViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavViewHolder, position: Int) {
        val meal = meals[position]
        holder.mealName.text = meal.strMeal
        Glide.with(holder.itemView.context).load(meal.strMealThumb).into(holder.mealImage)

        holder.btnRemove.setOnClickListener {
            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Delete Meal")
                .setMessage("Are you sure you want to delete this meal?")
                .setPositiveButton("Yes") { _, _ ->
                    onRemoveClick(meal)
                }
                .setNegativeButton("No", null)
                .show()
        }

        holder.itemView.setOnClickListener {
            onMealClick(meal)
        }
    }

    override fun getItemCount(): Int = meals.size

    fun updateMeals(newMeals: List<FavoriteMeal>) {
        meals = newMeals
        notifyDataSetChanged()
    }
}
