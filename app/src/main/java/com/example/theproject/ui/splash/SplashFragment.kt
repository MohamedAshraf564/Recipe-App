package com.example.theproject.ui.splash

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.airbnb.lottie.LottieAnimationView
import com.example.theproject.R

class SplashFragment : Fragment() {

    private val MIN_DELAY_MS = 4000L

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val root = inflater.inflate(R.layout.fragment_splash, container, false)

        val anim = root.findViewById<LottieAnimationView>(R.id.lottieView)
        anim.setAnimation(R.raw.splash_scene)
        anim.playAnimation()

        Handler(Looper.getMainLooper()).postDelayed({
            val navOptions = NavOptions.Builder()
                .setPopUpTo(R.id.splashFragment, true) // remove splash from back stack
                .build()

            // ALWAYS navigate to login
            findNavController().navigate(
                R.id.action_splash_to_login,
                null,
                navOptions
            )
        }, MIN_DELAY_MS)

        return root
    }
}
