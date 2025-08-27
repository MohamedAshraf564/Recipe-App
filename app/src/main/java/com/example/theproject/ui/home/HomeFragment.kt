package com.example.theproject.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.theproject.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var viewModel: HomeViewModel
    private lateinit var homeBinding: FragmentHomeBinding
    private val mealsAdapter by lazy { MealsAdapter(emptyList()) }
    private var randomMealId: String? = null  // store the meal of the day ID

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


        homeBinding.randomMeal.setOnClickListener {
            randomMealId?.let { id ->
                val action = HomeFragmentDirections.actionHomeFragmentToMealDetailsFragment(id)
                findNavController().navigate(action)
            }
        }
    }

    private fun observeUi() {
        viewModel.loadingLiveData.observe(viewLifecycleOwner) {
            Toast.makeText(context, "Loading", Toast.LENGTH_SHORT).show()
        }

        viewModel.successLiveData.observe(viewLifecycleOwner) { response ->
            mealsAdapter.updateList(response.allMeals)


            homeBinding.mealName.text = response.singleRandomMeal?.strMeal
            Glide.with(requireContext())
                .load(response.singleRandomMeal?.strMealThumb)
                .into(homeBinding.mealImage)


            randomMealId = response.singleRandomMeal?.idMeal
        }

        viewModel.errorLiveData.observe(viewLifecycleOwner) {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
        }
    }
}
