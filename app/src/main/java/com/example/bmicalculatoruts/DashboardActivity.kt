package com.example.bmicalculatoruts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Menghubungkan komponen
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnStartBMI = findViewById<Button>(R.id.btnStartBMI)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Mengambil data dari halaman Login
        val username = intent.getStringExtra("USERNAME") ?: "User"
        val status = intent.getStringExtra("STATUS") ?: "User"

        // Menampilkan ucapan selamat datang
        tvWelcome.text = "Selamat datang, $username ($status)!"

        // Tombol mulai menghitung BMI
        btnStartBMI.setOnClickListener {
            val intent = Intent(
                this,
                BMICalculatorActivity::class.java
            )
            startActivity(intent)
        }

        // Tombol Logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
