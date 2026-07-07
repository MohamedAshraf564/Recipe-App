package com.example.theproject.ui.search
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.theproject.R
import com.example.theproject.data.model.MealsItem
import com.example.theproject.Search.Retrofit
import com.example.theproject.ui.home.MealsAdapter
import kotlinx.coroutines.launch

class SearchResultFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MealsAdapter
    private lateinit var etSearch: EditText
    private lateinit var progressBar: ProgressBar

    private var fullList: List<MealsItem> = listOf()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_search_result, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewMeals)
        etSearch = view.findViewById(R.id.etSearchResults)
        progressBar = view.findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = MealsAdapter(emptyList()) { meal ->
            meal?.idMeal?.let { mealId ->
                val action = SearchResultFragmentDirections
                    .actionSearchResultFragmentToMealDetailsFragment(mealId)
                view?.findNavController()?.navigate(action)
            }
        }


        recyclerView.adapter = adapter

        val selected = arguments?.getString("selectedValue") ?: ""
        val type = arguments?.getString("type") ?: ""

        loadMeals(selected, type)


        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterResults(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        return view
    }

    private fun loadMeals(selected: String, type: String) {
        progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            val mealsResponse = when (type) {
                "category" -> Retrofit.api.getMealsByCategory(selected)
                "ingredient" -> Retrofit.api.getMealsByIngredient(selected)
                "country" -> Retrofit.api.getMealsByCountry(selected)
                else -> null
            }

            val mealsList = mutableListOf<MealsItem>()

            mealsResponse?.meals?.forEach { shortMeal ->
                val detailsResponse = Retrofit.api.getMealById(shortMeal.idMeal)
                val fullMeal = detailsResponse.meals?.firstOrNull()
                if (fullMeal != null) {
                    mealsList.add(
                        MealsItem(
                            idMeal = fullMeal.idMeal,
                            strMeal = fullMeal.strMeal,
                            strMealThumb = fullMeal.strMealThumb,
                            strCategory = fullMeal.strCategory,
                            strArea = fullMeal.strArea
                        )
                    )
                }
            }

            fullList = mealsList
            adapter.updateList(fullList)
            progressBar.visibility = View.GONE
        }
    }

    private fun filterResults(query: String) {
        val filtered = fullList.filter { it.strMeal?.contains(query, ignoreCase = true) == true }
        adapter.updateList(filtered)
    }
}
