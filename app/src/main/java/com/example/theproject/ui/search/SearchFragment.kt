package com.example.theproject.ui.search

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.theproject.R
import com.example.theproject.Search.Retrofit
import com.example.theproject.Search.TextAdapter
import com.google.android.material.chip.Chip
import kotlinx.coroutines.launch

class SearchFragment : Fragment() {

    private lateinit var chipCategories: Chip
    private lateinit var chipIngredients: Chip
    private lateinit var chipCountries: Chip
    private lateinit var etSearch: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TextAdapter

    private var fullList: List<String> = listOf()
    private var currentType: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        chipCategories = view.findViewById(R.id.btnCategories)
        chipIngredients = view.findViewById(R.id.btnIngredients)
        chipCountries = view.findViewById(R.id.btnCountries)
        etSearch = view.findViewById(R.id.search)
        recyclerView = view.findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = TextAdapter { selected ->
            val bundle = Bundle().apply {
                putString("selectedValue", selected)
                putString("type", currentType)
            }
            findNavController().navigate(R.id.fragment_search_result, bundle)
        }
        recyclerView.adapter = adapter

        chipCategories.setOnClickListener { handleChipClick("category") }
        chipIngredients.setOnClickListener { handleChipClick("ingredient") }
        chipCountries.setOnClickListener { handleChipClick("country") }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterList(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
        fetchCategories()
        return view
    }

    private fun handleChipClick(type: String) {
        if (currentType == type) {

            currentType = ""
            fullList = listOf()
            adapter.submitList(fullList)
            clearChipSelection()
        } else {

            currentType = type
            clearChipSelection()
            when (type) {
                "category" -> {
                    chipCategories.isChecked = true
                    fetchCategories()
                }
                "ingredient" -> {
                    chipIngredients.isChecked = true
                    fetchIngredients()
                }
                "country" -> {
                    chipCountries.isChecked = true
                    fetchCountries()
                }
            }
        }
    }

    private fun clearChipSelection() {
        chipCategories.isChecked = false
        chipIngredients.isChecked = false
        chipCountries.isChecked = false
    }

    private fun fetchCategories() {
        lifecycleScope.launch {
            val response = Retrofit.api.getCategories()
            fullList = response.meals?.mapNotNull { it.strCategory } ?: listOf()
            adapter.submitList(fullList)
        }
    }

    private fun fetchIngredients() {
        lifecycleScope.launch {
            val response = Retrofit.api.getIngredients()
            fullList = response.meals?.mapNotNull { it.strIngredient } ?: listOf()
            adapter.submitList(fullList)
        }
    }

    private fun fetchCountries() {
        lifecycleScope.launch {
            val response = Retrofit.api.getCountries()
            fullList = response.meals?.mapNotNull { it.strArea } ?: listOf()
            adapter.submitList(fullList)
        }
    }

    private fun filterList(query: String) {
        val filtered = fullList.filter { it.contains(query, ignoreCase = true) }
        adapter.submitList(filtered)
    }
}
