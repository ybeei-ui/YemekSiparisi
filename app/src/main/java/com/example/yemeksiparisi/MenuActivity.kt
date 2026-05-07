package com.example.yemeksiparisi

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {

    private var toplamTutar = 0.0
    private lateinit var tvSepetTutar: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val tvHosgeldin: TextView = findViewById(R.id.tvHosgeldin)
        val btnCikisYap: Button = findViewById(R.id.btnCikisYap)
        val btnTemizle: Button = findViewById(R.id.btnTemizle)
        val btnSiparisVer: Button = findViewById(R.id.btnSiparisVer)
        val rvYemekler: RecyclerView = findViewById(R.id.rvYemekler)
        tvSepetTutar = findViewById(R.id.tvSepetTutar)

        val ayarlar = getSharedPreferences("KullaniciBilgileri", Context.MODE_PRIVATE)
        val kullaniciAdi = ayarlar.getString("isim", "Müşteri")
        tvHosgeldin.text = "Selam, $kullaniciAdi!"

        // Görev 2: Çıkış Yap
        btnCikisYap.setOnClickListener {
            ayarlar.edit().remove("isim").apply()
            finish()
        }

        // Görev 4: Sepeti Temizle
        btnTemizle.setOnClickListener {
            toplamTutar = 0.0
            tvSepetTutar.text = "Toplam: 0.0 TL"
            Toast.makeText(this, "Sepet boşaltıldı", Toast.LENGTH_SHORT).show()
        }

        // Görev 1: Menü Genişletme (Yeni ürünler eklendi)
        val menumuz = listOf(
            Yemek("Karışık Pizza", 180.0, R.drawable.pizza),
            Yemek("Gurme Burger", 150.0, R.drawable.burger),
            Yemek("Adana Kebap", 220.0, R.drawable.kebap),
            Yemek("Patates Kızartması", 60.0, R.drawable.pata),
            Yemek("Kola", 35.0, R.drawable.coke),
            Yemek("Künefe", 85.0, R.drawable.kunefe), // Yeni
            Yemek("Ayran", 20.0, R.drawable.ayran) // Yeni
        )

        rvYemekler.layoutManager = LinearLayoutManager(this)
        rvYemekler.adapter = YemekAdapter(menumuz) { secilenYemek ->
            toplamTutar += secilenYemek.fiyat
            tvSepetTutar.text = "Toplam: $toplamTutar TL"
        }

        // Görev 3 & 5: Minimum Tutar ve Kayıt
        btnSiparisVer.setOnClickListener {
            if (toplamTutar >= 100.0) {
                Toast.makeText(this, "Sipariş alındı: $toplamTutar TL", Toast.LENGTH_LONG).show()

                // Görev 5: Son siparişi kaydet
                ayarlar.edit().putFloat("SonSiparisTutari", toplamTutar.toFloat()).apply()

                toplamTutar = 0.0
                tvSepetTutar.text = "Toplam: 0.0 TL"
            } else if (toplamTutar > 0) {
                // Görev 3
                Toast.makeText(this, "Minimum sipariş tutarı 100 TL'dir!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Sepetiniz boş!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}