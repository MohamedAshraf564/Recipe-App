package com.example.theproject.ui.search
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.theproject.R
import com.example.theproject.Search.MealAdapter
import com.example.theproject.Search.Retrofit
import com.example.theproject.Search.SearchMeals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SearchFragment : Fragment() {

    private lateinit var recyclerMeals: RecyclerView
    private lateinit var adapter: MealAdapter
    private lateinit var etSearch: EditText
    private lateinit var btnSearch: ImageView
    private lateinit var btnCategory: Button
    private lateinit var btnIngredient: Button
    private lateinit var btnCountry: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        etSearch = view.findViewById(R.id.etSearch)
        btnSearch = view.findViewById(R.id.btnSearch)
        btnCategory = view.findViewById(R.id.btnCategory)
        btnIngredient = view.findViewById(R.id.btnIngredient)
        btnCountry = view.findViewById(R.id.btnCountry)
        recyclerMeals = view.findViewById(R.id.recyclerMeals)

        adapter = MealAdapter(emptyList())
        recyclerMeals.layoutManager = GridLayoutManager(requireContext(), 2)
        recyclerMeals.adapter = adapter

        btnSearch.setOnClickListener {
            val query = etSearch.text.toString()
            if (query.isNotEmpty()) {
                fetchMeals { Retrofit.api.searchMeals(query) }
            }
        }

        btnCategory.setOnClickListener {
            fetchMeals { Retrofit.api.filterByCategory("Seafood") }
        }
        btnIngredient.setOnClickListener {
            fetchMeals { Retrofit.api.filterByIngredient("Chicken") }
        }
        btnCountry.setOnClickListener {
            fetchMeals { Retrofit.api.filterByCountry("Canadian") }
        }

        return view
    }

    private fun fetchMeals(apiCall: suspend () -> SearchMeals) {
        lifecycleScope.launch {
            val result = runCatching {
                withContext(Dispatchers.IO) { apiCall() }
            }

            result.onSuccess { response ->
                response.meals?.let { adapter.updateData(it) }
            }.onFailure {
                Toast.makeText(context, "Fail", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
