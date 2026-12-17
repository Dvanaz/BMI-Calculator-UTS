package com.example.bmicalculatoruts

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var spStatus: Spinner
    private lateinit var btnLogin: Button
    private lateinit var btnReset: Button
    private lateinit var tvRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        spStatus = findViewById(R.id.spStatus)
        btnLogin = findViewById(R.id.btnLogin)
        btnReset = findViewById(R.id.btnReset)
        tvRegister = findViewById(R.id.tvRegister)

        // Pilihan status
        val statusList = arrayOf("Pilih Status", "Admin", "User")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            statusList
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spStatus.adapter = adapter

        // Tombol Login
        btnLogin.setOnClickListener {

            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString()
            val status = spStatus.selectedItem.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Username dan password harus diisi",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (status == "Pilih Status") {
                Toast.makeText(
                    this,
                    "Silakan pilih status terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val loginValid =
                    (username == "admin" &&
                            password == "admin123" &&
                            status == "Admin") ||
                            (username == "user" &&
                                    password == "user123" &&
                                    status == "User")

                if (loginValid) {

                    val intent = Intent(
                        this,
                        DashboardActivity::class.java
                    )

                    intent.putExtra("USERNAME", username)
                    intent.putExtra("STATUS", status)

                    startActivity(intent)
                    finish()

                } else {
                    Toast.makeText(
                        this,
                        "Username, password, atau status salah",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // Tombol Reset
        btnReset.setOnClickListener {
            etUsername.text.clear()
            etPassword.text.clear()
            spStatus.setSelection(0)

            Toast.makeText(
                this,
                "Form berhasil direset",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Informasi pendaftaran
        tvRegister.setOnClickListener {
            Toast.makeText(
                this,
                "Fitur pendaftaran akan dibuat selanjutnya",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
