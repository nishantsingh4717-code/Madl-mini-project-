package com.example.stressmanagementsystem.ui.music

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.stressmanagementsystem.R
import com.example.stressmanagementsystem.databinding.FragmentRelaxingMusicBinding

data class MusicTrack(val name: String, val url: String)

class RelaxingMusicFragment : Fragment() {

    private var _binding: FragmentRelaxingMusicBinding? = null
    private val binding get() = _binding!!
    private var mediaPlayer: MediaPlayer? = null
    private var isPlaying = false
    private var currentTrackIndex = -1

    private val tracks = listOf(
        MusicTrack("Deep Meditation", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"),
        MusicTrack("Ocean Waves", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"),
        MusicTrack("Rainforest Zen", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"),
        MusicTrack("Piano Peace", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3"),
        MusicTrack("Night Forest", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-10.mp3")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRelaxingMusicBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupTrackList()

        binding.btnPlayPause.setOnClickListener {
            if (currentTrackIndex == -1) {
                playTrack(0)
            } else {
                togglePlayPause()
            }
        }

        binding.btnNext.setOnClickListener {
            if (tracks.isNotEmpty()) {
                val nextIndex = (currentTrackIndex + 1) % tracks.size
                playTrack(nextIndex)
            }
        }

        binding.btnPrev.setOnClickListener {
            if (tracks.isNotEmpty()) {
                val prevIndex = if (currentTrackIndex <= 0) tracks.size - 1 else currentTrackIndex - 1
                playTrack(prevIndex)
            }
        }
    }

    private fun setupTrackList() {
        tracks.forEachIndexed { index, track ->
            val trackView = LayoutInflater.from(requireContext()).inflate(android.R.layout.simple_list_item_1, binding.trackListContainer, false) as TextView
            trackView.text = track.name
            trackView.setPadding(32, 32, 32, 32)
            trackView.setOnClickListener {
                playTrack(index)
            }
            binding.trackListContainer.addView(trackView)
        }
    }

    private fun playTrack(index: Int) {
        if (index == currentTrackIndex && mediaPlayer != null) {
            togglePlayPause()
            return
        }

        currentTrackIndex = index
        val track = tracks[index]
        
        binding.tvCurrentTrackName.text = "Loading: ${track.name}..."
        binding.progressBar.visibility = View.VISIBLE
        binding.btnPlayPause.isEnabled = false

        mediaPlayer?.release()
        mediaPlayer = MediaPlayer().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            setDataSource(track.url)
            prepareAsync()
            setOnPreparedListener {
                binding.progressBar.visibility = View.GONE
                binding.btnPlayPause.isEnabled = true
                binding.tvCurrentTrackName.text = track.name
                start()
                this@RelaxingMusicFragment.isPlaying = true
                binding.btnPlayPause.setImageResource(android.R.drawable.ic_media_pause)
            }
            setOnErrorListener { _, what, extra ->
                binding.progressBar.visibility = View.GONE
                binding.btnPlayPause.isEnabled = true
                binding.tvCurrentTrackName.text = "Error loading track"
                Toast.makeText(context, "Failed to load music from internet", Toast.LENGTH_SHORT).show()
                false
            }
            setOnCompletionListener {
                val nextIndex = (currentTrackIndex + 1) % tracks.size
                playTrack(nextIndex)
            }
        }
    }

    private fun togglePlayPause() {
        if (isPlaying) {
            mediaPlayer?.pause()
            isPlaying = false
            binding.btnPlayPause.setImageResource(android.R.drawable.ic_media_play)
        } else {
            mediaPlayer?.start()
            isPlaying = true
            binding.btnPlayPause.setImageResource(android.R.drawable.ic_media_pause)
        }
    }

    override fun onPause() {
        super.onPause()
        // We keep it playing in background for now, or you can pause it
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mediaPlayer?.release()
        mediaPlayer = null
        _binding = null
    }
}