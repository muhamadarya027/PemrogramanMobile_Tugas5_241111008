package com.example.muhammadarya

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListKategoriActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        findViewById<TextView>(R.id.tvListTitle).text = "Daftar Kategori"

        val rvItems = findViewById<RecyclerView>(R.id.rvItems)
        rvItems.layoutManager = LinearLayoutManager(this)

        val dataKategori = listOf(
            Item("Elektronik", "Perangkat elektronik dan gadget"),
            Item("Perabotan", "Kebutuhan rumah tangga"),
            Item("Pakaian", "Pakaian pria dan wanita"),
            Item("Makanan", "Makanan dan minuman ringan"),
            Item("Olahraga", "Alat dan perlengkapan olahraga")
        )

        val adapter = ItemAdapter(dataKategori)
        rvItems.adapter = adapter
    }
}