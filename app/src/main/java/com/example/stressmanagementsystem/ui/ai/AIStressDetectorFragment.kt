package com.example.stressmanagementsystem.ui.ai

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.stressmanagementsystem.R
import com.example.stressmanagementsystem.databinding.FragmentAiStressDetectorBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AIStressDetectorFragment : Fragment() {

    private var _binding: FragmentAiStressDetectorBinding? = null
    private val binding get() = _binding!!

    private val voiceLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spokenText = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.get(0)
            binding.etMoodInput.setText(spokenText)
            analyzeStress(spokenText ?: "")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAiStressDetectorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnVoiceInput.setOnClickListener {
            startVoiceRecognition()
        }

        binding.btnAnalyze.setOnClickListener {
            val input = binding.etMoodInput.text.toString()
            if (input.isNotBlank()) {
                analyzeStress(input)
            } else {
                Toast.makeText(context, "Please enter or speak your feelings", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun startVoiceRecognition() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
            putExtra(RecognizerIntent.EXTRA_PROMPT, "How are you feeling?")
        }
        try {
            voiceLauncher.launch(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Voice recognition not supported on this device", Toast.LENGTH_SHORT).show()
        }
    }

    private fun analyzeStress(input: String) {
        val lowerInput = input.lowercase()
        
        // Advanced "AI" Keyword Analysis with categories
        val anxietyKeywords = listOf("anxious", "worried", "nervous", "panic", "fear", "restless")
        val physicalStressKeywords = listOf("tired", "exhausted", "ache", "pain", "fatigue", "burnout")
        val emotionalStressKeywords = listOf("sad", "angry", "overwhelmed", "frustrated", "lonely")
        val calmKeywords = listOf("happy", "good", "fine", "relaxed", "peaceful", "calm", "great", "excellent")
        
        val stressLevel: String
        val recommendation: String
        val exerciseId: Int
        
        when {
            anxietyKeywords.any { lowerInput.contains(it) } -> {
                stressLevel = "High (Anxiety)"
                recommendation = "You seem anxious. Try Yoga Nidra or Balasana (Child's Pose) for grounding."
                exerciseId = R.id.navigation_yoga
            }
            physicalStressKeywords.any { lowerInput.contains(it) } -> {
                stressLevel = "Moderate (Physical)"
                recommendation = "You seem physically exhausted. Try Viparita Karani (Legs-up-the-wall) for recovery."
                exerciseId = R.id.navigation_yoga
            }
            emotionalStressKeywords.any { lowerInput.contains(it) } -> {
                stressLevel = "Moderate (Emotional)"
                recommendation = "You seem emotionally overwhelmed. Try Heart-opening poses like Bhujangasana (Cobra)."
                exerciseId = R.id.navigation_yoga
            }
            calmKeywords.any { lowerInput.contains(it) } -> {
                stressLevel = "Low"
                recommendation = "You're in a good state! Maintain this with Surya Namaskar (Sun Salutation)."
                exerciseId = R.id.navigation_yoga
            }
            else -> {
                stressLevel = "Normal"
                recommendation = "Stress levels are stable. Practice Tadasana (Mountain Pose) for focus."
                exerciseId = R.id.navigation_yoga
            }
        }
        
        saveReport("AI Detection: $stressLevel")
        displayResult(stressLevel, recommendation, exerciseId)
    }

    private fun saveReport(report: String) {
        val sharedPref = requireContext().getSharedPreferences("stress_reports", Context.MODE_PRIVATE)
        val reports = sharedPref.getStringSet("reports", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
        val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
        reports.add("$timestamp - $report")
        sharedPref.edit().putStringSet("reports", reports).apply()
    }

    private fun displayResult(level: String, recommendation: String, navId: Int) {
        binding.layoutResult.visibility = View.VISIBLE
        binding.tvStressLevel.text = "Stress Level: $level"
        binding.tvRecommendation.text = recommendation
        
        binding.btnGoToExercise.setOnClickListener {
            findNavController().navigate(navId)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}