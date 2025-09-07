package com.ashutosh.learnpython.presentation.ui.lesson.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.learnpython.databinding.ItemCodeExampleBinding

class CodeExampleAdapter : ListAdapter<String, CodeExampleAdapter.CodeExampleViewHolder>(CodeExampleDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CodeExampleViewHolder {
        val binding = ItemCodeExampleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CodeExampleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CodeExampleViewHolder, position: Int) {
        holder.bind(getItem(position), position + 1)
    }

    class CodeExampleViewHolder(
        private val binding: ItemCodeExampleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(codeExample: String, exampleNumber: Int) {
            binding.apply {
                textViewExampleTitle.text = "Example $exampleNumber"
                
                // For now, display as plain text with monospace font
                // In a real app, you might use a syntax highlighting library
                textViewCodeContent.text = codeExample
                textViewCodeContent.typeface = android.graphics.Typeface.MONOSPACE
                
                // Add copy button functionality
                buttonCopyCode.setOnClickListener {
                    val clipboard = root.context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) 
                        as android.content.ClipboardManager
                    val clip = android.content.ClipData.newPlainText("Code Example", codeExample)
                    clipboard.setPrimaryClip(clip)
                    
                    // Show toast
                    android.widget.Toast.makeText(
                        root.context,
                        "Code copied to clipboard",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
                
                // Add expand/collapse functionality for long code
                if (codeExample.lines().size > 10) {
                    buttonExpandCode.visibility = android.view.View.VISIBLE
                    var isExpanded = false
                    
                    fun updateCodeDisplay() {
                        if (isExpanded) {
                            textViewCodeContent.text = codeExample
                            buttonExpandCode.text = "Show Less"
                        } else {
                            val preview = codeExample.lines().take(10).joinToString("\n") + "\n..."
                            textViewCodeContent.text = preview
                            buttonExpandCode.text = "Show More"
                        }
                    }
                    
                    updateCodeDisplay()
                    
                    buttonExpandCode.setOnClickListener {
                        isExpanded = !isExpanded
                        updateCodeDisplay()
                    }
                } else {
                    buttonExpandCode.visibility = android.view.View.GONE
                }
            }
        }
    }

    private class CodeExampleDiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}
