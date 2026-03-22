package com.example.lab3.data

import android.content.Context
import com.example.lab3.R
import com.example.lab3.model.Tip

class TipRepository(private val context: Context) {
    fun getTips(): List<Tip> {
        val list = mutableListOf<Tip>()

        for (i in 1..30) {
            val imageName = "img_$i"
            val imageResId = context.resources.getIdentifier(
                imageName,
                "drawable",
                context.packageName
            ).let { id ->
                if (id != 0) id else R.drawable.ic_launcher_background
            }
            val titleId = context.resources.getIdentifier("t$i", "string", context.packageName)
            val shortId = context.resources.getIdentifier("s$i", "string", context.packageName)
            val fullId = context.resources.getIdentifier("f$i", "string", context.packageName)

            list.add(Tip(
                dayNumber = i,
                titleResId = titleId,
                shortDescResId = shortId,
                fullDescResId = fullId,
                imageResId = imageResId
            ))
        }
        return list
    }
}