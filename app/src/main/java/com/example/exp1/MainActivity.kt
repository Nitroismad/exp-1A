package com.example.exp1

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView: View = findViewById(R.id.main)
        val REC: TextView = findViewById(R.id.REC)
        val ChangeSize: Button = findViewById(R.id.ChangeSize)
        val ChangeColour: Button = findViewById(R.id.ChangeColour)
        val ChangeBackGround: Button = findViewById(R.id.ChangeBackGround)

        var size = 10f
        ChangeSize.setOnClickListener {
            REC.textSize = size
            size += 10f
            REC.setTextColor(Color.RED)
        }

        ChangeColour.setOnClickListener {
            REC.setTextColor(ContextCompat.getColor(this, R.color.purple))
        }

        ChangeBackGround.setOnClickListener {
            mainView.setBackgroundColor(Color.BLACK)
        }

        REC.text = getString(R.string.rec)
        REC.textAlignment = TextView.TEXT_ALIGNMENT_CENTER

        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}