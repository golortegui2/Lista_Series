package com.example.lista_series

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SeriesAdapter(private val seriesList: ArrayList<Serie>) :
    RecyclerView.Adapter<SeriesAdapter.SerieViewHolder>() {

    class SerieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.textViewNombre)
        val episodios: TextView = itemView.findViewById(R.id.textViewEpisodios)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SerieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_serie, parent, false)
        return SerieViewHolder(view)
    }

    override fun onBindViewHolder(holder: SerieViewHolder, position: Int) {
        val serie = seriesList[position]
        holder.nombre.text = serie.nombre
        holder.episodios.text = "Episodios: ${serie.episodios}"
    }

    override fun getItemCount() = seriesList.size
}