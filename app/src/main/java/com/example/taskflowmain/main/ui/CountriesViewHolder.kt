package com.example.taskflowmain.main.ui

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.taskflowmain.R
import com.example.taskflowmain.main.domain.Country
import com.google.android.material.imageview.ShapeableImageView

class CountriesViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    private val image: ShapeableImageView
    private val city: TextView
    private val country: TextView?
    private val isVisited: ImageView?


    init {
        image=itemView.findViewById(R.id.image)
        city=itemView.findViewById(R.id.city)
        country=itemView.findViewById(R.id.country)
        isVisited=itemView.findViewById(R.id.is_visited)
    }

    fun bind(model: Country){
        image.setImageResource(
            itemView.context.resources.getIdentifier(
                model.src,
                "drawable",
                itemView.context.packageName
            )
        )
        city.text = model.city
        country?.text=model.country
        isVisited?.imageTintList= ColorStateList.valueOf(
            if(model.isVisited)
                    Color.GREEN
                else
                    Color.GREEN
        )
    }
}