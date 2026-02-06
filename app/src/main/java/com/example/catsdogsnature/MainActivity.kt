package com.example.catsdogsnature

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var currentPhoto = R.drawable.forest_1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val backgroundImage = findViewById<ImageView>(R.id.backgroundImage)

        val likeButton = findViewById<Button>(R.id.button_like)

        val catsButton = findViewById<Button>(R.id.nav_cats)
        val dogsButton = findViewById<Button>(R.id.nav_dogs)

        likeButton.setOnClickListener {
            if (currentPhoto == R.drawable.forest_1) {
                currentPhoto = R.drawable.mountains

                backgroundImage.setImageResource(currentPhoto)
            }
            else if (currentPhoto == R.drawable.mountains) {
                currentPhoto = R.drawable.forest_1

                backgroundImage.setImageResource(currentPhoto)
            }
        }

        catsButton.setOnClickListener {
            val intent = Intent(this, CatsActivity::class.java)
            startActivity(intent)
        }

        dogsButton.setOnClickListener {
            val intent = Intent(this, DogsActivity::class.java)
            startActivity(intent)
        }
    }
}