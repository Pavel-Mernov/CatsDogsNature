package com.example.catsdogsnature

import android.graphics.drawable.Animatable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.catsdogsnature.databinding.ActivityDogsBinding

class DogsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDogsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDogsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        startDogAnimation()
    }

    private fun startDogAnimation() {
        val drawable = binding.dogAnimated.drawable
        if (drawable is Animatable) {
            drawable.start()
        }
    }
}