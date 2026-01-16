package com.example.learn


data class Lesson(
    val id: Int,
    val title: String,
    val videoFilename: String, // e.g., "lesson1.mp4"
    val xp: Int,
    val isLocked: Boolean
)