package com.example.lab3.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab3.R

class MainActivity : AppCompatActivity() {
    private val viewModel: TipsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.recyclerView)
        rv.layoutManager = LinearLayoutManager(this)

        viewModel.tips.observe(this) { data ->
            rv.adapter = TipsAdapter(data) { tip ->
                val intent = Intent(this, DetailActivity::class.java).apply {
                    putExtra("DAY", tip.dayNumber)
                    putExtra("TITLE_ID", tip.titleResId)
                    putExtra("DESC_ID", tip.fullDescResId)
                    putExtra("IMG_ID", tip.imageResId)
                }
                startActivity(intent)
            }
        }
    }
}