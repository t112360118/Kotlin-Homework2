package com.example.kotlinhw2_ch4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvMeal: TextView
    private lateinit var btnChoice: Button

    // 負責接收 SecActivity 回傳結果
    private val startOrderActivity =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            handleOrderResult(result)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        setupWindowInsets()
        initViews()
        setupListeners()
    }

    private fun setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initViews() {
        tvMeal = findViewById(R.id.tvMeal)
        btnChoice = findViewById(R.id.btnChoice)
    }

    private fun setupListeners() {
        btnChoice.setOnClickListener {
            val intent = Intent(this, SecActivity::class.java)
            startOrderActivity.launch(intent)
        }
    }

    private fun handleOrderResult(result: ActivityResult) {
        if (result.resultCode != Activity.RESULT_OK) return

        val data = result.data ?: return

        val drink = data.getStringExtra(SecActivity.EXTRA_DRINK) ?: ""
        val sugar = data.getStringExtra(SecActivity.EXTRA_SUGAR) ?: ""
        val ice = data.getStringExtra(SecActivity.EXTRA_ICE) ?: ""

        tvMeal.text = """
            飲料：$drink

            甜度：$sugar

            冰塊：$ice
        """.trimIndent()
    }
}
