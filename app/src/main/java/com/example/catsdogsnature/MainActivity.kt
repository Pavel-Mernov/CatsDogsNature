package com.example.catsdogsnature

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.commit
import com.example.catsdogsnature.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var selectedIndex = 2
    private var segmentWidthPx = 0f
    private var indicatorWidthPx = 0
    /** Добавляем ширину индикатору с обеих сторон, чтобы надпись была по центру выделения */
    private val indicatorExtraPx: Int
        get() = (12 * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            showFragment(FishFragment())
        }
        setupNavigation()
        setupNavIndicator()
    }

    private fun setupNavIndicator() {
        binding.navigationBar.post {
            val barWidth = binding.navigationBar.width.toFloat()
            segmentWidthPx = barWidth / 3f
            indicatorWidthPx = (segmentWidthPx + 2 * indicatorExtraPx).toInt()
            binding.navIndicator.layoutParams = (binding.navIndicator.layoutParams as ViewGroup.MarginLayoutParams).apply {
                width = indicatorWidthPx
            }
            updateIndicatorPosition(selectedIndex)
            binding.navIndicator.visibility = View.VISIBLE
            updateNavButtonColors()
        }
    }

    /** Центр сегмента совпадает с центром кнопки; индикатор шире сегмента и центрирован под надписью */
    private fun indicatorCenterXFor(index: Int): Float =
        (index + 0.5f) * segmentWidthPx

    private fun updateIndicatorPosition(index: Int) {
        val centerX = indicatorCenterXFor(index)
        binding.navIndicator.translationX = centerX - indicatorWidthPx / 2f
    }

    private fun setupNavigation() {
        binding.navCats.setOnClickListener { onNavItemClicked(0, CatsFragment()) }
        binding.navDogs.setOnClickListener { onNavItemClicked(1, DogsFragment()) }
        binding.navFish.setOnClickListener { onNavItemClicked(2, FishFragment()) }
    }

    private fun onNavItemClicked(index: Int, fragment: androidx.fragment.app.Fragment) {
        if (index == selectedIndex) return
        animateIndicatorTo(index)
        selectedIndex = index
        updateNavButtonColors()
        showFragment(fragment)
    }

    private fun animateIndicatorTo(index: Int) {
        val startX = binding.navIndicator.translationX
        val endX = indicatorCenterXFor(index) - indicatorWidthPx / 2f
        ValueAnimator.ofFloat(startX, endX).apply {
            duration = 250
            addUpdateListener { binding.navIndicator.translationX = it.animatedValue as Float }
            start()
        }
    }

    private fun updateNavButtonColors() {
        val selectedColor = ContextCompat.getColor(this, R.color.nav_text_selected)
        val unselectedColor = ContextCompat.getColor(this, R.color.nav_text_unselected)
        binding.navCats.setTextColor(if (selectedIndex == 0) selectedColor else unselectedColor)
        binding.navDogs.setTextColor(if (selectedIndex == 1) selectedColor else unselectedColor)
        binding.navFish.setTextColor(if (selectedIndex == 2) selectedColor else unselectedColor)
    }

    private fun showFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.commit {
            replace(binding.fragmentContainer.id, fragment)
        }
    }
}
