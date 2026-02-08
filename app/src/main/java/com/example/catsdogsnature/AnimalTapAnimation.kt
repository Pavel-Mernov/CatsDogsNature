package com.example.catsdogsnature

import android.view.View
import android.view.animation.OvershootInterpolator

object AnimalTapAnimation {

    private const val SCALE_UP = 1.25f
    private const val DURATION_UP_MS = 120L
    private const val DURATION_DOWN_MS = 200L

    fun runScaleBounce(view: View) {
        view.animate()
            .scaleX(SCALE_UP)
            .scaleY(SCALE_UP)
            .setDuration(DURATION_UP_MS)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(DURATION_DOWN_MS)
                    .setInterpolator(OvershootInterpolator(1.2f))
                    .start()
            }
            .start()
    }
}
