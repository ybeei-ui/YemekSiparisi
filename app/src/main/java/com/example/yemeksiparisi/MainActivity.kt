package com.example.yemeksiparisi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etKullaniciAdi: EditText = findViewById(R.id.etKullaniciAdi)
        val btnGiris: Button = findViewById(R.id.btnGiris)
        val tvSonSiparis: TextView = findViewById(R.id.tvSonSiparis)

        val ayarlar = getSharedPreferences("KullaniciBilgileri", Context.MODE_PRIVATE)
        val kayitliIsim = ayarlar.getString("isim", "")

        // Görev 5: Son siparişi oku ve göster
        val sonTutar = ayarlar.getFloat("SonSiparisTutari", 0.0f)
        if (sonTutar > 0) {
            tvSonSiparis.text = "Son siparişiniz: $sonTutar TL"
        }

        if (kayitliIsim != "") {
            etKullaniciAdi.setText(kayitliIsim)
        }

        btnGiris.setOnClickListener {
            val girilenIsim = etKullaniciAdi.text.toString()
            if (girilenIsim.isNotEmpty()) {
                ayarlar.edit().putString("isim", girilenIsim).apply()
                startActivity(Intent(this, MenuActivity::class.java))
            } else {
                Toast.makeText(this, "Lütfen bir isim girin!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}