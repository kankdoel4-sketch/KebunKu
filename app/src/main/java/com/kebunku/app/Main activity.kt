package com.kebunku.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnJadiPetani = findViewById<Button>(R.id.btnJadiPetani)
        btnJadiPetani.setOnClickListener {
            val intent = Intent(this, DaftarPetaniActivity::class.java)
            startActivity(intent)
        }
    }
}
