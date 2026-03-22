package com.example.lab3.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.lab3.R

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val day = intent.getIntExtra("DAY", 1)
        val titleId = intent.getIntExtra("TITLE_ID", 0)
        val descId = intent.getIntExtra("DESC_ID", 0)
        val imgId = intent.getIntExtra("IMG_ID", 0)

        findViewById<TextView>(R.id.tvDetDay).text = getString(R.string.day_label, day)
        findViewById<TextView>(R.id.tvDetTitle).text = getString(titleId)
        findViewById<TextView>(R.id.tvDetFull).text = getString(descId)
        findViewById<ImageView>(R.id.ivDetImg).setImageResource(imgId)
        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}