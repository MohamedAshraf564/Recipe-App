package com.example.theproject.ui.auth

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.theproject.R

class RegisterFragment : Fragment() {

    private lateinit var viewModel: AuthViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val root = inflater.inflate(R.layout.fragment_register, container, false)

        // UI refs
        val usernameInput = root.findViewById<EditText>(R.id.inputUsername)
        val emailInput = root.findViewById<EditText>(R.id.inputEmail)
        val passwordInput = root.findViewById<EditText>(R.id.inputPassword)
        val submitBtn = root.findViewById<Button>(R.id.btnSubmitRegister)

        // ViewModel
        val factory = AuthViewModelFactory(requireContext())
        viewModel = ViewModelProvider(requireActivity(), factory).get(AuthViewModel::class.java)

        submitBtn.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Invalid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (password.length < 6) {
                Toast.makeText(requireContext(), "Password must be >= 6 chars", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.register(username, email, password)
        }

        viewModel.registerResult.observe(viewLifecycleOwner, Observer { result ->
            result.onSuccess {
                val navOptions = NavOptions.Builder()
                    .setPopUpTo(R.id.startFragment, true)
                    .build()
                Toast.makeText(requireContext(), "Registered and logged in", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_register_to_home,null, navOptions)
            }.onFailure {
                Toast.makeText(requireContext(), it.message ?: "Register failed", Toast.LENGTH_SHORT).show()
            }
        })

        return root
    }
}
