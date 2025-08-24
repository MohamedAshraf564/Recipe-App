package com.example.theproject.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.theproject.R
import com.example.theproject.Search.Meal
import com.example.theproject.Search.MealAdapter
import com.example.theproject.ui.auth.AuthViewModel
import com.example.theproject.ui.auth.AuthViewModelFactory

class HomeFragment : Fragment() {

    private lateinit var viewModel: AuthViewModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
}
