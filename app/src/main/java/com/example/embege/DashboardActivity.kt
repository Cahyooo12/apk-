package com.example.embege

import android.content.Intent
import android.os.Bundle
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val cardCalculator = findViewById<android.view.View>(R.id.cardCalculator)
        val cardPersonal = findViewById<android.view.View>(R.id.cardPersonal)

        cardCalculator.setOnClickListener {
            val intent = Intent(this, calculator::class.java)
            startActivity(intent)
        }

        cardPersonal.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
