package com.example.catsdogsnature

import android.graphics.drawable.Animatable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.catsdogsnature.databinding.FragmentFishBinding

class FishFragment : Fragment() {

    private var _binding: FragmentFishBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFishBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startFishAnimation()
        setupTapReaction()
        setupColorButton()
    }

    private fun setupColorButton() {
        binding.buttonChangeColor.setOnClickListener {
            ThemeColorHelper.applyRandom(binding.main)
        }
    }

    private fun setupTapReaction() {
        binding.fishAnimated.setOnClickListener {
            AnimalSoundHelper.playFishSound(requireContext())
            AnimalTapAnimation.runScaleBounce(binding.fishAnimated)
        }
    }

    private fun startFishAnimation() {
        val drawable = binding.fishAnimated.drawable
        if (drawable is Animatable) {
            drawable.start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
