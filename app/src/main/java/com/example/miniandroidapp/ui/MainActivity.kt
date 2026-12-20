package com.example.miniandroidapp.ui

import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.miniandroidapp.R
import com.example.miniandroidapp.databinding.ActivityMainBinding
import com.example.miniandroidapp.ui.bookmark.BookmarkFragment
import com.example.miniandroidapp.ui.home.HomeFragment
import com.example.miniandroidapp.ui.logout.LogoutFragment
import com.example.miniandroidapp.utils.IdleTimerHelper

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.flContainer.setPadding(0, systemBars.top, 0, 0)
            binding.bottomNavigation.setPadding(0, 0, 0, systemBars.bottom)
            insets
        }
        if (savedInstanceState == null) loadFragment(HomeFragment())
        setupBottomNavigation()
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        IdleTimerHelper.resetTimer()
        return super.dispatchTouchEvent(ev)
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    loadFragment(HomeFragment())
                    true
                }

                R.id.navigation_bookmark -> {
                    loadFragment(BookmarkFragment())
                    true
                }

                R.id.navigation_logout -> {
                    loadFragment(LogoutFragment())
                    true
                }

                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.flContainer, fragment)
            .commit()
    }
}