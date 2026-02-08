package com.example.catsdogsnature

import android.graphics.drawable.Animatable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.catsdogsnature.databinding.ActivityCatsBinding

class CatsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCatsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        startCatAnimation()
    }

    private fun startCatAnimation() {
        val drawable = binding.catAnimated.drawable
        if (drawable is Animatable) {
            drawable.start()
        }
    }
}