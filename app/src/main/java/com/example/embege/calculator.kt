package com.example.embege

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat

class calculator : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculator)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        window.statusBarColor = android.graphics.Color.parseColor("#F8FAFC")
        androidx.core.view.WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true

        val inputNumber1 = findViewById<EditText>(R.id.editTextNumber)
        val inputNumber2 = findViewById<EditText>(R.id.editTextNumber2)
        val buttonPlus = findViewById<Button>(R.id.button2)
        val buttonMinus = findViewById<Button>(R.id.button3)
        val buttonMultiply = findViewById<Button>(R.id.button4)
        val buttonDivide = findViewById<Button>(R.id.button5)
        val textResult = findViewById<TextView>(R.id.textView8)

        var number1 = 0.0
        var number2 = 0.0
        var result = 0.0

        val decimalFormat = DecimalFormat("#.##")

        buttonPlus.setOnClickListener {
            number1 = inputNumber1.text.toString().toDoubleOrNull() ?: 0.0
            number2 = inputNumber2.text.toString().toDoubleOrNull() ?: 0.0
            result = number1 + number2
            textResult.text = decimalFormat.format(result)
        }

        buttonMinus.setOnClickListener {
            number1 = inputNumber1.text.toString().toDoubleOrNull() ?: 0.0
            number2 = inputNumber2.text.toString().toDoubleOrNull() ?: 0.0
            result = number1 - number2
            textResult.text = decimalFormat.format(result)
        }

        buttonMultiply.setOnClickListener {
            number1 = inputNumber1.text.toString().toDoubleOrNull() ?: 0.0
            number2 = inputNumber2.text.toString().toDoubleOrNull() ?: 0.0
            result = number1 * number2
            textResult.text = decimalFormat.format(result)
        }

        buttonDivide.setOnClickListener {
            number1 = inputNumber1.text.toString().toDoubleOrNull() ?: 0.0
            number2 = inputNumber2.text.toString().toDoubleOrNull() ?: 0.0
            result = if (number2 != 0.0) number1 / number2 else 0.0
            textResult.text = decimalFormat.format(result)
        }
    }
}