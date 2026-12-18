
package com.example.bmicalculatoruts

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale

class BMICalculatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bmi)

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)

        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnReset = findViewById<Button>(R.id.btnResetBMI)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val tvBMI = findViewById<TextView>(R.id.tvBMI)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)

        // Mengambil username dari akun yang login
        val username = intent.getStringExtra("USERNAME") ?: "User"

        // Fungsi menghitung BMI
        btnCalculate.setOnClickListener {

            val weight = etWeight.text.toString().toDoubleOrNull()
            val height = etHeight.text.toString().toDoubleOrNull()

            if (weight == null || height == null ||
                weight <= 0 || height <= 0) {

                Toast.makeText(
                    this,
                    "Masukkan berat dan tinggi badan dengan benar",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            if (weight > 500 || height !in 50.0..300.0) {
                Toast.makeText(
                    this,
                    "Periksa kembali berat atau tinggi badan",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Menghitung BMI
            val heightMeter = height / 100
            val bmi = weight / (heightMeter * heightMeter)

            val category: String
            val description: String

            // Menentukan kategori BMI
            when {
                bmi < 18.5 -> {
                    category = "Berat Badan Kurang"
                    description = "Berat badan Anda berada di bawah rentang normal."
                }

                bmi < 25 -> {
                    category = "Berat Badan Normal"
                    description = "Berat badan Anda berada dalam rentang normal."
                }

                bmi < 30 -> {
                    category = "Berat Badan Berlebih"
                    description = "Berat badan Anda berada di atas rentang normal."
                }

                else -> {
                    category = "Obesitas"
                    description = "Hasil BMI Anda termasuk kategori obesitas."
                }
            }

            val bmiResult = String.format(Locale.US, "%.1f", bmi)

            // Menampilkan hasil BMI
            tvBMI.text = bmiResult
            tvCategory.text = "Kategori: $category"
            tvDescription.text = description

            // Menyimpan hasil perhitungan ke riwayat
            val preferences = getSharedPreferences(
                "BMI_HISTORY",
                MODE_PRIVATE
            )

            val historyString = preferences.getString("history", "[]")
            val historyArray = JSONArray(historyString)

            val historyItem = JSONObject()
            historyItem.put("username", username)
            historyItem.put("weight", weight.toString())
            historyItem.put("height", height.toString())
            historyItem.put("bmi", bmiResult)
            historyItem.put("category", category)

            historyArray.put(historyItem)

            preferences.edit()
                .putString("history", historyArray.toString())
                .apply()

            Toast.makeText(
                this,
                "Hasil BMI berhasil disimpan",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Fungsi Reset
        btnReset.setOnClickListener {
            etWeight.text.clear()
            etHeight.text.clear()

            tvBMI.text = "--"
            tvCategory.text = "Kategori: --"
            tvDescription.text =
                "Masukkan berat dan tinggi badan untuk melihat hasil."
        }

        // Fungsi kembali ke Dashboard
        btnBack.setOnClickListener {
            finish()
        }
    }
}
