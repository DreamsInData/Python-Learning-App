package com.ashutosh.learnpython.presentation.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.learnpython.data.database.entities.Chapter
import com.ashutosh.learnpython.databinding.ItemChapterBinding

class ChapterAdapter(
    private val onChapterClick: (Chapter) -> Unit
) : ListAdapter<Chapter, ChapterAdapter.ChapterViewHolder>(ChapterDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChapterViewHolder {
        val binding = ItemChapterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChapterViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ChapterViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class ChapterViewHolder(
        private val binding: ItemChapterBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(chapter: Chapter) {
            binding.apply {
                textViewTitle.text = chapter.title
                textViewDescription.text = chapter.description
                textViewDifficulty.text = chapter.difficulty
                textViewDuration.text = "${chapter.estimatedDuration} min"
                
                // Set difficulty color
                val difficultyColor = when (chapter.difficulty) {
                    "BEGINNER" -> android.R.color.holo_green_light
                    "INTERMEDIATE" -> android.R.color.holo_orange_light
                    "ADVANCED" -> android.R.color.holo_red_light
                    else -> android.R.color.darker_gray
                }
                textViewDifficulty.setTextColor(
                    itemView.context.getColor(difficultyColor)
                )
                
                // Handle locked state
                root.alpha = if (chapter.isLocked) 0.5f else 1.0f
                root.isEnabled = !chapter.isLocked
                
                root.setOnClickListener {
                    if (!chapter.isLocked) {
                        onChapterClick(chapter)
                    }
                }
            }
        }
    }
    
    private class ChapterDiffCallback : DiffUtil.ItemCallback<Chapter>() {
        override fun areItemsTheSame(oldItem: Chapter, newItem: Chapter): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Chapter, newItem: Chapter): Boolean {
            return oldItem == newItem
        }
    }
}
