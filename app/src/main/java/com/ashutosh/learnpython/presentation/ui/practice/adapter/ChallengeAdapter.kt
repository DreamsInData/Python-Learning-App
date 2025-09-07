package com.ashutosh.learnpython.presentation.ui.practice.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.learnpython.R
import com.ashutosh.learnpython.data.database.entities.CodeChallenge
import com.ashutosh.learnpython.databinding.ItemChallengeBinding

class ChallengeAdapter(
    private val onChallengeClick: (CodeChallenge) -> Unit
) : ListAdapter<CodeChallenge, ChallengeAdapter.ChallengeViewHolder>(ChallengeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChallengeViewHolder {
        val binding = ItemChallengeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChallengeViewHolder(binding, onChallengeClick)
    }

    override fun onBindViewHolder(holder: ChallengeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ChallengeViewHolder(
        private val binding: ItemChallengeBinding,
        private val onChallengeClick: (CodeChallenge) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(challenge: CodeChallenge) {
            binding.apply {
                textViewChallengeTitle.text = challenge.title
                textViewChallengeDescription.text = challenge.description

                // Set difficulty chip with appropriate color
                chipDifficulty.text = challenge.difficulty
                val difficultyColor = when (challenge.difficulty) {
                    "EASY" -> ContextCompat.getColor(root.context, R.color.difficulty_easy)
                    "MEDIUM" -> ContextCompat.getColor(root.context, R.color.difficulty_medium)
                    "HARD" -> ContextCompat.getColor(root.context, R.color.difficulty_hard)
                    else -> ContextCompat.getColor(root.context, R.color.difficulty_unknown)
                }
                chipDifficulty.setChipBackgroundColor(difficultyColor)

                // Show completion status
                if (challenge.isCompleted) {
                    imageViewCompletionStatus.visibility = android.view.View.VISIBLE
                    imageViewCompletionStatus.setImageResource(R.drawable.ic_check_circle)
                    imageViewCompletionStatus.setColorFilter(
                        ContextCompat.getColor(root.context, R.color.success_green)
                    )
                    cardChallenge.strokeColor = ContextCompat.getColor(root.context, R.color.success_green)
                    textViewCompletionStatus.visibility = android.view.View.VISIBLE
                    textViewCompletionStatus.text = "Completed"
                    textViewCompletionStatus.setTextColor(
                        ContextCompat.getColor(root.context, R.color.success_green)
                    )
                } else {
                    imageViewCompletionStatus.visibility = android.view.View.GONE
                    textViewCompletionStatus.visibility = android.view.View.GONE
                    cardChallenge.strokeColor = ContextCompat.getColor(root.context, R.color.card_stroke_normal)
                }

                // Show category/tag
                if (challenge.tags.isNotEmpty()) {
                    chipCategory.visibility = android.view.View.VISIBLE
                    chipCategory.text = challenge.tags.first()
                } else {
                    chipCategory.visibility = android.view.View.GONE
                }

                // Show difficulty icon
                imageViewDifficultyIcon.setImageResource(
                    when (challenge.difficulty) {
                        "EASY" -> R.drawable.ic_difficulty_easy
                        "MEDIUM" -> R.drawable.ic_difficulty_medium
                        "HARD" -> R.drawable.ic_difficulty_hard
                        else -> R.drawable.ic_difficulty_unknown
                    }
                )

                // Click listener
                cardChallenge.setOnClickListener {
                    onChallengeClick(challenge)
                }

                // Add touch animation
                cardChallenge.setOnTouchListener { view, event ->
                    when (event.action) {
                        android.view.MotionEvent.ACTION_DOWN -> {
                            view.animate()
                                .scaleX(0.97f)
                                .scaleY(0.97f)
                                .setDuration(100)
                                .start()
                        }
                        android.view.MotionEvent.ACTION_UP, android.view.MotionEvent.ACTION_CANCEL -> {
                            view.animate()
                                .scaleX(1.0f)
                                .scaleY(1.0f)
                                .setDuration(100)
                                .start()
                        }
                    }
                    false
                }

                // Add ripple effect programmatically
                val rippleDrawable = ContextCompat.getDrawable(
                    root.context, 
                    R.drawable.ripple_effect
                )
                cardChallenge.foreground = rippleDrawable
            }
        }
    }

    private class ChallengeDiffCallback : DiffUtil.ItemCallback<CodeChallenge>() {
        override fun areItemsTheSame(oldItem: CodeChallenge, newItem: CodeChallenge): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CodeChallenge, newItem: CodeChallenge): Boolean {
            return oldItem == newItem
        }
    }
}
