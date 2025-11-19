package com.example.kotlinhw2_ch5

/**
 * 第一頁 Fragment
 * - 主要功能：顯示 fragment_first 版面
 * - 生命週期 Log 由 BaseLoggingFragment 統一處理
 */
class FirstFragment : BaseLoggingFragment(TAG, R.layout.fragment_first) {

    companion object {
        private const val TAG = "FirstFragment"
    }
}
