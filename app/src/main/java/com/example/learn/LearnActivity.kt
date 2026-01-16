package com.example.learn

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LearnActivity : AppCompatActivity() {
    // You'll need an Adapter to handle the list
    private lateinit var adapter: LessonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_learn)

        val recyclerView = findViewById<RecyclerView>(R.id.rvLessons)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // TODO: Call your Backend API here to get the list of 10 lessons
        // For now, I will use dummy data to show you the structure
        // In LearnActivity.kt

        val lessons = listOf(
            Lesson(1, "What is SIP?", "lesson1.mp4", 50, false),
            Lesson(2, "Basics of Tax", "lesson2.mp4", 50, true)
        )

// Initialize the adapter
        adapter = LessonAdapter(lessons) { selectedLesson ->
            // This code runs when a user clicks a row
            val intent = Intent(this, LessonDetailActivity::class.java)
            intent.putExtra("VIDEO_FILE", selectedLesson.videoFilename)
            intent.putExtra("TITLE", selectedLesson.title)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}