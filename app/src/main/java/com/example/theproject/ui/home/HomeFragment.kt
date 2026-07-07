package com.example.theproject.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import com.bumptech.glide.Glide


import com.example.theproject.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var viewModel: HomeViewModel
    private lateinit var homeBinding: FragmentHomeBinding
    private val mealsAdapter by lazy {
        MealsAdapter(emptyList()) { meal ->

            meal?.idMeal?.let { mealId ->
                val action = HomeFragmentDirections.actionHomeFragmentToMealDetailsFragment(mealId)
                requireView().findNavController().navigate(action)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeBinding = FragmentHomeBinding.inflate(inflater, container, false)
        return homeBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        homeBinding.mealsRecyclerView.adapter = mealsAdapter
        observeUi()
    }

    private fun observeUi() {
        viewModel.loadingLiveData.observe(viewLifecycleOwner) {
            Toast.makeText(context, "Loading", Toast.LENGTH_SHORT).show()
        }

        viewModel.successLiveData.observe(viewLifecycleOwner) {
            mealsAdapter.updateList(it.allMeals)
            homeBinding.mealName.text = it.singleRandomMeal?.strMeal
            homeBinding.mealArea.text = it?.singleRandomMeal?.strArea?.takeIf { it -> it.isNotBlank() }?.let { "Country: $it" } ?: "Empty"
            homeBinding.mealCategory.text = it?.singleRandomMeal?.strCategory?.takeIf { it -> it.isNotBlank() }?.let { "Category: $it" } ?: "Empty"
            Glide.with(requireContext()).load(it.singleRandomMeal?.strMealThumb)
                .into(homeBinding.mealImage)

        }
        viewModel.errorLiveData.observe(viewLifecycleOwner){
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }
}