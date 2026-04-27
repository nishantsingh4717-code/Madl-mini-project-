package com.example.stressmanagementsystem.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.stressmanagementsystem.R
import com.example.stressmanagementsystem.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, bundle: Bundle?) {
        super.onViewCreated(view, bundle)

        binding.btnStartAIDetector.setOnClickListener {
            findNavController().navigate(R.id.navigation_ai_detector)
        }

        binding.btnMusic.setOnClickListener {
            findNavController().navigate(R.id.navigation_music)
        }

        binding.btnSleep.setOnClickListener {
            findNavController().navigate(R.id.navigation_sleep)
        }

        binding.btnTakeTest.setOnClickListener {
            findNavController().navigate(R.id.navigation_stress_test)
        }

        binding.btnMeditate.setOnClickListener {
            findNavController().navigate(R.id.navigation_meditate)
        }

        binding.btnYoga.setOnClickListener {
            findNavController().navigate(R.id.navigation_yoga)
        }

        binding.btnViewReports.setOnClickListener {
            findNavController().navigate(R.id.navigation_reports)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}