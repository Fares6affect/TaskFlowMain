package com.example.taskflowmain.main.ui

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskflowmain.R
import com.example.taskflowmain.main.domain.Country
import com.google.android.material.imageview.ShapeableImageView

class CountriesViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    private val image: ShapeableImageView
    private val text: TextView

    init {
        image=itemView.findViewById(R.id.image)
        text=itemView.findViewById(R.id.text)
    }

    fun bind(model: Country){
        image.setImageResource(
            itemView.context.resources.getIdentifier(
                model.src,
                "drawable",
                itemView.context.packageName
            )
        )
        text.text = model.name
    }
}