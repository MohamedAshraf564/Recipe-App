package com.example.theproject

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.ViewCompat
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.theproject.util.NetworkMonitor
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        NetworkMonitor.startMonitoring(this)
        val navController = findNavController(R.id.nav_host_fragment)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        NetworkMonitor.isConnected.observe(this) { connected ->
            if (!connected) {

                if (navController.currentDestination?.id != R.id.NoInternetFragment) {
                    navController.navigate(R.id.NoInternetFragment)
                }
            } else {
                if (navController.currentDestination?.id == R.id.NoInternetFragment) {
                    navController.popBackStack()
                }
            }
        }
        bottomNav.setupWithNavController(navController)
        bottomNav.setOnItemSelectedListener { item ->
            val currentDestination = navController.currentDestination?.id

            when (item.itemId) {
                R.id.homeFragment -> {
                    if (currentDestination != R.id.homeFragment) {
                        navController.popBackStack(R.id.homeFragment, false)
                    }
                    true
                }
                R.id.searchFragment -> {
                    if (currentDestination != R.id.searchFragment) {
                        navController.popBackStack(R.id.homeFragment, false)
                        navController.navigate(R.id.searchFragment)
                    }
                    true
                }
                R.id.favoritesFragment -> {
                    if (currentDestination != R.id.favoritesFragment) {
                        navController.popBackStack(R.id.homeFragment, false)
                        navController.navigate(R.id.favoritesFragment)
                    }
                    true
                }
                R.id.profileFragment -> {
                    if (currentDestination != R.id.profileFragment) {
                        navController.popBackStack(R.id.homeFragment, false)
                        navController.navigate(R.id.profileFragment)
                    }
                    true
                }
                else -> false
            }
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.splashFragment,
                R.id.loginFragment,
                R.id.registerFragment,
                 R.id.NoInternetFragment -> {
                    bottomNav.visibility = BottomNavigationView.GONE
                    toolbar.visibility = MaterialToolbar.GONE
                }
                else -> {
                    bottomNav.visibility = BottomNavigationView.VISIBLE
                    toolbar.visibility = MaterialToolbar.VISIBLE
                    toolbar.title = destination.label // show fragment name
                }
            }
        }
    }
}
