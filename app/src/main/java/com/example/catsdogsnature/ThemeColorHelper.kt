package com.example.catsdogsnature

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.View
import kotlin.random.Random

object ThemeColorHelper {

    private const val MIN_SATURATION = 0.4f
    private const val MAX_SATURATION = 0.9f
    private const val MIN_VALUE = 0.5f
    private const val MAX_VALUE = 0.95f

    fun applyRandom(container: View) {
        val (bgStart, bgEnd) = randomGradientColors()
        setBackgroundGradient(container, bgStart, bgEnd)
    }

    private fun randomGradientColors(): Pair<Int, Int> {
        val hue = Random.nextFloat() * 360f
        val sat = randomInRange(MIN_SATURATION, MAX_SATURATION)
        val valueLight = randomInRange(0.7f, MAX_VALUE)
        val valueDark = randomInRange(MIN_VALUE, 0.6f)
        val start = Color.HSVToColor(floatArrayOf(hue, sat, valueLight))
        val end = Color.HSVToColor(floatArrayOf(hue, sat.coerceAtLeast(0.5f), valueDark))
        return Pair(start, end)
    }

    private fun randomInRange(min: Float, max: Float): Float =
        min + Random.nextFloat() * (max - min)

    private fun setBackgroundGradient(view: View, colorStart: Int, colorEnd: Int) {
        val gradient = GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(colorStart, colorEnd)
        )
        gradient.cornerRadius = 0f
        view.background = gradient
    }
}
