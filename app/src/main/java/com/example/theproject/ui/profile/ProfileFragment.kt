package com.example.theproject.ui.Profile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.theproject.R
import com.example.theproject.ui.auth.AuthViewModel
import com.example.theproject.ui.auth.AuthViewModelFactory
import com.example.theproject.ui.auth.LoginFragment

class ProfileFragment : Fragment() {

    private lateinit var closeButton: ImageView
    private lateinit var btnFavorite: Button
    private lateinit var btnLogout: Button
    private lateinit var vm:AuthViewModel
    private lateinit var username : TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val factory = AuthViewModelFactory(requireContext())
        vm = ViewModelProvider(requireActivity(),factory).get(AuthViewModel::class.java)
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        closeButton = view.findViewById(R.id.ivBack)
        btnFavorite = view.findViewById(R.id.btFavorite)
        btnLogout = view.findViewById(R.id.btnLogout)
        username = view.findViewById(R.id.textView3)


        val userName = vm.currentUsername()
        username.text = "Hello $userName"

        closeButton.setOnClickListener {
            findNavController().popBackStack()
        }

        btnFavorite.setOnClickListener {
            val out = NavOptions.Builder().setPopUpTo(R.id.profileFragment,true).build()
            findNavController().navigate(R.id.favoritesFragment,null,out)

        }
        btnLogout.setOnClickListener{

            vm.logout()
            val out = NavOptions.Builder().setPopUpTo(R.id.homeFragment,true).build()
            findNavController().navigate(R.id.loginFragment,null,out)
        }


            return view
        }

}


