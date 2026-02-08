package com.example.catsdogsnature

import android.graphics.drawable.Animatable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.catsdogsnature.databinding.FragmentCatsBinding

class CatsFragment : Fragment() {

    private var _binding: FragmentCatsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startCatAnimation()
        setupTapReaction()
        setupColorButton()
    }

    private fun setupColorButton() {
        binding.buttonChangeColor.setOnClickListener {
            ThemeColorHelper.applyRandom(binding.main)
        }
    }

    private fun setupTapReaction() {
        binding.catAnimated.setOnClickListener {
            AnimalSoundHelper.playCatSound(requireContext())
            AnimalTapAnimation.runScaleBounce(binding.catAnimated)
        }
    }

    private fun startCatAnimation() {
        val drawable = binding.catAnimated.drawable
        if (drawable is Animatable) {
            drawable.start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
