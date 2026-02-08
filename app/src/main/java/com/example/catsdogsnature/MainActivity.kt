package com.example.catsdogsnature

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.catsdogsnature.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            showFragment(FishFragment())
        }
        setupNavigation()
    }

    private fun setupNavigation() {
        binding.navCats.setOnClickListener { showFragment(CatsFragment()) }
        binding.navDogs.setOnClickListener { showFragment(DogsFragment()) }
        binding.navFish.setOnClickListener { showFragment(FishFragment()) }
    }

    private fun showFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.commit {
            replace(binding.fragmentContainer.id, fragment)
        }
    }
}
