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
        val factory = AuthViewModelFactory(requireContext())
        viewModel = ViewModelProvider(requireActivity(), factory).get(AuthViewModel::class.java)

        submitBtn.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            var hasError = false

            // Username
            if (username.isEmpty()) {
                usernameInput.error = "Username is required"
                hasError = true
            } else if (username.length < 3) {
                usernameInput.error = "Username must be at least 3 characters"
                hasError = true
            } else if (username.length > 20) {
                usernameInput.error = "Username must not exceed 20 characters"
                hasError = true
            }

            if (email.isEmpty()) {
                emailInput.error = "Email is required"
                hasError = true
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailInput.error = "Invalid email address"
                hasError = true
            } else {
                emailInput.error = null
            }
            if (password.isEmpty()) {
                passwordInput.error = "Password is required"
                hasError = true
            } else if (password.length < 8) {
                passwordInput.error = "Password must be at least 8 characters"
                hasError = true
            } else if (!password.any { it.isUpperCase() }) {
                passwordInput.error = "Must contain at least one uppercase letter"
                hasError = true
            } else if (!password.any { it.isLowerCase() }) {
                passwordInput.error = "Must contain at least one lowercase letter"
                hasError = true
            } else if (!password.any { it.isDigit() }) {
                passwordInput.error = "Must contain at least one digit"
                hasError = true
            } else if (!password.any { "!@#\$%^&*()-_=+[]{}|;:'\",.<>?/`~".contains(it) }) {
                passwordInput.error = "Must contain at least one special character"
                hasError = true
            }

            if (!hasError) {
                viewModel.register(username, email, password)
            }
        }

        viewModel.registerResult.observe(viewLifecycleOwner, Observer { result ->
            result?.onSuccess {
                val navOptions = NavOptions.Builder()
                    .setPopUpTo(R.id.loginFragment, true)
                    .build()
                Toast.makeText(requireContext(), "Registered and logged in", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_register_to_home,null, navOptions)
            }?.onFailure {
                Toast.makeText(requireContext(), it.message ?: "Register failed", Toast.LENGTH_SHORT).show()
            }
        })

        return root
    }
}
