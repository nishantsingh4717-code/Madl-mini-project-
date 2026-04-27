package com.example.stressmanagementsystem.ui.meditate

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.animation.ValueAnimator
import android.os.Bundle
import android.os.CountDownTimer
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.stressmanagementsystem.R
import com.example.stressmanagementsystem.databinding.FragmentMeditateBinding
import java.util.Locale

class MeditateFragment : Fragment(), TextToSpeech.OnInitListener {

    private var _binding: FragmentMeditateBinding? = null
    private val binding get() = _binding!!
    
    private var countDownTimer: CountDownTimer? = null
    private var isTimerRunning = false
    private var animator: ObjectAnimator? = null
    
    private lateinit var tts: TextToSpeech
    private var isMuted = false
    private var lastAction: String? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMeditateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tts = TextToSpeech(requireContext(), this)

        binding.btnStartBreathing.setOnClickListener {
            if (isTimerRunning) {
                stopTimer()
            } else {
                startTimer()
            }
        }

        binding.btnSpeaker.setOnClickListener {
            isMuted = !isMuted
            if (isMuted) {
                binding.btnSpeaker.setImageResource(android.R.drawable.ic_lock_silent_mode)
            } else {
                binding.btnSpeaker.setImageResource(android.R.drawable.ic_lock_silent_mode_off)
            }
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.US
        }
    }

    private fun speak(text: String) {
        if (!isMuted && ::tts.isInitialized) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    private fun startTimer() {
        isTimerRunning = true
        binding.btnStartBreathing.text = "Stop Session"
        lastAction = null
        
        startBreathingAnimation()
        
        countDownTimer = object : CountDownTimer(300000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val minutes = (millisUntilFinished / 1000) / 60
                val seconds = (millisUntilFinished / 1000) % 60
                binding.tvTimer.text = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
                
                val cycleSec = (millisUntilFinished / 1000) % 8
                val currentAction = if (cycleSec >= 4) "Inhale" else "Exhale"
                
                binding.tvActionHint.text = "$currentAction..."
                
                // Only speak if the action has changed
                if (currentAction != lastAction) {
                    speak(currentAction)
                    lastAction = currentAction
                }
            }

            override fun onFinish() {
                isTimerRunning = false
                binding.tvTimer.text = "Done!"
                binding.btnStartBreathing.text = "Start Again"
                speak("Session complete. Great job.")
                stopBreathingAnimation()
            }
        }.start()
    }

    private fun startBreathingAnimation() {
        val scaleX = PropertyValuesHolder.ofFloat(View.SCALE_X, 1f, 1.4f)
        val scaleY = PropertyValuesHolder.ofFloat(View.SCALE_Y, 1f, 1.4f)
        
        animator = ObjectAnimator.ofPropertyValuesHolder(binding.breathingCircle, scaleX, scaleY).apply {
            duration = 4000
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.REVERSE
            start()
        }
    }

    private fun stopTimer() {
        countDownTimer?.cancel()
        stopBreathingAnimation()
        isTimerRunning = false
        binding.btnStartBreathing.text = "Start Session"
        binding.tvTimer.text = "05:00"
        binding.tvActionHint.text = "Inhale... Exhale..."
    }

    private fun stopBreathingAnimation() {
        animator?.cancel()
        binding.breathingCircle.scaleX = 1f
        binding.breathingCircle.scaleY = 1f
    }

    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()
        animator?.cancel()
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        _binding = null
    }
}