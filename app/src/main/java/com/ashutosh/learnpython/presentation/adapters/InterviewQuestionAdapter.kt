package com.ashutosh.learnpython.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.ashutosh.learnpython.databinding.ItemQuestionBinding
import com.ashutosh.learnpython.domain.model.InterviewQuestion

class InterviewQuestionAdapter(
    private val onQuestionClick: (InterviewQuestion) -> Unit,
    private val onBookmarkClick: (InterviewQuestion) -> Unit
) : ListAdapter<InterviewQuestion, InterviewQuestionAdapter.QuestionViewHolder>(QuestionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestionViewHolder {
        val binding = ItemQuestionBinding.inflate(
            LayoutInflater.from(parent.context), 
            parent, 
            false
        )
        return QuestionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuestionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class QuestionViewHolder(
        private val binding: ItemQuestionBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(question: InterviewQuestion) {
            binding.apply {
                textViewQuestionTitle.text = question.question
                textViewQuestionCategory.text = question.category
                
                // Set difficulty
                chipDifficulty.apply {
                    text = question.difficulty
                    setChipBackgroundColorResource(getDifficultyColor(question.difficulty))
                }
                
                // Set bookmark state
                imageViewBookmark.apply {
                    setImageResource(
                        if (question.isBookmarked) {
                            com.ashutosh.learnpython.R.drawable.ic_bookmark_filled
                        } else {
                            com.ashutosh.learnpython.R.drawable.ic_bookmark_outline
                        }
                    )
                    setOnClickListener {
                        onBookmarkClick(question)
                    }
                }
                
                // Show/hide answer preview if available
                if (question.answer.isNotEmpty()) {
                    textViewAnswerPreview.apply {
                        text = question.answer.take(100) + if (question.answer.length > 100) "..." else ""
                        visibility = View.VISIBLE
                    }
                } else {
                    textViewAnswerPreview.visibility = View.GONE
                }
                
                // Setup tags
                setupTags(question.tags)
                
                // Setup time estimate
                textViewTimeEstimate.text = "${question.timeEstimate} min"
                
                root.setOnClickListener {
                    onQuestionClick(question)
                }
            }
        }

        private fun setupTags(tags: List<String>) {
            binding.chipGroupTags.removeAllViews()
            
            tags.take(3).forEach { tag ->
                val chip = Chip(binding.root.context).apply {
                    text = tag
                    isClickable = false
                    isCheckable = false
                    textSize = 10f
                }
                binding.chipGroupTags.addView(chip)
            }
            
            // Show more indicator if there are more tags
            if (tags.size > 3) {
                val moreChip = Chip(binding.root.context).apply {
                    text = "+${tags.size - 3}"
                    isClickable = false
                    isCheckable = false
                    textSize = 10f
                    alpha = 0.7f
                }
                binding.chipGroupTags.addView(moreChip)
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

    private class QuestionDiffCallback : DiffUtil.ItemCallback<InterviewQuestion>() {
        override fun areItemsTheSame(oldItem: InterviewQuestion, newItem: InterviewQuestion): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: InterviewQuestion, newItem: InterviewQuestion): Boolean {
            return oldItem == newItem
        }
    }
}
