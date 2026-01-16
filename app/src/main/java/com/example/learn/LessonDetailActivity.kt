package com.example.learn

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import android.widget.TextView
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LessonDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lesson_detail)

        val videoView = findViewById<VideoView>(R.id.videoView)
        val titleView = findViewById<TextView>(R.id.tvLessonTitle)

        // Get data from previous screen
        val videoFilename = intent.getStringExtra("VIDEO_FILE")
        val title = intent.getStringExtra("TITLE")

        titleView.text = title

        // CONSTRUCT URL: Combine your PC's IP address with the filename
        // IMPORTANT: Use your actual local IP (e.g., 192.168.1.5), NOT localhost
        val videoUrl = "http://192.168.x.x:8000/static/videos/$videoFilename"

        val uri = Uri.parse(videoUrl)
        videoView.setVideoURI(uri)

        // Add media controls (Play/Pause)
        val mediaController = MediaController(this)
        videoView.setMediaController(mediaController)
        mediaController.setAnchorView(videoView)

        videoView.start()
    }
}