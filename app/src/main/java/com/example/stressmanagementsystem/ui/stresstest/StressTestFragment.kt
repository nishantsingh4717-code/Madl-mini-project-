package com.example.stressmanagementsystem.ui.stresstest

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.stressmanagementsystem.databinding.FragmentStressTestBinding

class StressTestFragment : Fragment() {

    private var _binding: FragmentStressTestBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStressTestBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSubmitStressTest.setOnClickListener {
            val score = calculateScore()
            val result = when {
                score <= 3 -> "Low Stress"
                score <= 6 -> "Moderate Stress"
                else -> "High Stress"
            }
            Toast.makeText(context, "Your score: $score ($result)", Toast.LENGTH_LONG).show()
        }
    }

    private fun calculateScore(): Int {
        var score = 0
        // Basic logic: 0-4 points per question based on selected radio button
        val q1Id = binding.rgQ1.checkedRadioButtonId
        val q2Id = binding.rgQ2.checkedRadioButtonId
        
        if (q1Id != -1) score += binding.rgQ1.indexOfChild(binding.rgQ1.findViewById(q1Id))
        if (q2Id != -1) score += binding.rgQ2.indexOfChild(binding.rgQ2.findViewById(q2Id))
        
        return score
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}