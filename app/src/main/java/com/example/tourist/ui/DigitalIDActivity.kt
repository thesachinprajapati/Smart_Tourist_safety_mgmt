package com.example.tourist.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tourist.databinding.ActivityDigitalIdBinding
import com.example.tourist.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class DigitalIDActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDigitalIdBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDigitalIdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        loadUserData()
    }

    private fun loadUserData() {
        val userId = auth.currentUser?.uid ?: return
        database.getReference("users").child(userId).get().addOnSuccessListener { snapshot ->
            val user = snapshot.getValue(User::class.java)
            user?.let {
                binding.tvIDHash.text = "ID Hash: ${it.digitalId}"
                binding.tvUserDetails.text = "Name: ${it.name}\nEmail: ${it.email}\nPhone: ${it.phone}"
                // In a real app, generate a QR code from the digitalId hash here
            }
        }
    }
}
