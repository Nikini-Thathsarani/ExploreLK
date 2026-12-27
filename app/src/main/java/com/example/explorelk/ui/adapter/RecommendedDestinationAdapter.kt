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

class RecommendedDestinationAdapter(
    private var destinations: List<Destination>,
    private val onItemClick: (Destination) -> Unit,
    private val onFavoriteClick: (Destination) -> Unit
) : RecyclerView.Adapter<RecommendedDestinationAdapter.RecommendedViewHolder>() {

    inner class RecommendedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgDestination: ImageView = itemView.findViewById(R.id.imgRecDestination)
        val tvCategoryBadge: TextView = itemView.findViewById(R.id.tvCategoryBadge)
        val tvRating: TextView = itemView.findViewById(R.id.tvRecRating)
        val tvTitle: TextView = itemView.findViewById(R.id.tvRecTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvRecDescription)
        val tvLocation: TextView = itemView.findViewById(R.id.tvRecLocation)
        val btnFavorite: ImageButton = itemView.findViewById(R.id.btnRecFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecommendedViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recommended_destination, parent, false)
        return RecommendedViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecommendedViewHolder, position: Int) {
        val item = destinations[position]

        holder.imgDestination.setImageResource(item.imageResId)
        holder.tvCategoryBadge.text = item.category
        holder.tvRating.text = String.format("%.1f", item.rating)
        holder.tvTitle.text = item.title
        holder.tvDescription.text = item.shortDescription
        holder.tvLocation.text = item.location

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