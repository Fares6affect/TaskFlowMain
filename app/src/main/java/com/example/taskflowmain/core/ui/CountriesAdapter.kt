package com.example.taskflowmain.core.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.taskflowmain.R
import com.example.taskflowmain.main.domain.Country
import com.example.taskflowmain.main.ui.CountriesViewHolder

class CountriesAdapter(
    private val countries: List<Country>,
    private val viewType: RecyclerViewCountryElement,
    private val onItemClick: (Country) -> Unit
) : RecyclerView.Adapter<CountriesViewHolder>() {

    companion object {
        const val TYPE_MAIN = 0
        const val TYPE_FAVORITE = 1
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountriesViewHolder {
        val type = when(viewType){
            TYPE_MAIN -> R.layout.main_country_view
            else -> R.layout.favorite_country_view
        }
        val view = LayoutInflater.from(parent.context).inflate(type, parent, false)
        return CountriesViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountriesViewHolder, position: Int) {
        holder.bind(countries[position])
    }

    override fun getItemCount() = countries.size

}