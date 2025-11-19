package com.example.kotlinhw2_ch6

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    // AlertDialog 用的選項
    private val dialogItems = arrayOf("選項 1", "選項 2", "選項 3", "選項 4", "選項 5")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        setupEdgeToEdge()
        setupButtons()
    }

    /**
     * 設定全螢幕（Edge-to-edge）時的安全邊界
     */
    private fun setupEdgeToEdge() {
        val rootView: View = findViewById(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * 綁定按鈕並設定點擊事件
     */
    private fun setupButtons() {
        val toastButton = findViewById<Button>(R.id.btnToast)
        val snackBarButton = findViewById<Button>(R.id.btnSnackBar)
        val dialogButton1 = findViewById<Button>(R.id.btnDialog1)
        val dialogButton2 = findViewById<Button>(R.id.btnDialog2)
        val dialogButton3 = findViewById<Button>(R.id.btnDialog3)

        toastButton.setOnClickListener {
            showToast("預設 Toast")
        }

        snackBarButton.setOnClickListener { view ->
            showActionSnackBar(view)
        }

        dialogButton1.setOnClickListener {
            showButtonAlertDialog()
        }

        dialogButton2.setOnClickListener {
            showListAlertDialog()
        }

        dialogButton3.setOnClickListener {
            showSingleChoiceAlertDialog()
        }
    }

    /**
     * 顯示一般 Toast
     */
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    /**
     * 顯示帶按鈕的 Snackbar
     */
    private fun showActionSnackBar(anchorView: View) {
        Snackbar.make(anchorView, "按鈕式 Snackbar", Snackbar.LENGTH_SHORT)
            .setAction("按鈕") {
                showToast("已回應")
            }
            .show()
    }

    /**
     * 顯示三個按鈕的 AlertDialog
     */
    private fun showButtonAlertDialog() {
        AlertDialog.Builder(this)
            .setTitle("按鈕式 AlertDialog")
            .setMessage("AlertDialog 內容")
            .setNeutralButton("左按鈕") { _, _ ->
                showToast("左按鈕")
            }
            .setNegativeButton("中按鈕") { _, _ ->
                showToast("中按鈕")
            }
            .setPositiveButton("右按鈕") { _, _ ->
                showToast("右按鈕")
            }
            .show()
    }

    /**
     * 顯示列表式 AlertDialog
     */
    private fun showListAlertDialog() {
        AlertDialog.Builder(this)
            .setTitle("列表式 AlertDialog")
            .setItems(dialogItems) { _, index ->
                showToast("你選的是 ${dialogItems[index]}")
            }
            .show()
    }

    /**
     * 顯示單選式 AlertDialog
     */
    private fun showSingleChoiceAlertDialog() {
        var selectedIndex = 0

        AlertDialog.Builder(this)
            .setTitle("單選式 AlertDialog")
            .setSingleChoiceItems(dialogItems, selectedIndex) { _, index ->
                selectedIndex = index
            }
            .setPositiveButton("確定") { _, _ ->
                showToast("你選的是 ${dialogItems[selectedIndex]}")
            }
            .show()
    }
}
