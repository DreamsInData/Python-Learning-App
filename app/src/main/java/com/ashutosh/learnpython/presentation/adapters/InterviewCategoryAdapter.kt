package com.ashutosh.learnpython.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.learnpython.databinding.ItemCategoryBinding
import com.ashutosh.learnpython.domain.model.InterviewCategory

class InterviewCategoryAdapter(
    private val onCategoryClick: (InterviewCategory) -> Unit
) : ListAdapter<InterviewCategory, InterviewCategoryAdapter.CategoryViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context), 
            parent, 
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CategoryViewHolder(
        private val binding: ItemCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(category: InterviewCategory) {
            binding.apply {
                textViewCategoryTitle.text = category.title
                textViewCategoryDescription.text = category.description
                textViewQuestionCount.text = "${category.questionCount} questions"
                
                // Set category icon based on type
                imageViewCategoryIcon.setImageResource(getCategoryIcon(category.type))
                
                // Set difficulty color
                chipDifficulty.apply {
                    text = category.difficulty
                    setChipBackgroundColorResource(getDifficultyColor(category.difficulty))
                }

                root.setOnClickListener {
                    onCategoryClick(category)
                }
            }
        }

        private fun getCategoryIcon(type: String): Int {
            return when (type.lowercase()) {
                "basics" -> com.ashutosh.learnpython.R.drawable.ic_basics
                "data_structures" -> com.ashutosh.learnpython.R.drawable.ic_data_structure
                "algorithms" -> com.ashutosh.learnpython.R.drawable.ic_algorithm
                "oop" -> com.ashutosh.learnpython.R.drawable.ic_oop
                "web_development" -> com.ashutosh.learnpython.R.drawable.ic_web
                "machine_learning" -> com.ashutosh.learnpython.R.drawable.ic_ml
                "database" -> com.ashutosh.learnpython.R.drawable.ic_database
                "system_design" -> com.ashutosh.learnpython.R.drawable.ic_system_design
                else -> com.ashutosh.learnpython.R.drawable.ic_quiz
            }
        }

        private fun getDifficultyColor(difficulty: String): Int {
            return when (difficulty.uppercase()) {
                "EASY" -> com.ashutosh.learnpython.R.color.difficulty_easy
                "MEDIUM" -> com.ashutosh.learnpython.R.color.difficulty_medium
                "HARD" -> com.ashutosh.learnpython.R.color.difficulty_hard
                else -> com.ashutosh.learnpython.R.color.difficulty_easy
            }
        }
    }

    private class CategoryDiffCallback : DiffUtil.ItemCallback<InterviewCategory>() {
        override fun areItemsTheSame(oldItem: InterviewCategory, newItem: InterviewCategory): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: InterviewCategory, newItem: InterviewCategory): Boolean {
            return oldItem == newItem
        }
    }
}
