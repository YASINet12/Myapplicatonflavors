package com.example.flavorapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val flavorNameText: TextView = findViewById(R.id.flavorName)

        val flavor = BuildConfig.FLAVOR

        // Afficher le nom et la couleur selon le flavor actif
        supportActionBar?.title = when (flavor) {
            "vanillaflavor" -> "Glace Vanille "
            "chocolatflavor" -> "Glace Chocolat "
            "strawberryflavor" -> "Glace Fraise "
            else -> "Mon Application"
        }

        flavorNameText.text = supportActionBar?.title
    }
}
