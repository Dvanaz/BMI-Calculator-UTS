package com.example.bmicalculatoruts

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnStartBMI = findViewById<Button>(R.id.btnStartBMI)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val btnHistory = findViewById<Button>(R.id.btnHistory)

        val username = intent.getStringExtra("USERNAME") ?: "User"
        val status = intent.getStringExtra("STATUS") ?: "User"

        // Menampilkan informasi pengguna yang login
        tvWelcome.text = "Selamat datang, $username ($status)!"

        // Tombol riwayat hanya muncul untuk Admin
        btnHistory.visibility = if (status == "Admin") {
            View.VISIBLE
        } else {
            View.GONE
        }

        // Tombol mulai menghitung BMI
        btnStartBMI.setOnClickListener {
            val intent = Intent(this, BMICalculatorActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }

        // Tombol melihat riwayat BMI khusus Admin
        btnHistory.setOnClickListener {
            if (status == "Admin") {
                val intent = Intent(this, HistoryActivity::class.java)
                intent.putExtra("STATUS", status)
                startActivity(intent)
            }
        }

        // Tombol logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
