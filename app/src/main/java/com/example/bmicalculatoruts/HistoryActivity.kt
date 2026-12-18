package com.example.bmicalculatoruts

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        // Memeriksa status pengguna
        val status = intent.getStringExtra("STATUS")

        // Hanya Admin yang boleh membuka riwayat
        if (status != "Admin") {
            finish()
            return
        }

        val tvHistory = findViewById<TextView>(R.id.tvHistory)
        val btnBack = findViewById<Button>(R.id.btnBackHistory)

        // Mengambil data riwayat BMI
        val preferences = getSharedPreferences(
            "BMI_HISTORY",
            MODE_PRIVATE
        )

        val historyString = preferences.getString("history", "[]")
        val historyArray = JSONArray(historyString)

        val result = StringBuilder()

        // Memeriksa apakah riwayat masih kosong
        if (historyArray.length() == 0) {

            result.append("Belum ada riwayat perhitungan BMI.")

        } else {

            // Menampilkan riwayat dari yang terbaru
            for (i in historyArray.length() - 1 downTo 0) {

                val item = historyArray.getJSONObject(i)

                result.append("Riwayat ${historyArray.length() - i}\n")
                result.append("Pengguna: ${item.getString("username")}\n")
                result.append("Berat: ${item.getString("weight")} kg\n")
                result.append("Tinggi: ${item.getString("height")} cm\n")
                result.append("BMI: ${item.getString("bmi")}\n")
                result.append("Kategori: ${item.getString("category")}\n")
                result.append("--------------------------------\n\n")
            }
        }

        // Menampilkan seluruh riwayat
        tvHistory.text = result.toString()

        // Tombol kembali ke Dashboard
        btnBack.setOnClickListener {
            finish()
        }
    }
}
