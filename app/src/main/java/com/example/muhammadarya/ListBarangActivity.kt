package com.example.muhammadarya

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListBarangActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        findViewById<TextView>(R.id.tvListTitle).text = "Daftar Barang"

        val rvItems = findViewById<RecyclerView>(R.id.rvItems)
        rvItems.layoutManager = LinearLayoutManager(this)

        val dataBarang = listOf(
            Item("Laptop", "Laptop gaming performa tinggi"),
            Item("Mouse", "Mouse wireless ergonomis"),
            Item("Keyboard", "Keyboard mekanik RGB"),
            Item("Monitor", "Monitor 4K Ultra HD"),
            Item("Headset", "Headset gaming dengan noise cancelling")
        )

        val adapter = ItemAdapter(dataBarang)
        rvItems.adapter = adapter
    }
}