package com.example.kotlinhw2_ch5

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

/**
 * 負責提供 ViewPager2 所需的 Fragment
 */
class ViewPagerAdapter(
    fragmentManager: FragmentManager,
    lifecycle: Lifecycle
) : FragmentStateAdapter(fragmentManager, lifecycle) {

    override fun getItemCount(): Int = PAGE_COUNT

    override fun createFragment(position: Int): Fragment =
        when (position) {
            PAGE_FIRST -> FirstFragment()
            PAGE_SECOND -> SecondFragment()
            PAGE_THIRD -> ThirdFragment()
            else -> error("Invalid page index: $position")
        }

    companion object {
        private const val PAGE_COUNT = 3
        private const val PAGE_FIRST = 0
        private const val PAGE_SECOND = 1
        private const val PAGE_THIRD = 2
    }
}
