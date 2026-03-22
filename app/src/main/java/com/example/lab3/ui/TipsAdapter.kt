package com.example.lab3.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lab3.R
import com.example.lab3.model.Tip

class TipsAdapter(private val tips: List<Tip>, private val onClick: (Tip) -> Unit) :
    RecyclerView.Adapter<TipsAdapter.TipViewHolder>() {

    class TipViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val day: TextView = view.findViewById(R.id.tvDay)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val img: ImageView = view.findViewById(R.id.ivImage)
        val shortDesc: TextView = view.findViewById(R.id.tvShortDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(v)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        val context = holder.itemView.context
        holder.day.text = context.getString(R.string.day_label, tip.dayNumber)
        holder.title.text = context.getString(tip.titleResId)
        holder.shortDesc.text = context.getString(tip.shortDescResId)
        holder.img.setImageResource(tip.imageResId)
        holder.itemView.setOnClickListener { onClick(tip) }
    }

    override fun getItemCount() = tips.size
}