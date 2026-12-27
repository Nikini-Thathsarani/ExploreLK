package com.example.explorelk.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.model.Destination

class PopularDestinationAdapter(
    private var destinations: List<Destination>,
    private val onItemClick: (Destination) -> Unit,
    private val onFavoriteClick: (Destination) -> Unit
) : RecyclerView.Adapter<PopularDestinationAdapter.PopularViewHolder>() {

    inner class PopularViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgDestination: ImageView = itemView.findViewById(R.id.imgDestination)
        val btnFavorite: ImageButton = itemView.findViewById(R.id.btnFavorite)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvLocation: TextView = itemView.findViewById(R.id.tvLocation)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_popular_destination, parent, false)
        return PopularViewHolder(view)
    }

    override fun onBindViewHolder(holder: PopularViewHolder, position: Int) {
        val item = destinations[position]

        holder.imgDestination.setImageResource(item.imageResId)
        holder.tvTitle.text = item.title
        holder.tvLocation.text = item.location
        holder.tvRating.text = String.format("%.1f", item.rating)

        val favIcon = if (item.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
        holder.btnFavorite.setImageResource(favIcon)

        holder.itemView.setOnClickListener { onItemClick(item) }

        holder.btnFavorite.setOnClickListener {
            item.isFavorite = !item.isFavorite
            val updatedIcon = if (item.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
            holder.btnFavorite.setImageResource(updatedIcon)
            onFavoriteClick(item)
        }
    }

    override fun getItemCount(): Int = destinations.size

    fun updateData(newDestinations: List<Destination>) {
        this.destinations = newDestinations
        notifyDataSetChanged()
    }
}