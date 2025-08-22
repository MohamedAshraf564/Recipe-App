package com.example.theproject.ui.splash

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.airbnb.lottie.LottieAnimationView
import com.example.theproject.R
import com.example.theproject.ui.auth.AuthViewModel
import com.example.theproject.ui.auth.AuthViewModelFactory
import androidx.navigation.NavOptions
class SplashFragment : Fragment() {

    private val MIN_DELAY_MS = 4000L

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val root = inflater.inflate(R.layout.fragment_splash, container, false)

        val anim = root.findViewById<LottieAnimationView>(R.id.lottieView)
        anim.setAnimation(R.raw.splash_scene)
        anim.playAnimation()

        val factory = AuthViewModelFactory(requireContext())
        val vm = ViewModelProvider(requireActivity(), factory).get(AuthViewModel::class.java)

        Handler(Looper.getMainLooper()).postDelayed({
            val navOptions = NavOptions.Builder()
                .setPopUpTo(R.id.splashFragment, true)
                .build()
            if (vm.isAlreadyLoggedIn()) {
                findNavController().navigate(R.id.action_splash_to_home,null,navOptions)

            } else {
                findNavController().navigate(R.id.action_splash_to_start,null,navOptions)
            }
        }, MIN_DELAY_MS)

        return root
    }
}
