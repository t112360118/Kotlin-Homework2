package com.example.kotlinhw2_ch4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecActivity : AppCompatActivity() {

    private lateinit var edDrink: TextView   // 若實際是 EditText，型別可改為 EditText
    private lateinit var rgSugar: RadioGroup
    private lateinit var rgIce: RadioGroup
    private lateinit var btnSend: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sec)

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
        edDrink = findViewById(R.id.edDrink)
        rgSugar = findViewById(R.id.rgSugar)
        rgIce = findViewById(R.id.rgIce)
        btnSend = findViewById(R.id.btnSend)
    }

    private fun setupListeners() {
        btnSend.setOnClickListener {
            val drinkName = edDrink.text.toString().trim()

            if (drinkName.isEmpty()) {
                Toast.makeText(this, "請輸入飲料名稱", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sugarText = getCheckedRadioText(rgSugar)
            val iceText = getCheckedRadioText(rgIce)

            if (sugarText == null || iceText == null) {
                Toast.makeText(this, "請選擇甜度與冰塊", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultBundle = bundleOf(
                EXTRA_DRINK to drinkName,
                EXTRA_SUGAR to sugarText,
                EXTRA_ICE to iceText
            )

            val resultIntent = Intent().putExtras(resultBundle)
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }

    private fun getCheckedRadioText(group: RadioGroup): String? {
        val checkedId = group.checkedRadioButtonId
        if (checkedId == -1) return null
        val radio = group.findViewById<RadioButton>(checkedId)
        return radio.text.toString()
    }

    companion object {
        const val EXTRA_DRINK = "drink"
        const val EXTRA_SUGAR = "sugar"
        const val EXTRA_ICE = "ice"
    }
}
