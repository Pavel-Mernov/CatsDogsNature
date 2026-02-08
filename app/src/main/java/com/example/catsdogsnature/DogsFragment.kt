package com.example.catsdogsnature

import android.graphics.drawable.Animatable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.catsdogsnature.databinding.FragmentDogsBinding

class DogsFragment : Fragment() {

    private var _binding: FragmentDogsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDogsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startDogAnimation()
        setupTapReaction()
        setupColorButton()
    }

    private fun setupColorButton() {
        binding.buttonChangeColor.setOnClickListener {
            ThemeColorHelper.applyRandom(binding.main)
        }
    }

    private fun setupTapReaction() {
        binding.dogAnimated.setOnClickListener {
            AnimalSoundHelper.playDogSound(requireContext())
            AnimalTapAnimation.runScaleBounce(binding.dogAnimated)
        }
    }

    private fun startDogAnimation() {
        val drawable = binding.dogAnimated.drawable
        if (drawable is Animatable) {
            drawable.start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
