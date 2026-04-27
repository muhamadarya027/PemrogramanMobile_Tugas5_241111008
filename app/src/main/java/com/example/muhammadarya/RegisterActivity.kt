package com.example.muhammadarya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etNamaLengkap = findViewById<EditText>(R.id.etNamaLengkap)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etNomorTelepon = findViewById<EditText>(R.id.etNomorTelepon)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etKonfirmasiPassword = findViewById<EditText>(R.id.etKonfirmasiPassword)
        val rgJenisKelamin = findViewById<RadioGroup>(R.id.rgJenisKelamin)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)

        btnDaftar.setOnClickListener {
            val nama = etNamaLengkap.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val telepon = etNomorTelepon.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val konfirmasiPassword = etKonfirmasiPassword.text.toString().trim()
            val selectedGenderId = rgJenisKelamin.checkedRadioButtonId

            if (nama.isEmpty() || email.isEmpty() || telepon.isEmpty() || password.isEmpty() || konfirmasiPassword.isEmpty()) {
                Toast.makeText(this, "Semua field tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else if (selectedGenderId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin", Toast.LENGTH_SHORT).show()
            } else if (password != konfirmasiPassword) {
                Toast.makeText(this, "Password dan Konfirmasi Password harus sama", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Registrasi sukses", Toast.LENGTH_SHORT).show()
                
                // Setelah sukses, pindah ke MainActivity (Halaman Utama)
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("USERNAME", nama)
                startActivity(intent)
                finish() // Menutup halaman register agar tidak bisa kembali dengan tombol back
            }
        }
    }
}