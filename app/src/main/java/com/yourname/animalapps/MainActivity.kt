package com.yourname.animalapps

import android.os.Bundle
import android.app.Activity
import android.widget.Button
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val card1 = findViewById<ConstraintLayout>(R.id.card1)
        val card2 = findViewById<ConstraintLayout>(R.id.card2)
        val card3 = findViewById<ConstraintLayout>(R.id.card3)
        val selectButton = findViewById<Button>(R.id.selectButton)

        card1.setOnClickListener {
            Toast.makeText(this, "Lion Selected!", Toast.LENGTH_SHORT).show()
        }

        card2.setOnClickListener {
            Toast.makeText(this, "Penguin Selected!", Toast.LENGTH_SHORT).show()
        }

        card3.setOnClickListener {
            Toast.makeText(this, "Elephant Selected!", Toast.LENGTH_SHORT).show()
        }

        selectButton.setOnClickListener {
            Toast.makeText(this, "Habitat Selected!", Toast.LENGTH_SHORT).show()
        }
    }
}