package com.ashutosh.learnpython.presentation.adapters

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.ashutosh.learnpython.presentation.interview.InterviewBookmarksFragment
import com.ashutosh.learnpython.presentation.interview.InterviewCategoriesFragment
import com.ashutosh.learnpython.presentation.interview.InterviewQuestionsFragment

class InterviewPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> InterviewCategoriesFragment()
            1 -> InterviewQuestionsFragment()
            2 -> InterviewBookmarksFragment()
            else -> throw IllegalStateException("Invalid position: $position")
        }
    }
}
