package com.example.theproject.ui.details

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.R

class IngredientsAdapter(
    private var ingredients: List<Ingredientss>
) : RecyclerView.Adapter<IngredientsAdapter.IngredientViewHolder>() {

    class IngredientViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ingredientImage: ImageView = itemView.findViewById(R.id.ingredientImage)
        val ingredientName: TextView = itemView.findViewById(R.id.ingredientName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.ingredients, parent, false)
        return IngredientViewHolder(view)
    }

    override fun onBindViewHolder(holder: IngredientViewHolder, position: Int) {
        val ingredient = ingredients[position]
        holder.ingredientName.text = ingredient.name


        Glide.with(holder.itemView.context)
            .load(ingredient.imageUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .into(holder.ingredientImage)
    }

    override fun getItemCount(): Int = ingredients.size

    fun updateList(newIngredients: List<Ingredientss>) {
        ingredients = newIngredients
        notifyDataSetChanged()
    }
}
