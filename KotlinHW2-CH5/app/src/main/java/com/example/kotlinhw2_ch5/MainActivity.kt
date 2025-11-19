package com.example.kotlinhw2_ch5

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        setupWindowInsets()
        setupViewPager()

        log("onCreate")
    }

    override fun onRestart() {
        super.onRestart()
        log("onRestart")
    }

    override fun onStart() {
        super.onStart()
        log("onStart")
    }

    override fun onResume() {
        super.onResume()
        log("onResume")
    }

    override fun onPause() {
        super.onPause()
        log("onPause")
    }

    override fun onStop() {
        super.onStop()
        log("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        log("onDestroy")
    }

    /**
     * 設定系統狀態列與導航列的 insets，避免畫面被遮住
     */
    private fun setupWindowInsets() {
        val rootView = findViewById<ViewPager2>(R.id.viewPager2).rootView
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }

    /**
     * 初始化 ViewPager2 與 Adapter
     */
    private fun setupViewPager() {
        viewPager = findViewById(R.id.viewPager2)
        viewPager.adapter = ViewPagerAdapter(supportFragmentManager, lifecycle)
        // 預先載入鄰近的頁面，減少切換延遲
        viewPager.offscreenPageLimit = 1
    }

    private fun log(method: String) {
        Log.d(TAG, method)
    }

    companion object {
        private const val TAG = "MainActivity"
    }
}
