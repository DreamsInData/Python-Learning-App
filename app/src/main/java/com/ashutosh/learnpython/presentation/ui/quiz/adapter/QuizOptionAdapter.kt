package com.ashutosh.learnpython.presentation.ui.quiz.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.learnpython.R
import com.ashutosh.learnpython.data.database.entities.Option
import com.ashutosh.learnpython.databinding.ItemQuizOptionBinding

class QuizOptionAdapter(
    private val onOptionSelected: (Option) -> Unit
) : ListAdapter<Option, QuizOptionAdapter.QuizOptionViewHolder>(QuizOptionDiffCallback()) {

    private var selectedOptionId: String? = null
    private var showResults = false

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuizOptionViewHolder {
        val binding = ItemQuizOptionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return QuizOptionViewHolder(binding, onOptionSelected)
    }

    override fun onBindViewHolder(holder: QuizOptionViewHolder, position: Int) {
        holder.bind(getItem(position), selectedOptionId, showResults)
    }

    fun setSelectedOption(optionId: String?) {
        selectedOptionId = optionId
        notifyDataSetChanged()
    }

    fun showResults(show: Boolean) {
        showResults = show
        notifyDataSetChanged()
    }

    class QuizOptionViewHolder(
        private val binding: ItemQuizOptionBinding,
        private val onOptionSelected: (Option) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(option: Option, selectedOptionId: String?, showResults: Boolean) {
            binding.apply {
                textViewOptionText.text = option.text
                
                // Set option label (A, B, C, D)
                val optionLabel = ('A' + bindingAdapterPosition).toString()
                textViewOptionLabel.text = optionLabel

                // Handle selection state
                val isSelected = option.id == selectedOptionId
                
                when {
                    showResults -> {
                        // Show results with correct/incorrect colors
                        when {
                            option.isCorrect -> {
                                // Correct answer - always show green
                                cardOption.strokeColor = ContextCompat.getColor(root.context, R.color.quiz_correct)
                                cardOption.setCardBackgroundColor(
                                    ContextCompat.getColor(root.context, R.color.quiz_correct_background)
                                )
                                textViewOptionLabel.setBackgroundColor(
                                    ContextCompat.getColor(root.context, R.color.quiz_correct)
                                )
                                imageViewResultIcon.visibility = android.view.View.VISIBLE
                                imageViewResultIcon.setImageResource(R.drawable.ic_check_circle)
                                imageViewResultIcon.setColorFilter(
                                    ContextCompat.getColor(root.context, R.color.quiz_correct)
                                )
                            }
                            isSelected && !option.isCorrect -> {
                                // Wrong answer that was selected - show red
                                cardOption.strokeColor = ContextCompat.getColor(root.context, R.color.quiz_incorrect)
                                cardOption.setCardBackgroundColor(
                                    ContextCompat.getColor(root.context, R.color.quiz_incorrect_background)
                                )
                                textViewOptionLabel.setBackgroundColor(
                                    ContextCompat.getColor(root.context, R.color.quiz_incorrect)
                                )
                                imageViewResultIcon.visibility = android.view.View.VISIBLE
                                imageViewResultIcon.setImageResource(R.drawable.ic_cancel)
                                imageViewResultIcon.setColorFilter(
                                    ContextCompat.getColor(root.context, R.color.quiz_incorrect)
                                )
                            }
                            else -> {
                                // Not selected incorrect answer - show neutral
                                cardOption.strokeColor = ContextCompat.getColor(root.context, R.color.quiz_neutral)
                                cardOption.setCardBackgroundColor(
                                    ContextCompat.getColor(root.context, R.color.surface)
                                )
                                textViewOptionLabel.setBackgroundColor(
                                    ContextCompat.getColor(root.context, R.color.quiz_neutral)
                                )
                                imageViewResultIcon.visibility = android.view.View.GONE
                            }
                        }
                        
                        // Disable clicking during results
                        cardOption.isClickable = false
                    }
                    isSelected -> {
                        // Selected state (before results)
                        cardOption.strokeColor = ContextCompat.getColor(root.context, R.color.quiz_selected)
                        cardOption.setCardBackgroundColor(
                            ContextCompat.getColor(root.context, R.color.quiz_selected_background)
                        )
                        textViewOptionLabel.setBackgroundColor(
                            ContextCompat.getColor(root.context, R.color.quiz_selected)
                        )
                        imageViewResultIcon.visibility = android.view.View.GONE
                        cardOption.isClickable = true
                    }
                    else -> {
                        // Normal state
                        cardOption.strokeColor = ContextCompat.getColor(root.context, R.color.quiz_normal)
                        cardOption.setCardBackgroundColor(
                            ContextCompat.getColor(root.context, R.color.surface)
                        )
                        textViewOptionLabel.setBackgroundColor(
                            ContextCompat.getColor(root.context, R.color.quiz_normal)
                        )
                        imageViewResultIcon.visibility = android.view.View.GONE
                        cardOption.isClickable = true
                    }
                }

                // Set text colors based on state
                val textColor = when {
                    showResults && option.isCorrect -> ContextCompat.getColor(root.context, R.color.quiz_correct_text)
                    showResults && isSelected && !option.isCorrect -> ContextCompat.getColor(root.context, R.color.quiz_incorrect_text)
                    isSelected -> ContextCompat.getColor(root.context, R.color.quiz_selected_text)
                    else -> ContextCompat.getColor(root.context, android.R.color.primary_text_light)
                }
                
                textViewOptionText.setTextColor(textColor)
                textViewOptionLabel.setTextColor(
                    ContextCompat.getColor(root.context, android.R.color.white)
                )

                // Click listener
                cardOption.setOnClickListener {
                    if (!showResults) {
                        onOptionSelected(option)
                    }
                }

                // Add ripple effect and animation
                if (!showResults) {
                    cardOption.setOnTouchListener { view, event ->
                        when (event.action) {
                            android.view.MotionEvent.ACTION_DOWN -> {
                                view.animate()
                                    .scaleX(0.98f)
                                    .scaleY(0.98f)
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
                }
            }
        }
    }

    private class QuizOptionDiffCallback : DiffUtil.ItemCallback<Option>() {
        override fun areItemsTheSame(oldItem: Option, newItem: Option): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Option, newItem: Option): Boolean {
            return oldItem == newItem
        }
    }
}
