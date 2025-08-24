package com.example.theproject.ui.auth
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.theproject.R

class LoginFragment : Fragment() {

    private lateinit var viewModel: AuthViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val root = inflater.inflate(R.layout.fragment_login, container, false)

        val emailInput = root.findViewById<EditText>(R.id.inputEmail)
        val passwordInput = root.findViewById<EditText>(R.id.inputPassword)
        val submitBtn = root.findViewById<Button>(R.id.btnSubmitLogin)
        val txtbtn = root.findViewById<TextView>(R.id.btnGoRegister)
        val factory = AuthViewModelFactory(requireContext())
        viewModel = ViewModelProvider(requireActivity(), factory).get(AuthViewModel::class.java)

        submitBtn.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Email & password required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Invalid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.login(email, password)
        }
        txtbtn.setOnClickListener {
            findNavController().navigate(R.id.registerFragment)
        }
        viewModel.loginResult.observe(viewLifecycleOwner, Observer { result ->
            result?.onSuccess {
                val navOptions = NavOptions.Builder()
                    .setPopUpTo(R.id.loginFragment, true)
                    .build()
                Toast.makeText(requireContext(), "Welcome ${it.username}", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_login_to_home,null, navOptions )
            }?.onFailure {
                Toast.makeText(requireContext(), it.message ?: "Login failed", Toast.LENGTH_SHORT).show()
            }
        })

        return root
    }
}