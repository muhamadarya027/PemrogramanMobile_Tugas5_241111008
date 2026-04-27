package com.example.muhammadarya

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        
        // Mengambil nama dari intent activity jika ada
        val name = activity?.intent?.getStringExtra("USERNAME") ?: "Muhammad Arya"
        view.findViewById<TextView>(R.id.tvProfileName).text = name
        
        return view
    }
}