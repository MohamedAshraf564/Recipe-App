package com.example.theproject.ui.search

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsetsAnimation
import android.widget.EditText
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.theproject.R
import com.example.theproject.Search.Meal
import com.example.theproject.Search.MealAdapter
import com.example.theproject.Search.Retrofit
import com.example.theproject.Search.SearchMeals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Response

class SearchFragment : Fragment() {

    private lateinit var etSearch: EditText
    private lateinit var rvSearchResults: RecyclerView
    private lateinit var mealAdapter: MealAdapter
    private val mealsList = mutableListOf<Meal>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_search, container, false)
        etSearch = view.findViewById(R.id.etSearch)
        rvSearchResults = view.findViewById(R.id.rvSearchResults)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSearch()
    }

    private fun setupRecyclerView() {
        mealAdapter = MealAdapter(mealsList) { meal ->
            val bundle = Bundle()
            bundle.putString("mealId", meal.idMeal)
            findNavController().navigate(R.id.action_searchFragment_to_recipeDetailFragment, bundle)
        }
        rvSearchResults.layoutManager = LinearLayoutManager(requireContext())
        rvSearchResults.adapter = mealAdapter
    }

    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                if (query.isNotEmpty()) searchMeals(query)
            }
        })
    }

    private fun searchMeals(query: String) {
        viewLifecycleOwner.lifecycleScope.launch (Dispatchers.IO){
            runCatching {
                Retrofit.api.searchMeals(query)
            }.onSuccess { response ->
                if (response.isSuccessful) {
                    val searchMeals = response.body()
                    mealsList.clear()
                    searchMeals?.meals?.let { mealsList.addAll(it) }
                    mealAdapter.notifyDataSetChanged()
                } else {
                    Log.e("SearchFragment", "API error: ${response.code()}")
                }
            }.onFailure { e ->
                Log.e("SearchFragment", "Network error: ${e.message}")

            }}
    }
}