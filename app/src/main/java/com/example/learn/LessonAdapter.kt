package com.example.learn // Replace with your actual package name

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LessonAdapter(
    private val lessonList: List<Lesson>,
    private val onItemClick: (Lesson) -> Unit // A function to handle clicks
) : RecyclerView.Adapter<LessonAdapter.LessonViewHolder>() {

    // This class describes which views are in your row design
    class LessonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val xp: TextView = itemView.findViewById(R.id.tvXp)
        // You can add the subtitle or icon here if you want to change them dynamically
    }

    // Step 1: Create the view (inflate item_lesson.xml)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LessonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lesson, parent, false)
        return LessonViewHolder(view)
    }

    // Step 2: Bind data to the view
    override fun onBindViewHolder(holder: LessonViewHolder, position: Int) {
        val currentLesson = lessonList[position]

        holder.title.text = currentLesson.title
        holder.xp.text = "+${currentLesson.xp} XP"

        // Handle the click event
        holder.itemView.setOnClickListener {
            onItemClick(currentLesson)
        }
    }

    // Step 3: Tell the list how many items there are
    override fun getItemCount(): Int {
        return lessonList.size
    }
}