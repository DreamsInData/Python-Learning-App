package com.ashutosh.learnpython.presentation.ui.practice.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.learnpython.R
import com.ashutosh.learnpython.data.database.entities.CodeTestCase
import com.ashutosh.learnpython.databinding.ItemTestCaseBinding
import com.ashutosh.learnpython.presentation.ui.practice.TestCaseResult

class TestCaseAdapter : ListAdapter<CodeTestCase, TestCaseAdapter.TestCaseViewHolder>(TestCaseDiffCallback()) {

    private var testResults: List<TestCaseResult> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TestCaseViewHolder {
        val binding = ItemTestCaseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TestCaseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TestCaseViewHolder, position: Int) {
        val testCase = getItem(position)
        val result = testResults.find { it.testCase.id == testCase.id }
        holder.bind(testCase, result, position + 1)
    }

    fun updateTestResults(results: List<TestCaseResult>) {
        testResults = results
        notifyDataSetChanged()
    }

    class TestCaseViewHolder(
        private val binding: ItemTestCaseBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(testCase: CodeTestCase, result: TestCaseResult?, testNumber: Int) {
            binding.apply {
                textViewTestCaseNumber.text = "Test Case $testNumber"
                
                // Show input
                if (testCase.input.isNotEmpty()) {
                    textViewInput.text = "Input: ${testCase.input}"
                    textViewInput.visibility = android.view.View.VISIBLE
                } else {
                    textViewInput.visibility = android.view.View.GONE
                }
                
                // Show expected output
                textViewExpectedOutput.text = "Expected: ${testCase.expectedOutput}"
                
                // Show result if available
                if (result != null) {
                    layoutResult.visibility = android.view.View.VISIBLE
                    
                    if (result.passed) {
                        // Test passed
                        imageViewResultIcon.setImageResource(R.drawable.ic_check_circle)
                        imageViewResultIcon.setColorFilter(
                            ContextCompat.getColor(root.context, R.color.success_green)
                        )
                        textViewResultStatus.text = "PASSED"
                        textViewResultStatus.setTextColor(
                            ContextCompat.getColor(root.context, R.color.success_green)
                        )
                        cardTestCase.strokeColor = ContextCompat.getColor(root.context, R.color.success_green)
                        cardTestCase.setCardBackgroundColor(
                            ContextCompat.getColor(root.context, R.color.success_background)
                        )
                        
                        textViewActualOutput.text = "Output: ${result.actualOutput}"
                        textViewActualOutput.setTextColor(
                            ContextCompat.getColor(root.context, R.color.success_text)
                        )
                        
                    } else {
                        // Test failed
                        imageViewResultIcon.setImageResource(R.drawable.ic_cancel)
                        imageViewResultIcon.setColorFilter(
                            ContextCompat.getColor(root.context, R.color.error_red)
                        )
                        textViewResultStatus.text = "FAILED"
                        textViewResultStatus.setTextColor(
                            ContextCompat.getColor(root.context, R.color.error_red)
                        )
                        cardTestCase.strokeColor = ContextCompat.getColor(root.context, R.color.error_red)
                        cardTestCase.setCardBackgroundColor(
                            ContextCompat.getColor(root.context, R.color.error_background)
                        )
                        
                        textViewActualOutput.text = "Your output: ${result.actualOutput}"
                        textViewActualOutput.setTextColor(
                            ContextCompat.getColor(root.context, R.color.error_text)
                        )
                    }
                    
                    // Show execution time
                    textViewExecutionTime.visibility = android.view.View.VISIBLE
                    textViewExecutionTime.text = "Execution time: ${result.executionTime}ms"
                    
                } else {
                    // No result yet - show neutral state
                    layoutResult.visibility = android.view.View.GONE
                    cardTestCase.strokeColor = ContextCompat.getColor(root.context, R.color.card_stroke_normal)
                    cardTestCase.setCardBackgroundColor(
                        ContextCompat.getColor(root.context, R.color.surface)
                    )
                }
                
                // Show description if available
                if (testCase.description.isNotEmpty()) {
                    textViewDescription.text = testCase.description
                    textViewDescription.visibility = android.view.View.VISIBLE
                } else {
                    textViewDescription.visibility = android.view.View.GONE
                }
                
                // Show visibility toggle for long inputs/outputs
                buttonToggleDetails.setOnClickListener {
                    val isExpanded = layoutDetails.visibility == android.view.View.VISIBLE
                    if (isExpanded) {
                        layoutDetails.visibility = android.view.View.GONE
                        buttonToggleDetails.text = "Show Details"
                    } else {
                        layoutDetails.visibility = android.view.View.VISIBLE
                        buttonToggleDetails.text = "Hide Details"
                    }
                }
                
                // Initially collapse details for long content
                val shouldCollapse = testCase.input.length > 50 || 
                                   testCase.expectedOutput.length > 50 ||
                                   (result?.actualOutput?.length ?: 0) > 50
                
                if (shouldCollapse) {
                    buttonToggleDetails.visibility = android.view.View.VISIBLE
                    layoutDetails.visibility = android.view.View.GONE
                } else {
                    buttonToggleDetails.visibility = android.view.View.GONE
                    layoutDetails.visibility = android.view.View.VISIBLE
                }
            }
        }
    }

    private class TestCaseDiffCallback : DiffUtil.ItemCallback<CodeTestCase>() {
        override fun areItemsTheSame(oldItem: CodeTestCase, newItem: CodeTestCase): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CodeTestCase, newItem: CodeTestCase): Boolean {
            return oldItem == newItem
        }
    }
}
