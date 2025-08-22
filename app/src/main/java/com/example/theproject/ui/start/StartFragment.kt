package com.example.theproject.ui.start

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.theproject.R

class StartFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val root = inflater.inflate(R.layout.fragment_start, container, false)

        val loginBtn = root.findViewById<Button>(R.id.btnLogin)
        val registerBtn = root.findViewById<Button>(R.id.btnRegister)

        loginBtn.setOnClickListener { findNavController().navigate(R.id.action_start_to_login) }
        registerBtn.setOnClickListener { findNavController().navigate(R.id.action_start_to_register) }

        return root
    }
}
